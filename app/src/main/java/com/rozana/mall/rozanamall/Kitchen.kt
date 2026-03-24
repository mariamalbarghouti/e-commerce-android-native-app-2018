package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_kitchen.*

class Kitchen : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kitchen)
        supportActionBar?.title = getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnHelal.setOnClickListener {
            editor.putString("categories", "حلل")
            editor.commit()
            intent.putExtra("الاسم", "حلل")
            startActivity(intent)
        }

        btnCubsJuice.setOnClickListener {
            editor.putString("categories", "كوبيات عصير")
            editor.commit()
            intent.putExtra("الاسم", "كوبيات عصير")
            startActivity(intent)
        }

        btnPlate.setOnClickListener {
            editor.putString("categories", "أطباق")
            editor.commit()
            intent.putExtra("الاسم", "أطباق")
            startActivity(intent)
        }

        btnSeny.setOnClickListener {
            editor.putString("categories", "صيني")
            editor.commit()
            intent.putExtra("الاسم", "صيني")
            startActivity(intent)
        }

        btnOtherTools.setOnClickListener {
            editor.putString("categories", "أدوات مطبخ أخرى")
            editor.commit()
            intent.putExtra("الاسم", "أدوات مطبخ أخرى")
            startActivity(intent)
        }

        btnShay.setOnClickListener {
            editor.putString("categories", "كوبيات شاي")
            editor.commit()
            intent.putExtra("الاسم", "كوبيات شاي")
            startActivity(intent)
        }

        btnCoffee.setOnClickListener {
            editor.putString("categories", "فنجان قهوه")
            editor.commit()
            intent.putExtra("الاسم", "فنجان قهوة")
            startActivity(intent)
        }

        btnSawany.setOnClickListener {
            editor.putString("categories", "صواني تقديم")
            editor.commit()
            intent.putExtra("الاسم", "صواني تقديم")
            startActivity(intent)
        }

        btnTasa.setOnClickListener {
            editor.putString("categories", "طاسة")
            editor.commit()
            intent.putExtra("الاسم", "طاسة")
            startActivity(intent)
        }

        btnBaradTea.setOnClickListener {
            editor.putString("categories", "براد شاي")
            editor.commit()
            intent.putExtra("الاسم", "براد شاي")
            startActivity(intent)
        }

        btnKanaka.setOnClickListener {
            editor.putString("categories", "كنكة قهوة")
            editor.commit()
            intent.putExtra("الاسم", "كنكة قهوة")
            startActivity(intent)
        }

        btnElab.setOnClickListener {
            editor.putString("categories", "علب ثلاجة")
            editor.commit()
            intent.putExtra("الاسم", "علب ثلاجة")
            startActivity(intent)
        }

        btnBoolat.setOnClickListener {
            editor.putString("categories", "بولات")
            editor.commit()
            intent.putExtra("الاسم", "بولات")
            startActivity(intent)
        }

        btnHalawyat.setOnClickListener {
            editor.putString("categories", "ادوات حلويات")
            editor.commit()
            intent.putExtra("الاسم", "أدوات حلويات")
            startActivity(intent)
        }

        btnTakmShay.setOnClickListener {
            editor.putString("categories", "طقم شاي")
            editor.commit()
            intent.putExtra("الاسم", "طقم شاي")
            startActivity(intent)
        }

        btnSawanyForn.setOnClickListener {
            editor.putString("categories", "صواني فرن")
            editor.commit()
            intent.putExtra("الاسم", "صواني فرن")
            startActivity(intent)
        }

        btnFork.setOnClickListener {
            editor.putString("categories", "شوك")
            editor.commit()
            intent.putExtra("الاسم", "شوك")
            startActivity(intent)
        }

        btnMkharef.setOnClickListener {
            editor.putString("categories", "ادوات غرف")
            editor.commit()
            intent.putExtra("الاسم", "أدوات غرف")
            startActivity(intent)
        }

        btnPlastic.setOnClickListener {
            editor.putString("categories", "بلاستيكات")
            editor.commit()
            intent.putExtra("الاسم", "بلاستيكات")
            startActivity(intent)
        }

        btnMag.setOnClickListener {
            editor.putString("categories", "مج")
            editor.commit()
            intent.putExtra("الاسم", "مج")
            startActivity(intent)
        }

        btnBar.setOnClickListener {
            editor.putString("categories", "برطمانات")
            editor.commit()
            intent.putExtra("الاسم", "برطمانات")
            startActivity(intent)
        }

        btnMa.setOnClickListener {
            editor.putString("categories", "معالق")
            editor.commit()
            intent.putExtra("الاسم", "معالق")
            startActivity(intent)
        }

        btnKnife.setOnClickListener {
            editor.putString("categories", "سكاكين")
            editor.commit()
            intent.putExtra("الاسم", "سكاكين")
            startActivity(intent)
        }

        btnCleare.setOnClickListener {
            editor.putString("categories", "ادوات تنظيف")
            editor.commit()
            intent.putExtra("الاسم", "أدوات تنظيف")
            startActivity(intent)
        }

        btnKawaleb.setOnClickListener {
            editor.putString("categories", "قوالب كيك")
            editor.commit()
            intent.putExtra("الاسم", "قوالب كيك")
            startActivity(intent)
        }
        btnCas.setOnClickListener {
            editor.putString("categories", "كاسات")
            editor.commit()
            intent.putExtra("الاسم", "كاسات")
            startActivity(intent)
        }
        btnAsha.setOnClickListener {
            editor.putString("categories", "طقم عشا")
            editor.commit()
            intent.putExtra("الاسم", "طقم عشا")
            startActivity(intent)
        }

    }

    private fun show() {
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fhel.jpg?alt=media&token=f7ac4adc-c27c-45cf-a494-da69fadbbe1a").into(btnHelal)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcs.jpg?alt=media&token=675899f9-eddb-412d-a143-8e1dabce8838").into(btnShay)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fase.jpg?alt=media&token=74536fb8-3b61-475c-bb29-c9c33c2bcb9d").into(btnCubsJuice)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fplat.jpg?alt=media&token=d28e252b-0ce2-4de4-b3d0-a6ea3127060f").into(btnPlate)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fse.jpg?alt=media&token=7d2edbf0-d182-4227-9993-c7e207b59513").into(btnSeny)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcofee.jpg?alt=media&token=096cacc0-1484-4993-979a-063bd19e8415").into(btnCoffee)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftasa.jpg?alt=media&token=b8211b89-155a-45d4-a563-f397dfbec98b").into(btnTasa)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftray.jpg?alt=media&token=eacc8911-f9ea-46df-85e7-128e5d895838").into(btnSawany)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkn.jpg?alt=media&token=2637d514-b004-4230-aae1-aaf1d52031ef").into(btnKanaka)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Felab.jpg?alt=media&token=fce989cc-4944-45d2-af4d-509b1b10d40b").into(btnElab)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbo.jpg?alt=media&token=809f2127-5f55-43cd-8ba0-d381347bc9be").into(btnBoolat)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcake.jpg?alt=media&token=282bb209-daeb-463f-a148-4dbed1a28a80").into(btnHalawyat)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbrs.jpg?alt=media&token=d1022a10-87e7-4aac-bffb-aea0294bbfca").into(btnTakmShay)

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbr.jpg?alt=media&token=e3cd0be4-d63c-4758-b96f-5d2d49206dbe").into(btnBaradTea)

        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftn.jpg?alt=media&token=13589d0c-7276-4ba2-ba6a-e71a02267226").into(btnCleare)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmal.jpg?alt=media&token=b61f10a0-fb66-46db-9c60-f1b79007773b").into(btnMa)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkwc.jpg?alt=media&token=115abc8c-c274-4f7d-b02b-886270455d62").into(btnKawaleb)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fma.jpg?alt=media&token=9f3938da-bd9f-4b56-bc04-e8cbed16d3e8").into(btnMag)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fknife.jpg?alt=media&token=dfe44d27-f909-4bbf-8431-abc9a7b58bae").into(btnKnife)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fcas.jpg?alt=media&token=cdfd3559-106c-4a3f-a9a1-40c45b54372f").into(btnCas)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbar.jpg?alt=media&token=8acefc81-5c88-4509-b8de-1e140184e282").into(btnBar)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fasha.jpg?alt=media&token=40d7efa1-0116-4f85-b05e-9e90a2dd5df9").into(btnAsha)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fblast.jpg?alt=media&token=95df5fca-ecb3-416d-b34e-bf85717d0dc6").into(btnPlastic)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmagh.jpg?alt=media&token=cc244f4f-49be-4458-941a-3b0f813002e0").into(btnMkharef)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ffork.jpg?alt=media&token=31585799-4cc4-460c-8210-0dd41c6b21a8").into(btnFork)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsawn.jpg?alt=media&token=ea2f7009-3d03-4c82-a830-2f0126ee2d7e").into(btnSawanyForn)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnOtherTools)
    }
}