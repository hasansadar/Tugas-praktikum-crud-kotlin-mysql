package com.example.catatanku.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.catatanku.R
import com.example.catatanku.network.RetrofitClient
import kotlinx.coroutines.launch
import java.util.Calendar

class AddEditActivity : AppCompatActivity() {

    private lateinit var etJudul: EditText
    private lateinit var etIsi: EditText
    private lateinit var etTanggal: EditText
    private lateinit var spinnerStatus: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var tvTitle: TextView

    private var idCatatan: Int = -1 // -1 berarti mode tambah data baru
    private val listStatus = listOf("Belum Selesai", "Proses", "Selesai")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        etJudul = findViewById(R.id.etJudul)
        etIsi = findViewById(R.id.etIsi)
        etTanggal = findViewById(R.id.etTanggal)
        spinnerStatus = findViewById(R.id.spinnerStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        tvTitle = findViewById(R.id.tvFormTitle)

        val adapterSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_item, listStatus)
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStatus.adapter = adapterSpinner

        etTanggal.setOnClickListener { tampilkanDatePicker() }

        idCatatan = intent.getIntExtra(MainActivity.EXTRA_ID, -1)
        if (idCatatan != -1) {
            tvTitle.text = "Edit Catatan"
            ambilDataUntukEdit(idCatatan)
        } else {
            tvTitle.text = "Tambah Catatan"
        }

        btnSimpan.setOnClickListener { simpanData() }
    }

    private fun tampilkanDatePicker() {
        val kalender = Calendar.getInstance()
        val dialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val bulan = String.format("%02d", month + 1)
                val hari = String.format("%02d", dayOfMonth)
                etTanggal.setText("$year-$bulan-$hari")
            },
            kalender.get(Calendar.YEAR),
            kalender.get(Calendar.MONTH),
            kalender.get(Calendar.DAY_OF_MONTH)
        )
        dialog.show()
    }

    private fun ambilDataUntukEdit(id: Int) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getCatatanById(id)
                if (response.isSuccessful && response.body()?.success == true) {
                    val data = response.body()?.data
                    if (data != null) {
                        etJudul.setText(data.judul)
                        etIsi.setText(data.isi)
                        etTanggal.setText(data.tanggal)
                        val posisi = listStatus.indexOf(data.status)
                        if (posisi >= 0) spinnerStatus.setSelection(posisi)
                    }
                } else {
                    Toast.makeText(this@AddEditActivity, "Gagal memuat data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@AddEditActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun simpanData() {
        val judul = etJudul.text.toString().trim()
        val isi = etIsi.text.toString().trim()
        val tanggal = etTanggal.text.toString().trim()
        val status = spinnerStatus.selectedItem.toString()

        if (judul.isEmpty() || isi.isEmpty() || tanggal.isEmpty()) {
            Toast.makeText(this, "Judul, isi, dan tanggal wajib diisi", Toast.LENGTH_SHORT).show()
            return
        }

        btnSimpan.isEnabled = false

        lifecycleScope.launch {
            try {
                val response = if (idCatatan == -1) {
                    RetrofitClient.apiService.createCatatan(judul, isi, tanggal, status)
                } else {
                    RetrofitClient.apiService.updateCatatan(idCatatan, judul, isi, tanggal, status)
                }

                if (response.isSuccessful && response.body()?.success == true) {
                    Toast.makeText(this@AddEditActivity, response.body()?.message, Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@AddEditActivity, "Gagal menyimpan data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@AddEditActivity,
                    "Error koneksi: ${e.message}. Pastikan XAMPP menyala.",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                btnSimpan.isEnabled = true
            }
        }
    }
}
