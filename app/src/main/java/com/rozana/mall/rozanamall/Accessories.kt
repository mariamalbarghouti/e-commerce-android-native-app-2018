package com.rozana.mall.rozanamall

import android.content.Intent
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_accessories.*

class Accessories : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accessories)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

       show()
        btnAccessoriesWomen.setOnClickListener {
            val intentWomen = Intent(this,AccessoriesWomen::class.java)
            intentWomen.putExtra("الاسم", "اكسسـوار نسائي")
            startActivity(intentWomen)
        }

        btnAccessoriesMen.setOnClickListener {
            val intentMen = Intent(this,AccessoriesMen::class.java)
            intentMen.putExtra("الاسم", "اكسسـوار رجالي")
            startActivity(intentMen)
        }
    }
    private fun show() {
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Facw.jpg?alt=media&token=1dd4ae32-acc7-44a5-98d3-b83e901bdd1a").into(btnAccessoriesWomen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fac.jpg?alt=media&token=35c65bce-71c0-4ff6-a4c6-d58beb33f6e5").into(btnAccessoriesMen)

    }
}