package com.rozana.mall.rozanamall

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth
import android.widget.ImageView
import kotlinx.android.synthetic.main.activity_more.*
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore
import com.smarteist.autoimageslider.SliderLayout
import com.smarteist.autoimageslider.SliderView

class More : AppCompatActivity() {

    private var mAuth: FirebaseAuth? = null
    private var db: FirebaseFirestore? = null
    // lateinit var photos: ArrayList<String>
    internal var id: String = ""
    lateinit var uId: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_more)
        supportActionBar?.title ="تفاصيـــل إضافية"

        mAuth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

//comes from AdapterProducts
        id = getIntent().getStringExtra("id")
        uId = getIntent().getStringExtra("uid")
        tvPriceMore.text = getIntent().getStringExtra("price")
        tvDetailsMore.text = getIntent().getStringExtra("description")
        tvBrandMore.text = getIntent().getStringExtra("brand")
        tvGovernorateMore.text = getIntent().getStringExtra("governorate")
        tvGategoryMore.text = getIntent().getStringExtra("categoriesMore")
        profilePhoto.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            intent.putExtra("uidForProfile", uId)
            startActivity(intent)
        }

        btnClose.setOnClickListener {
            finish()
        }

        //   love.setOnClickListener {
        //     love(id!!)
        //}

        sliderPhotos.setIndicatorAnimation(SliderLayout.Animations.FILL)
        sliderPhotos.scrollTimeInSec = 10
        setSliderViews()
        sellerPhoto()
    }

    /*
        private fun love(id: String) {
            var loved=HashMap<String,Any>()
            loved.put("id",id)
            val intent=Intent(this,Love::class.java)
            intent.putExtra("lovedId",id)



            val uid = mAuth?.currentUser?.uid.toString()
            dp!!.collection("Users").document("$uid")
                    .collection("Love").document(id)
                    .set(loved)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Sent", Toast.LENGTH_LONG).show()
                    }
                    .addOnFailureListener(OnFailureListener { e ->
                        Toast.makeText(this, "Failed", Toast.LENGTH_LONG).show()
                    })
        }
    */
    private fun setSliderViews() {
        val photos = getIntent().getStringArrayListExtra("photos")
        for (i in 0 until photos.size) {
            val sliderView = SliderView(this)
            when (i) {
                in 0 until photos.size -> sliderView.setImageUrl(photos[i])
            }
            sliderView.setImageScaleType(ImageView.ScaleType.CENTER_CROP)
            sliderPhotos.addSliderView(sliderView)
        }
    }

    private fun sellerPhoto() {
        db!!.collection("Users").document("$uId")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val document = task.result
                        if (document.exists()) {
                            Glide.with(this).load(document.getString("userPhoto").toString()).into(profilePhoto)
                            tvLocationMore.text = document.getString("userLocation").toString()
                            tvPhoneMore.text =  document.getString("userPhone").toString()
                            tvUserNameMore.text = document.getString("sellerName").toString()
                        }
                    } else {
                    }
                }
    }
}