package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_men_clothes.*

class MenClothes : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_men_clothes)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnMenTShirt.setOnClickListener {
            editor.putString("categories", "تيشيرت رجالي")
            editor.commit()
            intent.putExtra("الاسم", "تيشيرت رجالي")
            startActivity(intent)
        }

        btnMenShirt.setOnClickListener {
            editor.putString("categories", "قميص رجالي")
            editor.commit()
            intent.putExtra("الاسم", "قميص رجالي")
            startActivity(intent)
        }

        btnBloverMen.setOnClickListener {
            editor.putString("categories", "بلوفر رجالي")
            editor.commit()
            intent.putExtra("الاسم", "بلوفر رجالي")
            startActivity(intent)
        }

        btnMenJacket.setOnClickListener {
            editor.putString("categories", "جاكيت رجالي")
            editor.commit()
            intent.putExtra("الاسم", "جاكيت رجالي")
            startActivity(intent)
        }

        btnMenShort.setOnClickListener {
            editor.putString("categories", "شورت رجالي")
            editor.commit()
            intent.putExtra("الاسم", "شورت رجالي")
            startActivity(intent)
        }

        btnMenJeans.setOnClickListener {
            editor.putString("categories", "بنطلون رجالي")
            editor.commit()
            intent.putExtra("الاسم", "بنطلون رجالي")
            startActivity(intent)
        }

        btnMenBeJama.setOnClickListener {
            editor.putString("categories", "بيجاما رجالي")
            editor.commit()
            intent.putExtra("الاسم", "بيجاما رجالي")
            startActivity(intent)
        }

        btnMenSuit.setOnClickListener {
            editor.putString("categories", "بدلة رجالي")
            editor.commit()
            intent.putExtra("الاسم", "بدلة رجالي")
            startActivity(intent)
        }

        btnMenIneer.setOnClickListener {
            editor.putString("categories", "داخلي رجالي")
            editor.commit()
            intent.putExtra("الاسم", "ملابس داخلية رجالي")
            startActivity(intent)
        }

        btnMenShoes.setOnClickListener {
            editor.putString("categories", "جذمة رجالي")
            editor.commit()
            intent.putExtra("الاسم", "جذمة رجالي")
            startActivity(intent)
        }

        btnOtherM.setOnClickListener {
            editor.putString("categories", "ملابس رجالي أصناف اخرى" )
            editor.commit()
            intent.putExtra("الاسم", "ملابس رجالي فئات أخرى" )
            startActivity(intent)
        }
    }

    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkm.jpg?alt=media&token=0a21fa97-be1b-4f63-954e-1498bcd03b1b").into(btnMenShirt)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshir.jpg?alt=media&token=fd7e6610-ed0c-4769-abcd-09bdaf00402b").into(btnMenTShirt)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fblm.jpg?alt=media&token=66fa7930-3468-4c1f-ab8a-c93751297e27").into(btnBloverMen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fjkm.jpg?alt=media&token=8e7d4176-3024-4cec-a218-516b1d7f6b5c").into(btnMenJacket)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshrm.jpg?alt=media&token=c1b48560-5b07-442c-976d-94989effe85b").into(btnMenShort)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbnm.jpg?alt=media&token=663adb95-f71d-458c-8d81-a7107faf12b3").into(btnMenJeans)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbj.jpg?alt=media&token=6d071701-8e71-4aa0-9fe7-61840f1a5c1d").into(btnMenBeJama)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbd.jpg?alt=media&token=46f87551-fbf0-4298-a831-fbc5e260da1c").into(btnMenSuit)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdkh.jpg?alt=media&token=dd9f0453-6a3b-48b4-b796-c5f88661dbcc").into(btnMenIneer)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fshm.jpg?alt=media&token=b2cb0769-850e-4a8c-af7c-8981af1c412f").into(btnMenShoes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherM)
    }
}