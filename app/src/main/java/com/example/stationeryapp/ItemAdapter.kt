package com.example.stationeryapp

import android.view.*
import android.widget.*
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(
    val list: ArrayList<Item>,
    val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.itemImage)
        val name: TextView = view.findViewById(R.id.itemName)
        val price: TextView = view.findViewById(R.id.itemPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.img.setImageResource(item.image)
        holder.name.text = item.name
        holder.price.text = "₹${item.price}"

        holder.itemView.setOnLongClickListener {
            onDelete(position)
            true
        }
    }

    override fun getItemCount(): Int = list.size
}