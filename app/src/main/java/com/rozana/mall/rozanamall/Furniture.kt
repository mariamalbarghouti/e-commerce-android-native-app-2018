package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_furniture.*

class Furniture : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_furniture)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnFoat.setOnClickListener {
            editor.putString("categories", "فوط")
            editor.commit()
            intent.putExtra("الاسم", "فوط")
            startActivity(intent)
        }

        btnBlanket.setOnClickListener {
            editor.putString("categories", "لحاف")
            editor.commit()
            intent.putExtra("الاسم", "لحاف")
            startActivity(intent)
        }


        btnSheetBed.setOnClickListener {
            editor.putString("categories", "ملايات")
            editor.commit()
            intent.putExtra("الاسم", "ملايات")
            startActivity(intent)
        }

        btnCarpet.setOnClickListener {
            editor.putString("categories", "سجاد")
            editor.commit()
            intent.putExtra("الاسم", "سجاد")
            startActivity(intent)
        }

        btnMafaresh.setOnClickListener {
            editor.putString("categories", "مفارش")
            editor.commit()
            intent.putExtra("الاسم", "مفارش")
            startActivity(intent)
        }

        btnSetar.setOnClickListener {
            editor.putString("categories", "ستائر")
            editor.commit()
            intent.putExtra("الاسم",  "ستائر")
            startActivity(intent)
        }

        btnMoreCategories.setOnClickListener {
            editor.putString("categories", "أصناف اخرى")
            editor.commit()
            intent.putExtra("الاسم", "مفروشات أصناف أخرى")
            startActivity(intent)
        }

    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ffd.jpg?alt=media&token=ce8f527a-fc49-4660-8a86-2d63a1263426").into(btnFoat)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Flh.jpg?alt=media&token=5d26d852-0a07-42ef-bf64-000a9f0a4810").into(btnBlanket)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fml.jpg?alt=media&token=612ad8ef-fd31-498e-a499-fe3b90044cb3").into(btnSheetBed)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsk.jpg?alt=media&token=c48a3e12-005d-48d6-ad89-c49db1daaa75").into(btnCarpet)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmf.jpg?alt=media&token=0b7d9446-10e5-4477-b039-aa5f4228d501").into(btnMafaresh)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsd.jpg?alt=media&token=697423bc-0e66-4dc1-a510-c0cb638f687e").into(btnSetar)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnMoreCategories)
    }
}
