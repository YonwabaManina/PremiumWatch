package com.example.premiumwatch

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.premiumwatch.databinding.ActivityAddPageBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import java.io.ByteArrayOutputStream
import java.lang.Exception

class AddPage : AppCompatActivity() {

    private var selectedImage: String? = ""
    private lateinit var database: DatabaseReference
    private lateinit var binding: ActivityAddPageBinding
    private  lateinit var  firebaseAuth: FirebaseAuth
    private lateinit var bottomNavigationView: BottomNavigationView



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firebaseAuth = FirebaseAuth.getInstance()

        binding.wishListbtn.setOnClickListener {
            val intent= Intent(this, WishListPage::class.java)
            startActivity(intent)
        }
        binding.settingsbtn.setOnClickListener{
            val intent= Intent(this, SettingsPage::class.java)
            startActivity(intent)
        }
        binding.maintenancebtn.setOnClickListener {
            val intent= Intent(this, MaintenancePage::class.java)
            startActivity(intent)
        }

        binding.wishListbtn.setOnClickListener {
            val intent= Intent(this, WishListPage::class.java)
            startActivity(intent)
        }



        bottomNavigationView = findViewById(R.id.bottomNavigationView)

        bottomNavigationView.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.home -> {
                    val intent = Intent(this, HomePage::class.java)
                    startActivity(intent)
                    true
                }

                R.id.achievement -> {
                    val intent = Intent(this, AchievementPage::class.java)
                    startActivity(intent)
                    true
                }

                R.id.collection -> {
                    val intent = Intent(this, AddPage::class.java)
                    startActivity(intent)
                    true
                }



                else -> false
            }


        }


        binding.buttonList.setOnClickListener {
            val intent = Intent(this,AddListPage::class.java)
            startActivity(intent)
        }

    }


    // saves shoe data to firebase database
    fun save_data(view: View) {
        database = FirebaseDatabase.getInstance().getReference("Watch")
        val name = binding.editTextName.text.toString()
        val year = binding.editTextYear.text.toString()
        val price = binding.editTextPrice.text.toString()
        val watch = Watch(name, year, price, selectedImage)
        val databaseReference = FirebaseDatabase.getInstance().reference
        val id = databaseReference.push().key
        database.child(id.toString()).setValue(watch).addOnSuccessListener {
            binding.editTextName.text.clear()
            binding.editTextYear.text.clear()
            binding.editTextPrice.text.clear()
            selectedImage = ""
            // alert user that shoe data stored
            Toast.makeText(this,"Hooray! Watch Data Stored", Toast.LENGTH_SHORT).show()
        }.addOnFailureListener{
            Toast.makeText(this,"Watch Data Not Stored!", Toast.LENGTH_SHORT).show()
        }


    }


    fun insert_image(view: View) {
        var myFileIntent = Intent(Intent.ACTION_GET_CONTENT)
        myFileIntent.setType("image/*")
        ActivityResultLauncher.launch(myFileIntent)
    }


    private val ActivityResultLauncher = registerForActivityResult<Intent, ActivityResult>(
        ActivityResultContracts.StartActivityForResult()
    ){result: ActivityResult ->
        if(result.resultCode == RESULT_OK){
            val uri = result.data!!.data
            try {
                val inputStream = contentResolver.openInputStream(uri!!)
                val myBitmap = BitmapFactory.decodeStream(inputStream)
                val stream = ByteArrayOutputStream()
                myBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
                val bytes = stream.toByteArray()
                selectedImage = android.util.Base64.encodeToString(bytes, android.util.Base64.DEFAULT)
                binding.imageViewUpload.setImageBitmap(myBitmap)
                inputStream!!.close()
                Toast.makeText(this,"Image Selected!", Toast.LENGTH_SHORT).show()


            }catch (ex: Exception){
                Toast.makeText(this,ex.message.toString(), Toast.LENGTH_SHORT).show()

            }

        }

    }



}