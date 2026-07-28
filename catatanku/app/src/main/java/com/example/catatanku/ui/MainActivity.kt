package com.example.catatanku.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.catatanku.R
import com.example.catatanku.adapter.CatatanAdapter
import com.example.catatanku.model.Catatan
import com.example.catatanku.network.RetrofitClient
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var swipeRefresh: SwipeRefreshLayout
    private lateinit var fabTambah: FloatingActionButton
    private lateinit var adapter: CatatanAdapter

    companion object {
        const val EXTRA_ID = "extra_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        swipeRefresh = findViewById(R.id.swipeRefresh)
        fabTambah = findViewById(R.id.fabTambah)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CatatanAdapter(
            emptyList(),
            onEditClick = { catatan -> bukaFormEdit(catatan) },
            onDeleteClick = { catatan -> konfirmasiHapus(catatan) }
        )
        recyclerView.adapter = adapter

        fabTambah.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }

        swipeRefresh.setOnRefreshListener { ambilData() }
    }

    override fun onResume() {
        super.onResume()
        ambilData() // refresh data setiap kembali ke halaman ini (setelah tambah/edit)
    }

    private fun ambilData() {
        swipeRefresh.isRefreshing = true
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.getAllCatatan()
                if (response.isSuccessful && response.body()?.success == true) {
                    val data = response.body()?.data ?: emptyList()
                    adapter.updateData(data)
                } else {
                    Toast.makeText(this@MainActivity, "Gagal memuat data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Error koneksi: ${e.message}. Pastikan XAMPP menyala.",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                swipeRefresh.isRefreshing = false
            }
        }
    }

    private fun bukaFormEdit(catatan: Catatan) {
        val intent = Intent(this, AddEditActivity::class.java)
        intent.putExtra(EXTRA_ID, catatan.id)
        startActivity(intent)
    }

    private fun konfirmasiHapus(catatan: Catatan) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Catatan")
            .setMessage("Yakin ingin menghapus \"${catatan.judul}\"?")
            .setPositiveButton("Hapus") { _, _ -> hapusData(catatan) }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun hapusData(catatan: Catatan) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.deleteCatatan(catatan.id)
                if (response.isSuccessful && response.body()?.success == true) {
                    Toast.makeText(this@MainActivity, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                    ambilData()
                } else {
                    Toast.makeText(this@MainActivity, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
