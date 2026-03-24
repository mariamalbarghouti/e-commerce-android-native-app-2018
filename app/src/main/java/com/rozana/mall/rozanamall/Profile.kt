package com.rozana.mall.rozanamall

import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.support.v7.widget.DefaultItemAnimator
import android.support.v7.widget.GridLayoutManager
import android.view.View
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_profile.*

class Profile : AppCompatActivity() {

    var dp: FirebaseFirestore? = null
    private lateinit var data: ArrayList<AddGetPostToFirestore>
    private lateinit var adapter: AdapterProducts
    private var mAuth: FirebaseAuth? = null
    var x: Int = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        mAuth = FirebaseAuth.getInstance()
        dp = FirebaseFirestore.getInstance()
        data = ArrayList<AddGetPostToFirestore>()
        val profilOnClick = getIntent().getBooleanExtra("haveProfile", false)
        val uidForProfile = getIntent().getStringExtra("uidForProfile")

        val uid = mAuth?.currentUser?.uid.toString()


        btnEditeProfile.setOnClickListener {
            val intent = Intent(this, EditeProfile::class.java)
            intent.putExtra("firstTime", false)
            startActivity(intent)
        }

        if (profilOnClick == true || uidForProfile == uid) {
            fetchPosts(uid)
            fetchUserData(uid, 1)
        } else if (uidForProfile != uid) {
            fetchPosts(uidForProfile)
            fetchUserData(uidForProfile, 0)

        }
        recyclerViewProfile.layoutManager = GridLayoutManager(this, 2, GridLayoutManager.VERTICAL, false)
        recyclerViewProfile.itemAnimator = DefaultItemAnimator()
    }

    private fun fetchPosts(uid: String) {
        dp!!.collection("Products")
                .whereEqualTo("uid", uid)
                .get()
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        data.addAll(it.result.toObjects(AddGetPostToFirestore::class.java))
                        adapter = AdapterProducts(this, data)
                        adapter.notifyDataSetChanged()
                        recyclerViewProfile.adapter = adapter

                    }
                }
    }

    private fun fetchUserData(uid: String, x: Int) {
        dp!!.collection("Users").document("$uid")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val document = task.result
                        if (document.exists()) {
                            Glide.with(this).load(document.getString("userPhoto").toString()).into(userPhotoProfile)
                            supportActionBar?.title = document.getString("sellerName").toString()
                            tvUserLocationProfile.text = document.getString("userLocation").toString()
                            tvPhoneProfile.text = document.getString("userPhone").toString()
                            recyclerViewProfile.visibility = View.VISIBLE
                            if (x == 1) {
                                btnEditeProfile.visibility = View.VISIBLE
                            }
                            progressBarProfile.visibility = View.GONE
                        }
                    } else return@addOnCompleteListener
                }
    }
}