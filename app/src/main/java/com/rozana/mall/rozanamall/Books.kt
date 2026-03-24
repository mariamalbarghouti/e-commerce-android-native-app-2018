package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_books.*

class Books : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_books)
        supportActionBar?.title = getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnDine.setOnClickListener {
            editor.putString("categories", "كتب دينية")
            editor.commit()
            intent.putExtra("الاسم", "كتب دينية")
            startActivity(intent)
        }

        btnAdapModargam.setOnClickListener {
            editor.putString("categories", "أدب مترجم")
            editor.commit()
            intent.putExtra("الاسم", "كتب أدب مترجم")
            startActivity(intent)
        }

        btnKhaial.setOnClickListener {
            editor.putString("categories", "خيال علمي")
            editor.commit()
            intent.putExtra("الاسم", "كتب خيــال علمي")
            startActivity(intent)
        }

        btnRwaya.setOnClickListener {
            editor.putString("categories", "روايات")
            editor.commit()
            intent.putExtra("الاسم", "روايات")
            startActivity(intent)
        }

        btnAdapAraby.setOnClickListener {
            editor.putString("categories", "ادب عربي")
            editor.commit()
            intent.putExtra("الاسم", "كتب أدب عربي")
            startActivity(intent)
        }

        btnThakafia.setOnClickListener {
            editor.putString("categories", "ثقافية")
            editor.commit()
            intent.putExtra("الاسم", "كتب ثقافية")
            startActivity(intent)
        }

        btnAtfal.setOnClickListener {
            editor.putString("categories", "أطفال")
            editor.commit()
            intent.putExtra("الاسم", "كتب أطفال")
            startActivity(intent)
        }

        btnTariekh.setOnClickListener {
            editor.putString("categories", "تاريخ")
            editor.commit()
            intent.putExtra("الاسم", "كتب تاريخ")
            startActivity(intent)
        }

        btnElmNafes.setOnClickListener {
            editor.putString("categories", "علم نفس")
            editor.commit()
            intent.putExtra("الاسم", "كتب علم نفس")
            startActivity(intent)
        }

        btnFalsafa.setOnClickListener {
            editor.putString("categories", "فلسفة ومنطق")
            editor.commit()
            intent.putExtra("الاسم", "كتب فلسفة ومنطق")
            startActivity(intent)
        }

        btnMo3gam.setOnClickListener {
            editor.putString("categories","معاجم" )
            editor.commit()
            intent.putExtra("الاسم", "معاجم" )
            startActivity(intent)
        }
        btnTbkh.setOnClickListener {
            editor.putString("categories","طبخ" )
            editor.commit()
            intent.putExtra("الاسم", "كتب طبخ" )
            startActivity(intent)
        }
        btnSport.setOnClickListener {
            editor.putString("categories","كتب رياضية" )
            editor.commit()
            intent.putExtra("الاسم", "كتب رياضية")
            startActivity(intent)
        }
        btnElm.setOnClickListener {
            editor.putString("categories","كتب علمية" )
            editor.commit()
            intent.putExtra("الاسم", "كتب علمية")
            startActivity(intent)
        }
        btnOkhra.setOnClickListener {
            editor.putString("categories","كتب اخرى" )
            editor.commit()
            intent.putExtra("الاسم", "كتب فئات أخرى" )
            startActivity(intent)
        }

    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Felm.jpg?alt=media&token=932f3488-0e83-4d15-997b-82ad76137979").into(btnElm)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fry.jpg?alt=media&token=130d6a31-8553-4bf1-9248-f632aded5d43").into(btnSport)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmd.jpg?alt=media&token=9bd10859-1970-418e-b913-dc4cdff097ed").into(btnTbkh)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmaa.jpg?alt=media&token=a44b48f0-8cea-42e1-8945-8acb0ef5aa1e").into(btnMo3gam)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmn.jpg?alt=media&token=6d44c5a0-6d3e-469b-9985-0cd50fdd02a6").into(btnFalsafa)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fal.jpg?alt=media&token=7f5788c0-e115-4376-a660-8792404144e0").into(btnElmNafes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fatfl.jpg?alt=media&token=ef484a04-5dc1-465b-9f2e-dac63b4c2e58").into(btnAtfal)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fadb.jpg?alt=media&token=23c95001-e561-44b0-bc7c-ced4be749233").into(btnAdapAraby)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Frw.jpg?alt=media&token=32f19f3a-122e-4078-9cb5-5c5634154835").into(btnRwaya)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdn.jpg?alt=media&token=ee36efe1-3656-410e-8e70-5cc8510a191b").into(btnDine)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbam.jpg?alt=media&token=96fb17f1-8a78-41c6-b295-81027ef2eddb").into(btnAdapModargam)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftha.jpg?alt=media&token=ceeb9647-8209-45eb-b239-370d949848e0").into(btnThakafia)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftar.jpg?alt=media&token=34b113b6-8a8e-4b4a-9c97-e52afc2a20af").into(btnTariekh)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOkhra)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkhi.jpg?alt=media&token=51028932-700d-456c-adce-60f7f48c1c51").into(btnKhaial)

    }
}