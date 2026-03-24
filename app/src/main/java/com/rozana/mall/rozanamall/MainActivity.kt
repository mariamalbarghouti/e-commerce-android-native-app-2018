package com.rozana.mall.rozanamall

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.view.View
import android.widget.PopupMenu
import com.google.firebase.auth.FirebaseAuth
import kotlinx.android.synthetic.main.activity_main.*
import android.support.v7.app.AlertDialog
import android.widget.RadioButton
import android.widget.Toast
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.governorate.view.*

class MainActivity : AppCompatActivity() {

    private var mShared: SharedPreferences? = null
    private var radioButtonGovernorate: RadioButton? = null
    private var radioSelected: String? = null
    var dp: FirebaseFirestore? = null

    private var mAuth: FirebaseAuth? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportActionBar?.title = "روزنا مول"

        mAuth = FirebaseAuth.getInstance()
        dp = FirebaseFirestore.getInstance()
        val intent = Intent(this, Products::class.java)
        val view = layoutInflater.inflate(R.layout.governorate, null)
        val alertBuilder = AlertDialog.Builder(this)
        alertBuilder.setView(view)
        val radioId = view.radioGroup.checkedRadioButtonId
        radioButtonGovernorate = view?.findViewById(radioId)
        val alertDialog = alertBuilder.create()
        mShared = getSharedPreferences("mShared", 0)
        val editor = mShared!!.edit()

        isSeller()
        show()
        btnAddPost.setOnClickListener {
            val intentAddPhoto = Intent(this, AddPhoto::class.java)
            startActivity(intentAddPhoto)

        }

        sellerAccount.setOnClickListener {
            val intentProfile = Intent(this, Profile::class.java)
            intentProfile.putExtra("haveProfile", true)
            startActivity(intentProfile)
        }

        tvChooseGovernoate.setOnClickListener {
            alertDialog.show()
        }

