package com.example.premiumwatch

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AddListPage : AppCompatActivity() {
    private lateinit var database: DatabaseReference
    private lateinit var itemRecyclerView: RecyclerView
    private lateinit var itemArrayList: ArrayList<Watch>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_list_page)
        //
        itemRecyclerView = findViewById(R.id.itemList)
        itemRecyclerView.layoutManager = LinearLayoutManager(this)
        itemRecyclerView.hasFixedSize()
        itemArrayList = arrayListOf<Watch>()
        getItemData()


        val buttonAdd = findViewById<Button>(R.id.buttonAdd)

        buttonAdd.setOnClickListener {

            val intent = Intent(this, AddPage::class.java)
            startActivity(intent)
        }
    }

    private fun getItemData() {
        database = FirebaseDatabase.getInstance().getReference("shoes")
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if(snapshot.exists()){
                    for (itemSnapshot in snapshot.children){
                        val item = itemSnapshot.getValue(Watch::class.java)
                        itemArrayList.add(item!!)
                    }
                    itemRecyclerView.adapter = ItemAdapter(itemArrayList)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }

    fun showList(view: View) {
        val i = Intent(this, AddListPage::class.java)
        startActivity(i)
    }
}