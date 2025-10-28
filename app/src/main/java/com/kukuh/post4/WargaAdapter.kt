package com.kukuh.post4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WargaAdapter(private var wargaList: List<Warga>) :
    RecyclerView.Adapter<WargaAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvNik: TextView = itemView.findViewById(R.id.tvNik)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvAlamat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_warga, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val warga = wargaList[position]
        val nomor = position + 1

        holder.tvNama.text = "$nomor. ${warga.nama}"
        holder.tvNik.text = "NIK: ${warga.nik}"
        holder.tvAlamat.text = "${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}"
    }

    override fun getItemCount() = wargaList.size

    fun updateData(newData: List<Warga>) {
        wargaList = newData
        notifyDataSetChanged()
    }
}