        view.btnSaveGovernorate.setOnClickListener {
            val radioIdGovernorate = view.radioGroup.checkedRadioButtonId
            radioButtonGovernorate = view?.findViewById(radioIdGovernorate)
            radioSelected = radioButtonGovernorate?.text.toString()
            if (radioSelected.equals("null")) {
                Toast.makeText(this, "اختر محافظة أولاً", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val editor = mShared!!.edit()
            editor.putString("governorate", radioSelected)
            tvChooseGovernoate.text = radioSelected
            editor.commit()
            alertDialog.dismiss()
        }

        books.setOnClickListener {
            governorate()
            val intentBooks = Intent(this, Books::class.java)
            intentBooks.putExtra("الاسم", "كتــب")
            startActivity(intentBooks)
        }

        makeup.setOnClickListener {
            governorate()
            editor.putString("categories", "ميك اب")
            editor.commit()
            intent.putExtra("الاسم", "ميك اب")
            startActivity(intent)
        }

        clothes.setOnClickListener {
            governorate()
            val intentClothes = Intent(this, Clothes::class.java)
            intentClothes.putExtra("الاسم", "ملابــس")
            startActivity(intentClothes)
        }

        vehicles.setOnClickListener {
            governorate()
            val intentVehicles = Intent(this, Vehicles::class.java)
            intentVehicles.putExtra("الاسم", "مركبات")
            startActivity(intentVehicles)
        }

        electricalMachines.setOnClickListener {
            governorate()
            val intentElectricalMachines = Intent(this, ElectricalMachines::class.java)
            intentElectricalMachines.putExtra("الاسم", "أدوات كهربيه")
            startActivity(intentElectricalMachines)
        }

        kitchen.setOnClickListener {
            governorate()
            val intentKitchen = Intent(this, Kitchen::class.java)
            intentKitchen.putExtra("الاسم", "أدوات مطبــخ")
            startActivity(intentKitchen)
        }

        furniture.setOnClickListener {
            governorate()
            val intentFurniture = Intent(this, Furniture::class.java)
            intentFurniture.putExtra("الاسم", "مفروشات")
            startActivity(intentFurniture)
        }

        mobilia.setOnClickListener {
            governorate()
            val intentMobilia = Intent(this, Mobilia::class.java)
            intentMobilia.putExtra("الاسم", "موبيليا")
            startActivity(intentMobilia)
        }

        ceramic.setOnClickListener {
            governorate()
            editor.putString("categories", "سيراميك")
            editor.commit()
            intent.putExtra("الاسم", "سيراميك")
            startActivity(intent)
        }

        electronics.setOnClickListener {
            governorate()
            val intentElectronics = Intent(this, Electronics::class.java)
            intentElectronics.putExtra("الاسم", "الكترونيات")
            startActivity(intentElectronics)
        }

        games.setOnClickListener {
            governorate()
            editor.putString("categories", "العاب")
            editor.commit()
            intent.putExtra("الاسم", "العــاب")
            startActivity(intent)
        }

        strings.setOnClickListener {
            governorate()
            editor.putString("categories", "خيوط")
            editor.commit()
            intent.putExtra("الاسم", "خيوط")
            startActivity(intent)
        }

        cloth.setOnClickListener {
            governorate()
            editor.putString("categories", "قماش")
            editor.commit()
            intent.putExtra("الاسم", "قمــاش")
            startActivity(intent)
        }

        handMade.setOnClickListener {
            governorate()
            val intentHandMade = Intent(this, HandMade::class.java)
            intentHandMade.putExtra("الاسم", "مشغولات يدوية")
            startActivity(intentHandMade)
        }

        gift.setOnClickListener {
            governorate()
            editor.putString("categories", "هدايا")
            editor.commit()
            intent.putExtra("الاسم", "هدايــا")
            startActivity(intent)
        }

        selver.setOnClickListener {
            governorate()
            val intentSelver = Intent(this, Selver::class.java)
            intentSelver.putExtra("الاسم", "فضيات")
            startActivity(intentSelver)
        }

        golden.setOnClickListener {
            governorate()
            val intentGolden = Intent(this, Golden::class.java)
            intentGolden.putExtra("الاسم", "ذهــب")
            startActivity(intentGolden)
        }

        btnBabies.setOnClickListener {
            governorate()
            editor.putString("categories", "مستلزمات أطفال")
            editor.commit()
            intent.putExtra("الاسم", "مستلزمات أطفال")
            startActivity(intent)
        }

        btnAntique.setOnClickListener {
            governorate()
            editor.putString("categories", "انتيكات")
            editor.commit()
            intent.putExtra("الاسم", "انتيكات")
            startActivity(intent)
        }

        btnAccessories.setOnClickListener {
            governorate()
            val intentAccessories = Intent(this, Accessories::class.java)
            intentAccessories.putExtra("الاسم", "إكسسوار")
            startActivity(intentAccessories)
        }

        btnSittings.setOnClickListener {
            val popUpMenu = PopupMenu(this, it)
            popUpMenu.inflate(R.menu.settings)
            popUpMenu.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.itemContactUs -> {
                        try {
                            val uri = Uri.parse("market://details?id=com.rozana.mall.rozanamall")
                            val intent = Intent(Intent.ACTION_VIEW)

                            intent.data = uri
                            startActivity(intent)
                            true

                        } catch (e: Exception) {
                            val uri = Uri.parse("https://play.google.com/store/apps/details?id=com.rozana.mall.rozanamall")
                            val intent = Intent(Intent.ACTION_VIEW)
                            intent.data = uri
                            startActivity(intent)
                            true
                        }
                    }
                    R.id.itemSignOut -> {
                        FirebaseAuth.getInstance().signOut()
                        val intent = Intent(this, AppTheme::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK.or(Intent.FLAG_ACTIVITY_NEW_TASK)
                        startActivity(intent)
                        true
                    }
                    else -> false
                }
            }
            popUpMenu.show()
        }
    }

