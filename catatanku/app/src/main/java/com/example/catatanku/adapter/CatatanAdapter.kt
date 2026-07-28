package com.example.catatanku.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.catatanku.R
import com.example.catatanku.model.Catatan

class CatatanAdapter(
    private var listCatatan: List<Catatan>,
    private val onEditClick: (Catatan) -> Unit,
    private val onDeleteClick: (Catatan) -> Unit
) : RecyclerView.Adapter<CatatanAdapter.CatatanViewHolder>() {

    inner class CatatanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardItem)
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudul)
        val tvIsi: TextView = itemView.findViewById(R.id.tvIsi)
        val tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnEdit: TextView = itemView.findViewById(R.id.btnEdit)
        val btnDelete: TextView = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatatanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_catatan, parent, false)
        return CatatanViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatatanViewHolder, position: Int) {
        val catatan = listCatatan[position]
        holder.tvJudul.text = catatan.judul
        holder.tvIsi.text = catatan.isi
        holder.tvTanggal.text = catatan.tanggal
        holder.tvStatus.text = catatan.status

        val warna = when (catatan.status) {
            "Selesai" -> Color.parseColor("#4CAF50")
            "Proses" -> Color.parseColor("#FF9800")
            else -> Color.parseColor("#F44336")
        }
        holder.tvStatus.setBackgroundColor(warna)

        holder.btnEdit.setOnClickListener { onEditClick(catatan) }
        holder.btnDelete.setOnClickListener { onDeleteClick(catatan) }
    }

    override fun getItemCount(): Int = listCatatan.size

    fun updateData(newList: List<Catatan>) {
        listCatatan = newList
        notifyDataSetChanged()
    }
}
