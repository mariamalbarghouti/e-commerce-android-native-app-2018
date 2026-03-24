package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_hand_made.*

class HandMade : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hand_made)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnCrochet.setOnClickListener {
            editor.putString("categories", "كروشية وتريكو")
            editor.commit()
            intent.putExtra("الاسم", "كروشية وتريكو")
            startActivity(intent)
        }

        btnBean.setOnClickListener {
            editor.putString("categories", "خرز")
            editor.commit()
            intent.putExtra("الاسم","خرز")
            startActivity(intent)
        }

        btnMoreHandMade.setOnClickListener {
            editor.putString("categories", "مشغولات اخرى")
            editor.commit()
            intent.putExtra("الاسم", "مشغولات يدوية اخرى")
            startActivity(intent)
        }
    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcro.jpg?alt=media&token=fef8d88a-46f3-4379-8f6a-30e35dd8a556").into(btnCrochet)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkr.jpg?alt=media&token=1b84eca4-7c47-46ba-ab85-3ae3498292b1").into(btnBean)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnMoreHandMade)
    }
}