package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_electronics.*

class Electronics : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_electronics)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnPhones.setOnClickListener {
            editor.putString("categories", "موبايل")
            editor.commit()
            intent.putExtra("الاسم",   "موبايل")
            startActivity(intent)
        }

        btnTab.setOnClickListener {
            editor.putString("categories", "تابلت")
            editor.commit()
            intent.putExtra("الاسم",  "تابلت")
            startActivity(intent)
        }

        btnLabtop.setOnClickListener {
            editor.putString("categories", "لابتوب")
            editor.commit()
            intent.putExtra("الاسم",  "لابتوب")
            startActivity(intent)
        }

        btnComputer.setOnClickListener {
            editor.putString("categories", "كمبيوتر")
            editor.commit()
            intent.putExtra("الاسم",   "كمبيوتر")
            startActivity(intent)
        }

        btnOthers.setOnClickListener {
            editor.putString("categories", "مستلزمات الكترونية")
            editor.commit()
            intent.putExtra("الاسم",  "مستلزمات الكترونية")
            startActivity(intent)
        }
    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fph.jpg?alt=media&token=d634de3f-9b79-422f-af62-84c7b9777826").into(btnPhones)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fta.jpg?alt=media&token=85e4c9d6-d0c1-4e12-9d75-a7eb0fb28b3b").into(btnTab)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Flb.jpg?alt=media&token=e37729e5-ed76-4bb7-a8c9-825d82622689").into(btnLabtop)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftv.jpg?alt=media&token=a8c0107d-00b9-43dc-8e85-12bf4daee8e8").into(btnComputer)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fea.jpg?alt=media&token=055445db-822c-4a26-ba26-b582a0cfbf82").into(btnOthers)
    }
}