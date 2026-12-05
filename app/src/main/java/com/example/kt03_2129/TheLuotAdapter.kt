package com.example.kt03_2129

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class TheLuotAdapter(
    private val danhSach: List<TheLuot>,
    private val onChonThe: (TheLuot) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.TheLuotViewHolder>() {

    class TheLuotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtDongChinh: TextView = itemView.findViewById(R.id.txtDongChinh)
        val txtDongPhu: TextView = itemView.findViewById(R.id.txtDongPhu)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TheLuotViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_the_luot, parent, false)
        return TheLuotViewHolder(view)
    }
    override fun onBindViewHolder(holder: TheLuotViewHolder, position: Int) {
        val item = danhSach[position]
        holder.txtDongChinh.text = "${item.maThe_2129} - ${item.hoTen_2129} - ${item.soLuot_2129} lượt"
        holder.txtDongPhu.text = "Viết tắt: ${item.tenVietTat_2129} | Nhóm: ${item.nhomLuot_2129}"
        holder.itemView.setOnClickListener {
            onChonThe(item)
        }
    }

    override fun getItemCount(): Int = danhSach.size
}
