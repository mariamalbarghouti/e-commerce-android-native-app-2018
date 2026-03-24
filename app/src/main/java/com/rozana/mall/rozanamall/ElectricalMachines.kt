package com.rozana.mall.rozanamall

import android.content.Intent
import android.content.SharedPreferences
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import kotlinx.android.synthetic.main.activity_electrical_machines.*

class ElectricalMachines : AppCompatActivity() {

    private var mShared: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_electrical_machines)
        supportActionBar?.title=getIntent().getStringExtra("الاسم")

        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()
        val intent = Intent(this, Products::class.java)

        show()
        btnPlayStation.setOnClickListener {
            editor.putString("categories", "بلاي ستيشن")
            editor.commit()
            intent.putExtra("الاسم",  "بلاي ستيشن")
            startActivity(intent)
        }

        btnAttary.setOnClickListener {
            editor.putString("categories", "اتاري")
            editor.commit()
            intent.putExtra("الاسم",  "أتاري")
            startActivity(intent)
        }
        btnWashingMachine.setOnClickListener {
            editor.putString("categories", "غسالة ملابس")
            editor.commit()
            intent.putExtra("الاسم",  "غسالة ملابس")
            startActivity(intent)
        }

        btnPlatesMachine.setOnClickListener {
            editor.putString("categories", "غسالة أطباق")
            editor.commit()
            intent.putExtra("الاسم", "غسالة أطباق")
            startActivity(intent)
        }

        btnGas.setOnClickListener {
            editor.putString("categories", "بوتيجاز")
            editor.commit()
            intent.putExtra("الاسم", "بوتيجاز")
            startActivity(intent)
        }

        btnFridge.setOnClickListener {
            editor.putString("categories", "ثلاجة")
            editor.commit()
            intent.putExtra("الاسم", "ثلاجة")
            startActivity(intent)
        }
        btnDep.setOnClickListener {
            editor.putString("categories", "ديبفريزر")
            editor.commit()
            intent.putExtra("الاسم", "ديبفريزر")
            startActivity(intent)
        }

        btnCoolder.setOnClickListener {
            editor.putString("categories", "مبردة")
            editor.commit()
            intent.putExtra("الاسم",  "مبردة")
            startActivity(intent)
        }

        btnMicrowave.setOnClickListener {
            editor.putString("categories", "ميكرويف")
            editor.commit()
            intent.putExtra("الاسم", "ميكرويف")
            startActivity(intent)
        }

        btnMixerJuice.setOnClickListener {
            editor.putString("categories", "خلاط")
            editor.commit()
            intent.putExtra("الاسم", "خلاط")
            startActivity(intent)
        }


        btnMixer.setOnClickListener {
            editor.putString("categories", "عجانه")
            editor.commit()
            intent.putExtra("الاسم", "عجانه")
            startActivity(intent)
        }

        btnHeater.setOnClickListener {
            editor.putString("categories", "سخان")
            editor.commit()
            intent.putExtra("الاسم", "سخان")
            startActivity(intent)
        }

        btnDafaia.setOnClickListener {
            editor.putString("categories", "دفاية")
            editor.commit()
            intent.putExtra("الاسم",  "دفاية")
            startActivity(intent)
        }

        btnFan.setOnClickListener {
            editor.putString("categories", "مروحة")
            editor.commit()
            intent.putExtra("الاسم", "مروحة")
            startActivity(intent)
        }

        btnAireCondition.setOnClickListener {
            editor.putString("categories", "تكييف")
            editor.commit()
            intent.putExtra("الاسم",  "تكييف")
            startActivity(intent)
        }

        btnIron.setOnClickListener {
            editor.putString("categories", "مكواة")
            editor.commit()
            intent.putExtra("الاسم",  "مكواة")
            startActivity(intent)
        }

        btnTv.setOnClickListener {
            editor.putString("categories", "تليفزيون")
            editor.commit()
            intent.putExtra("الاسم", "تليفزيون")
            startActivity(intent)
        }

        btnMack.setOnClickListener {
            editor.putString("categories", "مكنسة")
            editor.commit()
            intent.putExtra("الاسم", "مكنسة")
            startActivity(intent)
        }

        btnMore.setOnClickListener {
            editor.putString("categories", "أدوات كهربية أخرى")
            editor.commit()
            intent.putExtra("الاسم", "أدوات كهربية أخرى")
            startActivity(intent)
        }
    }
    private fun show(){
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fat.jpg?alt=media&token=ccc5fb78-822d-47a5-8be4-140007f1452e").into(btnAttary)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fpl.jpg?alt=media&token=beaede5e-057c-483f-a66f-22c1fdedfded").into(btnPlayStation)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fwa.jpg?alt=media&token=e8fe2cf0-e96f-46c2-b42b-8cb3354c3d39").into(btnPlatesMachine)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkh.jpg?alt=media&token=d41b8090-8b94-4c54-9a15-7768d601b69d").into(btnWashingMachine)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fbdk.jpg?alt=media&token=3b1bce9b-1c74-425a-a03f-838819d95d3a").into(btnGas)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ftl.jpg?alt=media&token=3f0e042a-c607-4cee-aafa-aa986dba1162").into(btnFridge)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdp.jpg?alt=media&token=9265ab16-59da-4516-8bf5-9b58e2a63f03").into(btnDep)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmw.jpg?alt=media&token=1a06e1f6-58f3-41f9-b6c4-74751d056b29").into(btnCoolder)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ffr.jpg?alt=media&token=31506968-3162-444f-bedd-d1d5e0b556e7").into(btnMicrowave)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkhl.jpg?alt=media&token=f32f318b-38c9-4300-a10c-92027a00aa0d").into(btnMixerJuice)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fa.jpg?alt=media&token=0d29e51a-99bf-4b7f-a561-854421d387e3").into(btnMixer)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fs.jpg?alt=media&token=fd852a3a-3701-4096-b644-95339341a9b0").into(btnHeater)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmk.jpg?alt=media&token=c8707b60-a23b-40cc-b012-ce0ca627b291").into(btnIron)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ft.jpg?alt=media&token=8a23fd69-2ec6-44f3-8f74-f75b483fdd54").into(btnTv)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmkn.jpg?alt=media&token=15735ebc-9988-4744-bc3c-6c7a9cfa2a7c").into(btnMack)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ff.jpg?alt=media&token=933f3ff6-cefd-4165-9541-d156383dafa8").into(btnFan)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdf.jpg?alt=media&token=e162ad14-6f98-4fbf-8a4a-bd9952f0f9f0").into(btnDafaia)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Far.jpg?alt=media&token=de130c50-6a79-4573-8e6f-3dceffc4d0f1").into(btnAireCondition)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fok.jpg?alt=media&token=d1730403-5718-4ad7-ae84-6b8fba98c1f6").into(btnMore)
    }
}
