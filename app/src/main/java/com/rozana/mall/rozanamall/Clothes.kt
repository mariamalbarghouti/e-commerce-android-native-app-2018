package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_clothes.*

class Clothes : AppCompatActivity() {
    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clothes)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()

        val intent = Intent(this,Products::class.java)

        show()
        btnMenClothes.setOnClickListener {
            val intentMen = Intent(this,MenClothes::class.java)
            intentMen.putExtra("الاسم", "ملابس رجالية")
            startActivity(intentMen)
        }
        btnWomenClothes.setOnClickListener {
            val intentWoman = Intent(this,WomenClothes::class.java)
            intentWoman.putExtra("الاسم","ملابس نسائية" )
            startActivity(intentWoman)
        }

        btnBabyBoy.setOnClickListener {
            val intentBoy = Intent(this,BoyClothes::class.java)
            intentBoy.putExtra("الاسم", "ملابس أطفال ولاد")
            startActivity(intentBoy)
        }

        btnBabyGirls.setOnClickListener {
            val intentGirls = Intent(this,GirlsClothes::class.java)
            intentGirls.putExtra("الاسم", "ملابس أطفال بنات")
            startActivity(intentGirls)
        }

        btnBackBag.setOnClickListener {
            editor.putString("categories", "شنطة ظهر")
            editor.commit()
            intent.putExtra("الاسم", "شنط ظهر")
            startActivity(intent)
        }

        btnHandBag.setOnClickListener {
            editor.putString("categories", "شنطة يد")
            editor.commit()
            intent.putExtra("الاسم", "شنط يد")
            startActivity(intent)
        }

        btnTravelBag.setOnClickListener {
            editor.putString("categories", "شنطة سفر")
            editor.commit()
            intent.putExtra("الاسم", "شنط سفر")
            startActivity(intent)
        }

    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fwomen.jpg?alt=media&token=621a511d-8bb1-495a-a86a-2da0add48750").into(btnWomenClothes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Frg.jpg?alt=media&token=4c1494d9-344d-4233-83c7-2bebc83399eb").into(btnMenClothes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcg.jpg?alt=media&token=60851f6b-6608-42f0-8216-dc28c557b14a").into(btnBabyGirls)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftf.jpg?alt=media&token=5cb0776f-5788-46dc-ae36-c838eabbafc7").into(btnBabyBoy)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsy.jpg?alt=media&token=2fb4ca19-5b8b-4155-acc2-102fdb1d5526").into(btnHandBag)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsz.jpg?alt=media&token=257cbc96-8e3f-486c-acd6-1b7298066647").into(btnBackBag)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsf.jpg?alt=media&token=54b52cb9-a0fc-46ed-9ef8-0b6b4e561b35").into(btnTravelBag)

    }
}
