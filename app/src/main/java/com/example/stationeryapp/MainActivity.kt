package com.example.stationeryapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var editTextItem: EditText
    lateinit var editTextPrice: EditText
    lateinit var btnAdd: Button
    lateinit var totalText: TextView

    val itemList = ArrayList<Item>()
    var total = 0
    lateinit var adapter: ItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        editTextItem = findViewById(R.id.editTextItem)
        editTextPrice = findViewById(R.id.editTextPrice)
        btnAdd = findViewById(R.id.btnAdd)
        totalText = findViewById(R.id.totalText)

        adapter = ItemAdapter(itemList) { position ->
            val removed = itemList[position]
            total -= removed.price
            totalText.text = "Total: ₹$total"
            itemList.removeAt(position)
            adapter.notifyDataSetChanged()
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAdd.setOnClickListener {
            val name = editTextItem.text.toString()
            val price = editTextPrice.text.toString().toInt()

            val image = when (name.lowercase()) {
                "pen" -> R.drawable.pen
                "pencil" -> R.drawable.pencil
                "notebook" -> R.drawable.notebook
                else -> R.drawable.pen
            }

            val item = Item(name, price, image)
            itemList.add(item)

            total += price
            totalText.text = "Total: ₹$total"

            adapter.notifyDataSetChanged()

            editTextItem.text.clear()
            editTextPrice.text.clear()
        }
    }
}