    private fun governorate() {
        val dataBack = getSharedPreferences("mShared", 0)
        tvChooseGovernoate.text = dataBack.getString("governorate", "اضغط هنا لإختيار محافظة")
        if (tvChooseGovernoate.text == "اضغط هنا لإختيار محافظة") {
            Toast.makeText(this, "اختر محافظةأولاًُ", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun isSeller() {
        val uid = FirebaseAuth.getInstance().uid
        if (uid != null) {
            btnAddPost.visibility = View.VISIBLE
            sellerAccount.visibility = View.VISIBLE
            sellerPhoto()
        }

        btnSittings.visibility = View.VISIBLE
        tvChooseGovernoate.visibility = View.VISIBLE
        progressBar.visibility = View.GONE
    }

    private fun sellerPhoto() {
        val uid = mAuth?.currentUser?.uid.toString()
        dp!!.collection("Users").document("$uid")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val document = task.result
                        if (document.exists()) {
                            //  if (document.getString("heIs").toString() == ("بــائع")) {
                            //   btnAddPost.visibility = View.VISIBLE
                            //  sellerAccount.visibility = View.VISIBLE
                            Glide.with(this).load(document.getString("userPhoto").toString()).into(sellerAccount)

                        }
                    }
                }
    }

    //  btnSittings.visibility = View.VISIBLE
    //tvChooseGovernoate.visibility = View.VISIBLE
    //progressBar.visibility = View.GONE
    private fun defaultPhoto() {

    }
    private fun show() {
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmak.jpg?alt=media&token=e7568f3b-a9c7-42f5-bb42-e634a0014a5a").into(makeup)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fba.jpg?alt=media&token=42deaa83-8980-4fbd-bb3a-e7ea3b0b1ffb").into(books)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Facc.jpg?alt=media&token=ffc5b6c4-e795-482b-8641-36312969d028").into(btnAccessories)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fhd.jpg?alt=media&token=2da93328-79f8-4d0c-bf64-c40af541e22a").into(clothes)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2F%D9%85%D8%B1%D9%83%D8%A8%D8%A7%D8%AA.jpg?alt=media&token=b9e96fd5-63fd-429d-9f05-cec75d8f1ee5").into(vehicles)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fk.jpg?alt=media&token=c998a4b1-add6-42a2-87ac-596a9b059593").into(electricalMachines)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkit.jpg?alt=media&token=4be8ee77-b879-442f-97d0-afff7c5da820").into(kitchen)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmfr.jpg?alt=media&token=e39222ef-24c3-4a72-922b-2d8126ff5b05").into(furniture)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmo.jpg?alt=media&token=1756d117-863e-4936-b483-aa914868f0f1").into(mobilia)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fsr.jpg?alt=media&token=9c8f4848-ba7c-4fb7-8a18-c40bcbc0c2d5").into(ceramic)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmb.jpg?alt=media&token=f6f63e89-9fd2-4e42-9771-937f79649767").into(electronics)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fgames.jpg?alt=media&token=bcafc63a-f844-49de-8c98-3b788b71fb27").into(games)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkt.jpg?alt=media&token=f03ff7b2-f3e1-45ca-8f1f-b879ef93c111").into(strings)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fkms.jpg?alt=media&token=ad23396b-6325-44ac-a837-6cf1d12ec567").into(cloth)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fmsh.jpg?alt=media&token=a843cde0-55f0-4ce4-83b9-b77f33152616").into(handMade)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fgi.jpg?alt=media&token=9ec1178d-4a1e-4a68-abd3-dcd1d85062a5").into(gift)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fdh.jpg?alt=media&token=9c1b4fe3-29f4-4595-a455-21f0541007a3").into(golden)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Ffda.jpg?alt=media&token=20b6274b-a7fa-4a00-8791-bcd8e7446ddd").into(selver)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fatf.jpg?alt=media&token=88e1fdbd-1161-48f2-b6c0-35d477ecc5f8").into(btnBabies)
        Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/rozanamall-b105c.appspot.com/o/subIcons%2Fan.jpg?alt=media&token=158353d0-8c91-4a62-8b3d-d64e1002aee7").into(btnAntique)
    }
}