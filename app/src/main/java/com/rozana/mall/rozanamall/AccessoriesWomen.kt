package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_accessories_women.*

class AccessoriesWomen : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accessories_women)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()

        bynClassesWomen.setOnClickListener {
            editor.putString("categories","نظارة نسائي" )
            editor.commit()
            intent.putExtra("الاسم", "نظارة نسائي" )
            startActivity(intent)
        }
        btnWatchW.setOnClickListener {
            editor.putString("categories", "ساعة نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "ساعة نسائي" )
            startActivity(intent)
        }
        btnMahvazaW.setOnClickListener {
            editor.putString("categories", "محفظة نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "محفظة نسائي" )
            startActivity(intent)
        }

        btnTwak.setOnClickListener {
            editor.putString("categories", "توك")
            editor.commit()
            intent.putExtra("الاسم",  "توك")
            startActivity(intent)
        }
        btnHezaM.setOnClickListener {
            editor.putString("categories", "حزام نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "حزام نسائي")
            startActivity(intent)
        }

        btnScarfW.setOnClickListener {
            editor.putString("categories", "سكارف نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "سكارف نسائي")
            startActivity(intent)
        }
        btnOtherAcW.setOnClickListener {
            editor.putString("categories","اكسسوار نسائي أصناف اخرى")
            editor.commit()
            intent.putExtra("الاسم",  "اكسسـوار نسائي أصناف اخرى")
            startActivity(intent)
        }

    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fwm.jpg?alt=media&token=13e44338-4d51-442a-aa5c-e4cfbc99fc8e").into(bynClassesWomen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsam.jpg?alt=media&token=8870730e-3366-4628-8fdc-8a9b76b52914").into(btnWatchW)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbk.jpg?alt=media&token=0ca5f23a-a8fc-4d7a-9177-839451e5c624").into(btnMahvazaW)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftw.jpg?alt=media&token=c7b36a25-ed03-47d2-93df-3ad030cf61bf").into(btnTwak)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fh.jpg?alt=media&token=1766e655-3c6e-4daf-8251-522a832ac5aa").into(btnHezaM)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsc.jpg?alt=media&token=819e5123-a13c-46a6-840c-24d8130fa1cd").into(btnScarfW)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherAcW)

    }
}