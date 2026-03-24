package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_selver.*

class Selver : AppCompatActivity() {
    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_selver)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnRingF.setOnClickListener {
            editor.putString("categories", "خاتم فضة")
            editor.commit()
            intent.putExtra("الاسم", "خاتم فضة")
            startActivity(intent)
        }
        btnSelsal.setOnClickListener {
            editor.putString("categories", "سلسلة فضة")
            editor.commit()
            intent.putExtra("الاسم", "سلسلة فضة")
            startActivity(intent)
        }
        btnHalakF.setOnClickListener {
            editor.putString("categories", "حلق فضة")
            editor.commit()
            intent.putExtra("الاسم", "حلق فضة")
            startActivity(intent)
        }

        btnEsw.setOnClickListener {
            editor.putString("categories", "إسورة فضة")
            editor.commit()
            intent.putExtra("الاسم", "إسورة فضة")
            startActivity(intent)
        }

        btnOther.setOnClickListener {
            editor.putString("categories", "فضة فئات أنواع اخرى")
            editor.commit()
            intent.putExtra("الاسم", "فضة فئات أخرى")
            startActivity(intent)
        }

    }
    private fun show(){

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Frings.jpg?alt=media&token=3440a7fd-a6cf-4f58-9f03-4c2e0554a09b").into(btnRingF)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fslsls.jpg?alt=media&token=5cea635e-16ba-4df7-94de-54d5fee3cdd4").into(btnSelsal)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fhlks.jpg?alt=media&token=4ec31dc3-a558-4f60-8d92-bc6105120a69").into(btnHalakF)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Feswras.jpg?alt=media&token=10e75b1c-e21e-4581-831e-a79d2719687c").into(btnEsw)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOther)
    }
}