package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_boy_clothes.*

class BoyClothes : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_boy_clothes)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")


        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnBoyTShirt.setOnClickListener {
            editor.putString("categories", "تيشيرت أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "تيشيرت ولادي")
            startActivity(intent)
        }

        btnBoyShirt.setOnClickListener {
            editor.putString("categories", "قميص أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "قميص ولادي")
            startActivity(intent)
        }

        btnBoyJacket.setOnClickListener {
            editor.putString("categories", "جاكيت أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "جاكيت ولادي")
            startActivity(intent)
        }

        btnSlobBoy.setOnClickListener {
            editor.putString("categories", "سلوبيت أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "سلوبيت ولادي")
            startActivity(intent)
        }

        btnBoyShort.setOnClickListener {
            editor.putString("categories", "شورت أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "شورت ولادي")
            startActivity(intent)
        }

        btnBoyJeans.setOnClickListener {
            editor.putString("categories", "بنطلون أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "بنطلون ولادي")
            startActivity(intent)
        }

        btnBoyBeJama.setOnClickListener {
            editor.putString("categories", "بيجاما أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم",  "بيجاما ولادي")
            startActivity(intent)
        }

        btnBoySuit.setOnClickListener {
            editor.putString("categories", "بدلة أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "بدلة ولادي")
            startActivity(intent)
        }

        btnBoyIneer.setOnClickListener {
            editor.putString("categories", "داخلي أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم",  "ملابس داخلية ولادي")
            startActivity(intent)
        }

        btnBoyShoes.setOnClickListener {
            editor.putString("categories", "جذمة أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "جذمة ولادي")
            startActivity(intent)
        }

        btnBoyBlover.setOnClickListener {
            editor.putString("categories", "بلوفر أطفال ولادي")
            editor.commit()
            intent.putExtra("الاسم", "بلوفر ولادي")
            startActivity(intent)
        }
        btnOtherB.setOnClickListener {
            editor.putString("categories", "ملابس ولادي أصناف أخرى")
            editor.commit()
            intent.putExtra("الاسم", "ملابس أطفال ولادي أصناف أخرى")
            startActivity(intent)
        }
    }
    private fun show(){

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshr.jpg?alt=media&token=5770f5d1-5256-4547-b7cc-1317c8386845").into(btnBoyShort)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fjkb.jpg?alt=media&token=bb14ea18-e545-43ed-b4c3-c3164164d304").into(btnBoyJacket)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherB)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkj.jpg?alt=media&token=3f02a8b1-1a56-4401-bad9-c60de24ba178").into(btnBoyTShirt)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkmb.jpg?alt=media&token=83a1f0d5-26d0-4393-9c1b-ab3684862820").into(btnBoyShirt)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fslb.jpg?alt=media&token=877097cc-1389-4950-9669-f5fba9859769").into(btnSlobBoy)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbnb.jpg?alt=media&token=5ce55be0-03f9-44e4-9fc9-ebe81f0d1bf0").into(btnBoyJeans)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbgmb.jpg?alt=media&token=982071b5-c2d9-47f2-93ca-4986632a160b").into(btnBoyBeJama)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Finn.jpg?alt=media&token=e5b2c3b8-6406-43c8-b3cf-b86ad2928540").into(btnBoyIneer)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbdc.jpg?alt=media&token=347ad748-2215-4f18-81e5-9130a2113be5").into(btnBoySuit)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshb.jpg?alt=media&token=7585694d-f9e1-4245-bebb-92c6fe78986b").into(btnBoyShoes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fblb.jpg?alt=media&token=a9078022-0f7d-4497-8f92-ce05009c66e4").into(btnBoyBlover)
    }
}