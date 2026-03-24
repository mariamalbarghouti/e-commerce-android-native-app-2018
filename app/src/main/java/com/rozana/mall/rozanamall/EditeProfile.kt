package com.rozana.mall.rozanamall

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.support.v4.app.ActivityCompat
import android.view.View
import android.widget.Toast
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.android.synthetic.main.activity_edite_profile.*
import com.google.firebase.storage.FirebaseStorage
import java.io.File

 class EditeProfile : AppCompatActivity() {

    private var selectedPhotoUri: Uri? = null
    private var db: FirebaseFirestore? = null
    private var mAuth: FirebaseAuth? = null
    val userUid = FirebaseAuth.getInstance().uid ?: ""
    var uploadUserPhoto:String?=null
     private var x=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edite_profile)
        supportActionBar?.title="تعديــل المعلومات الشخصية"

        mAuth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        profile_image.setOnClickListener {
           checkPermission()
        }
        val firstTime = getIntent().getBooleanExtra("firstTime", false)
        if (firstTime == false) {
            GetDataForEdite()
            btnExit.visibility=View.VISIBLE
        } else Visible()

        btnExit.setOnClickListener {
            finish()
        }
        btnSaveChanges.setOnClickListener {
            if (firstTime == true) {
                if (x==0||etNameEdite.text.toString().isEmpty() ||
                        etPhoneEdite.text.toString().isEmpty()||etLocationEdite.text.toString().isEmpty()) {
                    Toast.makeText(this, "ادخل جميع البيانات", Toast.LENGTH_LONG).show()
                    return@setOnClickListener
                }
                uploadPhoto()
                progressBarUserInfo.visibility = View.VISIBLE
            } else {
                try {
                    UserPhoto()
                    uploadPhoto()
                } catch (e: Exception) {
                    saveUserInfoToFirebase(uploadUserPhoto)
                }
            }
        }
    }
     private fun Visible(){
         profile_image.visibility=View.VISIBLE
         btnSaveChanges.visibility=View.VISIBLE
         etLocationEdite.visibility=View.VISIBLE
         etPhoneEdite.visibility=View.VISIBLE
         etNameEdite.visibility=View.VISIBLE
         progressBarUserInfo.visibility=View.GONE
     }

     private fun checkPermission() {
         if (Build.VERSION.SDK_INT >= 23) {
             if (ActivityCompat.checkSelfPermission(this,
                             android.Manifest.permission.READ_EXTERNAL_STORAGE) !=
                     PackageManager.PERMISSION_GRANTED) {
                 requestPermissions(arrayOf(android.Manifest.permission.READ_EXTERNAL_STORAGE), 1001)
                 return
             }else pickImage()
         }else {
             pickImage()
             }
         }


     override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
         when(requestCode){
             1001->{
                 if(grantResults[0]==PackageManager.PERMISSION_GRANTED){
                     pickImage()
                 }else{
                     Toast.makeText(this,"تم رفض الدخول لصورك",Toast.LENGTH_LONG).show()
                 }
             }
             else->super.onRequestPermissionsResult(requestCode, permissions, grantResults)
         }
     }
     private fun pickImage(){
         val intent = Intent(Intent.ACTION_PICK,android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
         startActivityForResult(intent, 1000)
     }


     override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
         super.onActivityResult(requestCode, resultCode, data)
         if (requestCode == 1000 && resultCode == Activity.RESULT_OK && data != null) {

                 selectedPhotoUri = data.data
                 val filePathColum = arrayOf(MediaStore.Images.Media.DATA)
             val cursor=contentResolver.query(selectedPhotoUri,filePathColum,null,null,null)
             cursor.moveToFirst()
             val columnIndex=cursor.getColumnIndex(filePathColum[0])
             val picturePath=cursor.getString(columnIndex)
             cursor.close()
             profile_image.setImageBitmap(BitmapFactory.decodeFile(picturePath))
         }
     }

    private fun UserPhoto() {
        db!!.document("Users/$userUid")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val document = task.result
                        if (document.exists()) {
                           uploadUserPhoto =document.getString("userPhoto").toString()
                        }
                    }
                }
    }

     private fun uploadPhoto() {
        val ref = FirebaseStorage.getInstance().getReference("/Users/$userUid")
        ref.putFile(selectedPhotoUri!!)
                .addOnSuccessListener {
                    ref.downloadUrl.addOnSuccessListener {
                       saveUserInfoToFirebase(it.toString())
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(this, "حدث خطأ", Toast.LENGTH_LONG).show()
                    progressBarUserInfo.visibility = View.GONE
                    return@addOnFailureListener
                }

    }

    private fun saveUserInfoToFirebase(userPhoto: String?) {
        val setSellerInfo = SellerInfoToFirestore(userPhoto, etNameEdite.text.toString(), etPhoneEdite.text.toString()
                , etLocationEdite.text.toString())

        db!!.document("Users/$userUid").set(setSellerInfo, SetOptions.merge())
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        Toast.makeText(this, "تم بنجاح", Toast.LENGTH_LONG).show()
                        val intent = Intent(this, MainActivity::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK.or(Intent.FLAG_ACTIVITY_NEW_TASK)
                        startActivity(intent)
                    } else {
                        Toast.makeText(this, "حاول ثانية", Toast.LENGTH_LONG).show()
                        progressBarUserInfo.visibility = View.GONE
                        return@addOnCompleteListener
                    }
                }

    }
    private fun GetDataForEdite() {
        db!!.document("Users/$userUid")
                .get()
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val document = task.result
                        if (document.exists()) {
                            uploadUserPhoto=document.getString("userPhoto").toString()
                            Glide.with(this).load(uploadUserPhoto).into(profile_image)
                            etNameEdite.setText(document.getString("sellerName").toString())
                            etLocationEdite.setText(document.getString("userLocation").toString())
                            etPhoneEdite.setText(document.getString("userPhone").toString())
                            Visible()
                        }
                    }
                }
    }
}