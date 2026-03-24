package com.rozana.mall.rozanamall

import android.support.v7.app.AppCompatActivity
import android.app.AlertDialog
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.activity_sign_up.*
import kotlinx.android.synthetic.main.governorate.view.*

class SignUp : AppCompatActivity() {

    private var db: FirebaseFirestore? = null
    private var mAuth: FirebaseAuth? = null
    private var radioButtonGovernorate: RadioButton? = null
    private var mShared: SharedPreferences? = null
    private var radioSelectedGovernorate: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)
        supportActionBar?.title="تسجيل الدخول لأول مرة"
/*
            <RadioGroup
                android:id="@+id/radioGroupYou"
                android:layout_width="0dp"
                android:layout_height="96dp"
                android:layout_marginTop="8dp"
                app:layout_constraintEnd_toEndOf="@+id/etPassword"
                app:layout_constraintStart_toStartOf="@+id/etPassword"
                app:layout_constraintTop_toBottomOf="@+id/tvGovernorateMore">

                <RadioButton
                    android:id="@+id/btnSaller"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:text="@string/btnSaller" />

                <RadioButton
                    android:id="@+id/btnClient"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:layout_weight="1"
                    android:text="@string/btnClient" />

            </RadioGroup>*/

        mAuth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val view = layoutInflater.inflate(R.layout.governorate, null)
        val alertBuilder = AlertDialog.Builder(this)
        alertBuilder.setView(view)
        val radioId = view.radioGroup.checkedRadioButtonId
        radioButtonGovernorate = view?.findViewById(radioId)
        val alertDialog = alertBuilder.create()
        mShared = getSharedPreferences("mShared", 0)


        tvGovernorateMore.setOnClickListener {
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
            val editor = mShared!!.edit()
            editor.putString("governorate", radioSelectedGovernorate)
            tvGovernorateMore.text = radioSelectedGovernorate
            editor.commit()
            alertDialog.dismiss()
        }

        etHaveAccount.setOnClickListener {
            val intent = Intent(this, SignIn::class.java)
            startActivity(intent)
        }

        btnSaveSignUp.setOnClickListener {
            performRegister()
        }
    }

    private fun performRegister() {
        val email = etEmail.text.toString()
        val password = etPassword.text.toString()
        if (email.isEmpty() || radioSelectedGovernorate == null || password.isEmpty()) {
            Toast.makeText(this, "أدخل جميع البيانات", Toast.LENGTH_LONG).show()
            return
        } else {
            progressBarSignUp.visibility = View.VISIBLE
            FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener {
                        if (!it.isSuccessful){
                            progressBarSignUp.visibility = View.GONE
                            Toast.makeText(this, "أدخل معلومات صحيحه", Toast.LENGTH_LONG).show()
                            return@addOnCompleteListener
                        }else saveUserToFireStore()
                    }
        }
    }

    private fun saveUserToFireStore() {
        val uid = mAuth?.currentUser?.uid.toString()
        val setUser = com.rozana.mall.rozanamall.UserInfoToDatabase(uid)
        val userUid = FirebaseAuth.getInstance().uid ?: ""
        db!!.document("Users/$userUid").set(setUser)
                .addOnCompleteListener {
                    if (it.isSuccessful) {
                        isSellerSginUp()
                        Toast.makeText(this, "تم تســجيل الدخول بنجاح", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(this, "حاول ثانية", Toast.LENGTH_LONG).show()
                        progressBarSignUp.visibility = View.GONE
                        return@addOnCompleteListener
                    }
                }
    }
    private fun isSellerSginUp() {
        val intentToMoreInfo = Intent(this, EditeProfile::class.java)
            intentToMoreInfo.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK.or(Intent.FLAG_ACTIVITY_NEW_TASK)
            intentToMoreInfo.putExtra("firstTime", true)
            startActivity(intentToMoreInfo)
        progressBarSignUp.visibility = View.GONE
    }
}