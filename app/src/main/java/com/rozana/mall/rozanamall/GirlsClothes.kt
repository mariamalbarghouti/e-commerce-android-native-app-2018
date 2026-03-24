package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_girls_clothes.*

class GirlsClothes : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_girls_clothes)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnGirlBlouse.setOnClickListener {
            editor.putString("categories", "بلوزه أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "بلوزة بناتي")
            startActivity(intent)
        }

        btnGirlJacket.setOnClickListener {
            editor.putString("categories", "جاكيت أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "جاكيت بناتي")
            startActivity(intent)
        }

        btnGirlsShort.setOnClickListener {
            editor.putString("categories", "شورت أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "شورت بناتي")
            startActivity(intent)
        }



        btnGirlsSkirt.setOnClickListener {
            editor.putString("categories", "جيبة أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم",  "جيبة بناتي")
            startActivity(intent)
        }

        btnGirlsJeans.setOnClickListener {
            editor.putString("categories", "بنطلون أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "بنطلون بناتي")
            startActivity(intent)
        }

        btnGirlsDress.setOnClickListener {
            editor.putString("categories", "فستان أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "فستان بناتي")
            startActivity(intent)
        }

        btnGirlsInner.setOnClickListener {
            editor.putString("categories", "داخلي أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "ملابس داخلية بناتي")
            startActivity(intent)
        }

        btnGirlShoes.setOnClickListener {
            editor.putString("categories", "جذمة أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "جذمة بناتي")
            startActivity(intent)
        }

        btnGirlBeJama.setOnClickListener {
            editor.putString("categories", "بيجاما أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم",  "بيجاما بناتي")
            startActivity(intent)
        }

        btngirlsBlover.setOnClickListener {
            editor.putString("categories", "بلوفر بناتي")
            editor.commit()
            intent.putExtra("الاسم", "بلوفر بناتي")
            startActivity(intent)
        }

        btnSolobitGirl.setOnClickListener {
            editor.putString("categories", "سلوبيت أطفال بناتي")
            editor.commit()
            intent.putExtra("الاسم", "سلوبيت بناتي")
            startActivity(intent)
        }
        btnOtherG.setOnClickListener {
            editor.putString("categories", "ملابس أطفال بناتي فئات أخرى")
            editor.commit()
            intent.putExtra("الاسم",  "ملابس بناتي فئات أخرى")
            startActivity(intent)
        }
    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fslbw.jpg?alt=media&token=f05cc68c-1c81-459a-a6b0-37c873bfc595").into(btnSolobitGirl)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherG)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fblg.jpg?alt=media&token=509e7084-effd-4502-b6f0-a11c965b39f4").into(btngirlsBlover)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbg.jpg?alt=media&token=f7bf0842-409d-46a0-ae00-23b2420bb8ff").into(btnGirlBeJama)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fjb.jpg?alt=media&token=e179f009-d207-463c-9e73-f9479e5d3fab").into(btnGirlsSkirt)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbn.jpg?alt=media&token=83b910f3-f076-4c4c-8c76-2a40cc1f7762").into(btnGirlsJeans)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdr.jpg?alt=media&token=503e9db2-910d-48ed-adc9-f3eae95a50fe").into(btnGirlsDress)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsh.jpg?alt=media&token=28d2fee0-c9cc-405d-8c2b-6428ea81d334").into(btnGirlShoes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fin.jpg?alt=media&token=6d24f7c8-39ff-439a-98ad-c711056fed20").into(btnGirlsInner)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fb.jpg?alt=media&token=6004f77f-2432-4cf1-a7ac-3dc333feac02").into(btnGirlBlouse)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdk.jpg?alt=media&token=558fdda3-7114-4f05-96f6-388e6938aa23").into(btnGirlsShort)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fjk.jpg?alt=media&token=bc6ba884-41f0-45b5-b083-d58b59ae52e4").into(btnGirlJacket)

    }
}