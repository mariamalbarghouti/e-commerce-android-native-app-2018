package com.rozana.mall.rozanamall

import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.widget.DefaultItemAnimator
import android.support.v7.widget.GridLayoutManager
import android.view.View
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_products.*

class Products : AppCompatActivity() {
    private var mShared: SharedPreferences? = null
    private var db: FirebaseFirestore? = null
    private var mAuth: FirebaseAuth? = null
    private lateinit var data: ArrayList<AddGetPostToFirestore>
    private lateinit var adapter: AdapterProducts

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_products)
        supportActionBar?.title = getIntent().getStringExtra("الاسم")

        mAuth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()
        data = ArrayList<AddGetPostToFirestore>()
        mShared = getSharedPreferences("mShared", 0)

        fetch()
        productsRecyclerView.layoutManager = GridLayoutManager(this, 2)
        productsRecyclerView.itemAnimator = DefaultItemAnimator()
    }

    private fun fetch() {
        val governorate = mShared?.getString("governorate", "Suez").toString()

        try {
            val category = mShared?.getString("categories", "Game").toString()
            db!!.collection("Products")
                    .whereEqualTo("governorate", "${governorate}")
                    .whereEqualTo("categories", "${category}")
                    //.orderBy("date")
                    .get()
                    .addOnCompleteListener {
                        if (it.isSuccessful) {
                            data.addAll(it.result.toObjects(AddGetPostToFirestore::class.java))
                            adapter = AdapterProducts(this, data)
                            adapter.notifyDataSetChanged()
                            productsRecyclerView.adapter = adapter
                            progressBarProducts.visibility = View.GONE
                        }
                    }

        } catch (e: Exception) {
            Toast.makeText(this, "Please choose a governorate from the main activity", Toast.LENGTH_LONG).show()
        }
    }
}