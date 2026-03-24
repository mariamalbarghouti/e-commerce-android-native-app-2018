package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_mobilia.*

class Mobilia : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mobilia)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnSofra.setOnClickListener {
            editor.putString("categories", "سفرة")
            editor.commit()
            intent.putExtra("الاسم", "سفرة")
            startActivity(intent)
        }

        btnSalon.setOnClickListener {
            editor.putString("categories", "صالون")
            editor.commit()
            intent.putExtra("الاسم",  "صالون")
            startActivity(intent)
        }
        btnAntra.setOnClickListener {
            editor.putString("categories", "انرية")
            editor.commit()
            intent.putExtra("الاسم",  "أنرية")
            startActivity(intent)
        }

        btnRoom.setOnClickListener {
            editor.putString("categories", "غرفة نوم كبيرة")
            editor.commit()
            intent.putExtra("الاسم",  "غرفة نوم كبيرة")
            startActivity(intent)
        }

        btnRoomChildren.setOnClickListener {
            editor.putString("categories", "غرفة نوم أطفال")
            editor.commit()
            intent.putExtra("الاسم", "غرفة نوم أطفال")
            startActivity(intent)
        }

        btnKitchen.setOnClickListener {
            editor.putString("categories", "مطبخ")
            editor.commit()
            intent.putExtra("الاسم", "مطبخ")
            startActivity(intent)
        }

        btnMoreMobilia.setOnClickListener {
            editor.putString("categories", "موبيليا اخرى")
            editor.commit()
            intent.putExtra("الاسم", "موبيليا فئات أخرى")
            startActivity(intent)
        }
    }
    private fun show(){

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fso.jpg?alt=media&token=c6295c02-6784-493b-b06d-d198f78f9fc3").into(btnSofra)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsalon.jpg?alt=media&token=31593e54-d3c2-4cad-81e9-fc9093a5b8ff").into(btnSalon)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fantre.jpg?alt=media&token=d8a16b41-1b05-4893-9b79-1b676ba849aa").into(btnAntra)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbed_larg.jpg?alt=media&token=f71fa323-81cf-45c1-b972-3a95b19b0621").into(btnRoom)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsmall_bed.jpg?alt=media&token=1910d925-46c8-40fa-aeda-993b20a9a9c0").into(btnRoomChildren)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmatbakh.jpg?alt=media&token=e7cda44f-e6e4-4c88-96d5-42b3afa3cdb2").into(btnKitchen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnMoreMobilia)

    }
}