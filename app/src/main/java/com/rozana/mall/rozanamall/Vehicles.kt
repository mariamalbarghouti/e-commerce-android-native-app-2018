package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_vehicles.*

class Vehicles : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vehicles)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnCars.setOnClickListener {
            editor.putString("categories", "سيارات")
            editor.commit()
            intent.putExtra("الاسم", "سيارات")
            startActivity(intent)
        }
        btnMetor.setOnClickListener {
            editor.putString("categories", "موتوسيكل")
            editor.commit()
            intent.putExtra("الاسم", "موتوسيكل")
            startActivity(intent)
        }

        btnCycle.setOnClickListener {
            editor.putString("categories", "عجل")
            editor.commit()
            intent.putExtra("الاسم", "عجل")
            startActivity(intent)
        }

        btnHoverboard.setOnClickListener {
            editor.putString("categories", "هوفر بورد")
            editor.commit()
            intent.putExtra("الاسم", "هوفر بورد")
            startActivity(intent)
        }
    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcar.jpg?alt=media&token=550632a3-29b9-4188-9cdb-1c6782f2bc9d").into(btnCars)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fme.jpg?alt=media&token=26f0cfcb-c1b0-4513-8ef5-8612b939b14d").into(btnMetor)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbike.jpg?alt=media&token=a71b03dc-67a0-4415-bb9b-91d4c360a3b0").into(btnCycle)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fho.jpg?alt=media&token=7d2797d1-1f3b-4bac-8dca-69e1c7fa93e1").into(btnHoverboard)
    }
}