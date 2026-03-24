package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_golden.*

class Golden : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_golden)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnRing.setOnClickListener {
            editor.putString("categories", "خاتم")
            editor.commit()
            intent.putExtra("الاسم", "خاتم دهب")
            startActivity(intent)
        }

        btnWeddingRing.setOnClickListener {
            editor.putString("categories", "دبلة")
            editor.commit()
            intent.putExtra("الاسم", "دبلة")
            startActivity(intent)
        }

        btnSeries.setOnClickListener {
            editor.putString("categories", "سلسلة")
            editor.commit()
            intent.putExtra("الاسم", "سلسلة دهب")
            startActivity(intent)
        }

        btnHalak.setOnClickListener {
            editor.putString("categories", "حلق")
            editor.commit()
            intent.putExtra("الاسم", "حلق دهب")
            startActivity(intent)
        }

        btnEsweraa.setOnClickListener {
            editor.putString("categories", "إسورة")
            editor.commit()
            intent.putExtra("الاسم", "إسورة دهب")
            startActivity(intent)
        }

        btnKamel.setOnClickListener {
            editor.putString("categories", "طقم كامل")
            editor.commit()
            intent.putExtra("الاسم", "طقم كامل")
            startActivity(intent)
        }

        btnGhawaysh.setOnClickListener {
            editor.putString("categories", "غوايش")
            editor.commit()
            intent.putExtra("الاسم", "غوايش دهب")
            startActivity(intent)
        }

        btnMoreGolden.setOnClickListener {
            editor.putString("categories", "فئات اخرى")
            editor.commit()
            intent.putExtra("الاسم", "دهب فئات اخرى")
            startActivity(intent)
        }

    }
    private fun show(){

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkha.jpg?alt=media&token=d3baff36-7b70-4e21-a4da-f6327b5ba7bf").into(btnRing)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fri.jpg?alt=media&token=b89f8777-00a9-4dac-a7d7-dc000c11271c").into(btnWeddingRing)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsl.jpg?alt=media&token=dd750dbe-2c93-4b5c-bb4b-743c5ea2d75f").into(btnSeries)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkhal.jpg?alt=media&token=87d7b4a3-e98a-49a5-8448-9c4dcd3e296e").into(btnHalak)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fes.jpg?alt=media&token=a19696b0-2403-43f7-8721-3b10911073e3").into(btnEsweraa)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkam.jpg?alt=media&token=c3e353c1-df65-426b-a2af-287240c4183a").into(btnKamel)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkw.jpg?alt=media&token=d43d0b44-f2c2-43d8-b6f7-e34450802d5d").into(btnGhawaysh)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnMoreGolden)

    }
}