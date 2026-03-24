package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_accessories_men.*

class AccessoriesMen : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accessories_men)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")
        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()

        btnHezam.setOnClickListener {
            editor.putString("categories","حزام رجالي" )
            editor.commit()
            intent.putExtra("الاسم", "حزام رجالي" )
            startActivity(intent)
        }

        btnWatchM.setOnClickListener {
            editor.putString("categories","ساعة رجالي")
            editor.commit()
            intent.putExtra("الاسم", "ساعة رجالي")
            startActivity(intent)
        }

        btnMahvazaM.setOnClickListener {
            editor.putString("categories","محفظة رجالي" )
            editor.commit()
            intent.putExtra("الاسم", "محفظة رجالي" )
            startActivity(intent)
        }

        btnScarfM.setOnClickListener {
            editor.putString("categories","سكارف رجالي" )
            editor.commit()
            intent.putExtra("الاسم","سكارف رجالي" )
            startActivity(intent)
        }

        btnSunClassesM.setOnClickListener {
            editor.putString("categories","نظارة رجالي")
            editor.commit()
            intent.putExtra("الاسم","نظارة رجالي" )
            startActivity(intent)
        }

        btnOtherM.setOnClickListener {
            editor.putString("categories","اكسسوار رجال أصناف اخرى")
            editor.commit()
            intent.putExtra("الاسم","اكسسوار رجالي أصناف اخرى" )
            startActivity(intent)
        }

    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fhzm.jpg?alt=media&token=388fc3af-83e0-4f3b-a1c2-117d7cbc0774").into(btnHezam)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsa.jpg?alt=media&token=b40fea2b-4b0d-4dd2-82fc-1e62a1518bf8").into(btnWatchM)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmm.jpg?alt=media&token=6c187aad-8017-4277-8dba-9c778eb52cb0").into(btnMahvazaM)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fnd.jpg?alt=media&token=0381dfba-afe5-44a2-89ca-e50da8713173").into(btnSunClassesM)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsm.jpg?alt=media&token=e76c7a02-3d99-48b8-a73a-4657ad815626").into(btnScarfM)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherM)

    }
}