package com.rozana.mall.rozanamall

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.RadioButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_add_photo.*
import kotlinx.android.synthetic.main.categories.view.*
import android.support.v7.app.AlertDialog
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import com.google.firebase.storage.FirebaseStorage
import kotlinx.android.synthetic.main.governorate.view.*
import com.smarteist.autoimageslider.SliderView
import java.util.*
import kotlin.collections.ArrayList
import com.esafirm.imagepicker.features.ImagePicker
import java.io.File

class AddPhoto : AppCompatActivity() {

    private var dp: FirebaseFirestore? = null
    private var mAuth: FirebaseAuth? = null
    private var radioButtonGovernorate: RadioButton? = null
    private var radioSelectedGovernorate: String? = null
    internal var id: String = ""
    private var radioButtonCategories: RadioButton? = null
    private var radioSelectedCategories: String? = null
    var arrayListPhoto: ArrayList<String> = ArrayList()
    private var uriList: ArrayList<Uri> = ArrayList()
    val uid = FirebaseAuth.getInstance().uid

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_photo)
        supportActionBar?.title="إضافة سلعة"

        mAuth = FirebaseAuth.getInstance()
        dp = FirebaseFirestore.getInstance()
/*
عشان التعديل
        val bundle = intent.extras
        if (bundle != null) {
            etCategories.text = bundle.getString("UpdateCategories")
            etGovernorateAddPhoto.text = bundle.getString("UpdateGovernorate")
            etBrand.setText(bundle.getString("UpdateBrand"))
            etDetails.setText(bundle.getString("UpdateDescription"))
            etPrice.setText(bundle.getString("UpdatePrice"))
            id = bundle.getString("UpdateId")
            photo.setIndicatorAnimation(SliderLayout.Animations.FILL)
            photo.scrollTimeInSec = 10
            setSliderViews()
        }
*/
        photo.setOnClickListener {
            ImagePicker.create(this).start()
        }

        val viewCategories = layoutInflater.inflate(R.layout.categories, null)
        val alertBuilderCategories = AlertDialog.Builder(this)
        alertBuilderCategories.setView(viewCategories)
        val radioIdCategories = viewCategories.radioGroupCategories.checkedRadioButtonId
        radioButtonCategories = viewCategories?.findViewById(radioIdCategories)
        val alertDialogCategories = alertBuilderCategories.create()

        etCategories.setOnClickListener {
            alertDialogCategories.show()
        }

        viewCategories.btnSaveCategories.setOnClickListener {
            val radioIdType = viewCategories.radioGroupCategories.checkedRadioButtonId
            radioButtonCategories = viewCategories?.findViewById(radioIdType)
            radioSelectedCategories = radioButtonCategories?.text.toString()
            if(radioSelectedCategories.equals("null")){
                Toast.makeText(this,"اختر فئة مناسبة أولاً",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            etCategories.text = radioSelectedCategories
            alertDialogCategories.dismiss()
        }

        val view = layoutInflater.inflate(R.layout.governorate, null)
        val alertBuilder = AlertDialog.Builder(this)
        alertBuilder.setView(view)
        val radioId = view.radioGroup.checkedRadioButtonId
        radioButtonGovernorate = view?.findViewById(radioId)
        val alertDialog = alertBuilder.create()

        etGovernorateAddPhoto.setOnClickListener {
            alertDialog.show()
        }

        view.btnSaveGovernorate.setOnClickListener {
            val radioIdGovernorate = view.radioGroup.checkedRadioButtonId
            radioButtonGovernorate = view?.findViewById(radioIdGovernorate)
            radioSelectedGovernorate = radioButtonGovernorate?.text.toString()
            if(radioSelectedGovernorate.equals("null")){
                Toast.makeText(this,"اختر محافظة أولاً",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            etGovernorateAddPhoto.text = radioSelectedGovernorate
            alertDialog.dismiss()
        }

        btnSavePost.setOnClickListener {
            val price = etPrice.text.toString()
            val details = etDetails.text.toString()
            val brand = etBrand.text.toString()
            val intent = Intent(this, MainActivity::class.java)

            //if (id.isNotEmpty()) {
            //  x == true
            //  userPhoto()
            //  startActivity(intent)
            //} else {
            if (details.isNullOrEmpty() || price.isNullOrEmpty() || brand.isNullOrEmpty() || radioSelectedGovernorate == null
                    || radioSelectedCategories == null || uriList.size == 0) {
                Toast.makeText(this, "ادخل جميع البيانات", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            progressBarPhoto.visibility=View.VISIBLE
            uploadPhotos()
            startActivity(intent)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (ImagePicker.shouldHandle(requestCode, resultCode, data)) {
            val images = ImagePicker.getImages(data)
            for (i in 0 until images.count()) {
                val photoUri = Uri.fromFile(File(images[i].path))
                uriList.add(photoUri)
                displayPhotos(photoUri)
            }
        } else {
            Toast.makeText(this, "حاول ثانية", Toast.LENGTH_LONG).show()
        }
        super.onActivityResult(requestCode, resultCode, data)
    }

    private fun displayPhotos(photoUri: Uri) {
        val sliderView = SliderView(this)
        sliderView.imageUrl = photoUri.toString()
        sliderView.setImageScaleType(ImageView.ScaleType.CENTER_CROP)
        photo.addSliderView(sliderView)
    }

    private fun uploadPhotos() {
        val mPath = dp!!.collection("Products").document().getId()
        AddGetPostToFirestore().id = mPath
        for (i in 0 until uriList.size) {
            val photosFileName = UUID.randomUUID().toString()
           val ref = FirebaseStorage.getInstance().getReference("/Posts/$mPath/$photosFileName")
            ref.putFile(uriList[i])
                    .addOnSuccessListener {
                        ref.downloadUrl
                                .addOnSuccessListener {
                                    arrayListPhoto.add(it.toString())
                                    if (i == uriList.size - 1)
                                        store(arrayListPhoto, mPath)
                                }
                    }
                    .addOnFailureListener {
                        progressBarPhoto.visibility=View.GONE
                        return@addOnFailureListener
                    }
        }
    }

    private fun store(Photos: ArrayList<String>, id: String) {

        val about = AddGetPostToFirestore(Photos, radioButtonCategories?.text.toString(),
                radioButtonGovernorate?.text.toString(), etPrice.text.toString(), etDetails.text.toString(),
                etBrand.text.toString(), uid, id,Date())
        dp!!.collection("Products").document(id)
                .set(about)
                .addOnSuccessListener {
                    Toast.makeText(this, "تم الإرسال", Toast.LENGTH_LONG).show()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "فشل", Toast.LENGTH_LONG).show()
                    progressBarPhoto.visibility=View.GONE
                }
    }
}
/*
    private fun setSliderViews() {
        val photosUpdate = getIntent().getStringArrayListExtra("UpdatePhotos")
        for (i in 0 until photosUpdate.size) {
            val sliderView = SliderView(this)
            when (i) {
                in 0 until photosUpdate.size -> sliderView.setImageUrl(photosUpdate[i])
            }
            sliderView.setImageScaleType(ImageView.ScaleType.CENTER_CROP)
            photo.addSliderView(sliderView)
        }
    }

    private fun update(photo: String?, location: String?, phone: String?) {
        val photosUpdate = getIntent().getStringArrayListExtra("UpdatePhotos")
        val data =AddGetPostToFirestore(photosUpdate, radioButtonCategories?.text.toString(),
                radioButtonGovernorate?.text.toString(), etPrice.text.toString(), etDetails.text.toString(),
                etBrand.text.toString(), location, uid, photo, id, phone)

        dp!!.collection("Products")
                .document(id)
                .set(data)
                .addOnSuccessListener {
                    Toast.makeText(this, "Note has been updated!", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Note could not be updated!", Toast.LENGTH_SHORT).show()
                }
    }*/