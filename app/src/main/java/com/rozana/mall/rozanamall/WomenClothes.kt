package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_women_clothes.*

class WomenClothes : AppCompatActivity() {

    private var mShared: SharedPreferences? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_women_clothes)
        supportActionBar?.title = getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnWomenBlouse.setOnClickListener {
            editor.putString("categories", "بلوزه نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "بلوزة نسائي")
            startActivity(intent)
        }

        btnWomenJacket.setOnClickListener {
            editor.putString("categories", "جاكيت نسائي")
            editor.commit()
            intent.putExtra("الاسم", "جاكيت نسائي")
            startActivity(intent)
        }

        btnWomenBlazer.setOnClickListener {
            editor.putString("categories", "بليزر نسائي")
            editor.commit()
            intent.putExtra("الاسم", "بليزر نسائي")
            startActivity(intent)
        }

        btnWomenShort.setOnClickListener {
            editor.putString("categories", "شورت نسائي")
            editor.commit()
            intent.putExtra("الاسم", "شورت نسائي")
            startActivity(intent)
        }

        btnWomenJeans.setOnClickListener {
            editor.putString("categories", "بنطلون نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "بنطلون نسائي")
            startActivity(intent)
        }

        btnWomenSkirt.setOnClickListener {
            editor.putString("categories", "جيبه نسائي")
            editor.commit()
            intent.putExtra("الاسم", "جيبه نسائي")
            startActivity(intent)
        }

        btnWomanBeJama.setOnClickListener {
            editor.putString("categories", "بيجاما نسائي")
            editor.commit()
            intent.putExtra("الاسم", "بيجاما نسائي")
            startActivity(intent)
        }

        btnAbaya.setOnClickListener {
            editor.putString("categories", "عبايا")
            editor.commit()
            intent.putExtra("الاسم", "عبايا")
            startActivity(intent)
        }

        btnEsdall.setOnClickListener {
            editor.putString("categories", "اسدال صلاة")
            editor.commit()
            intent.putExtra("الاسم", "اسدال صلاة")
            startActivity(intent)
        }

        btnHejab.setOnClickListener {
            editor.putString("categories", "طرح")
            editor.commit()
            intent.putExtra("الاسم", "طرح")
            startActivity(intent)
        }
        BtnSolbiteWomen.setOnClickListener {
            editor.putString("categories", "سلوبيت نسائي")
            editor.commit()
            intent.putExtra("الاسم", "سلوبيت نسائي")
            startActivity(intent)
        }

        btnWomenDress.setOnClickListener {
            editor.putString("categories", "قميص بيت")
            editor.commit()
            intent.putExtra("الاسم", "قميص بيت")
            startActivity(intent)
        }

        btnNightDress.setOnClickListener {
            editor.putString("categories", "فستان سواريه")
            editor.commit()
            intent.putExtra("الاسم", "فستان سواريه")
            startActivity(intent)
        }

        btnWeddingDress.setOnClickListener {
            editor.putString("categories", "فستان فرح")
            editor.commit()
            intent.putExtra("الاسم", "فستان فرح")
            startActivity(intent)
        }
        btnWomenInner.setOnClickListener {
            editor.putString("categories", "داخلي نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "ملابس داخلية نسائي")
            startActivity(intent)
        }
        btnWomenShoes.setOnClickListener {
            editor.putString("categories", "جذمة نسائي")
            editor.commit()
            intent.putExtra("الاسم",  "جذمة نسائي")
            startActivity(intent)
        }

        btnBloverWomen.setOnClickListener {
            editor.putString("categories", "بلوفر نسائي")
            editor.commit()
            intent.putExtra("الاسم", "بلوفر نسائي")

            startActivity(intent)
        }

        btnOtherW.setOnClickListener {
            editor.putString("categories", "ملابس سيدات أصناف أخرى")
            editor.commit()
            intent.putExtra("الاسم",  "ملابس سيدات أصناف أخرى")

            startActivity(intent)
        }
    }
    private fun show(){

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fblousew.jpg?alt=media&token=23da55bf-e0d4-42b3-afae-21188334b717").into(btnWomenBlouse)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fjacketw.jpg?alt=media&token=ae2dacfc-404d-4a11-ac97-13a77ef6897d").into(btnWomenJacket)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fblazerw.jpg?alt=media&token=9313daa5-239a-41bd-8036-ad44a06eba88").into(btnWomenBlazer)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshortw.jpg?alt=media&token=8d6ce842-dc23-4d3b-9501-047d93a0a810").into(btnWomenShort)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbantalon.jpg?alt=media&token=0013f81a-0be9-4c0e-9836-c1ef133c1882").into(btnWomenJeans)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fjebw.jpg?alt=media&token=243d47ca-137e-4498-9676-36dada561816").into(btnWomenSkirt)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbjm.jpg?alt=media&token=f46da921-ca57-4a58-99e3-fee7ed74e015").into(btnWomanBeJama)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fabaya.jpg?alt=media&token=af95a2d7-1c74-429d-902b-6d20cdbe4173").into(btnAbaya)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fesdal.jpg?alt=media&token=1159efbc-07cd-4aea-acee-e74f141125ff").into(btnEsdall)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftarha.jpg?alt=media&token=54a86cbc-6aaa-4101-ac78-42d0ed61f414").into(btnHejab)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fslobitew.jpg?alt=media&token=52b1a4af-c0f4-4150-9576-91c54bb6c50f").into(BtnSolbiteWomen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbb.jpg?alt=media&token=38e351e5-37bc-45f4-8958-47649b80717a").into(btnWomenDress)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdressw.jpg?alt=media&token=4e39d037-dd2e-43c8-aab3-e64e72f851ec").into(btnNightDress)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdressf.jpg?alt=media&token=80845bac-b2a7-4ed2-8679-65b267c9ddc6").into(btnWeddingDress)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fberaw.jpg?alt=media&token=bfaa2c36-2b4d-4b2e-a597-a9013d4a1dde").into(btnWomenInner)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshoes.jpg?alt=media&token=934e44ac-9de7-4146-93fb-cbf276042ed8").into(btnWomenShoes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbloverw.jpg?alt=media&token=6ff9cfe7-1030-40ef-a298-490d72d4a130").into(btnBloverWomen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherW)

    }
}