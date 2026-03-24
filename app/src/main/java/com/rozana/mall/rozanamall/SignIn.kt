package com.rozana.mall.rozanamall

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import com.google.firebase.auth.FirebaseAuth
import kotlinx.android.synthetic.main.activity_sign_in.*
import android.app.AlertDialog
import android.view.View
import android.widget.Toast
import com.google.android.gms.tasks.Task
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.android.synthetic.main.forget_password.view.*

class SignIn : AppCompatActivity() {

    private var mAuth: FirebaseAuth? = null
    private var db: FirebaseFirestore? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)
        supportActionBar?.title="تسجيل الدخول"


        mAuth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val view = layoutInflater.inflate(R.layout.forget_password, null)
        val alertBuilder = AlertDialog.Builder(this)
        alertBuilder.setView(view)
        val alertDialog = alertBuilder.create()

        btnSignIn.setOnClickListener {
            val email = etEmailSignIn.text.toString()
            val passward = etPasswordSignIn.text.toString()
            if (email.isEmpty() || passward.isEmpty()) {
                Toast.makeText(this, "أدخل بريـــدك الألكتروني ورقمك السري", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            } else {
                progressBarSignIn.visibility=View.VISIBLE
                FirebaseAuth.getInstance().signInWithEmailAndPassword(email, passward)
                        .addOnSuccessListener {
                            val intent=Intent(this,MainActivity::class.java)
                            Toast.makeText(this, "تم تســجيل الدخول بنجاح", Toast.LENGTH_LONG).show()
                            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK.or(Intent.FLAG_ACTIVITY_NEW_TASK)
                            startActivity(intent)
                        }
                        .addOnFailureListener {
                            Toast.makeText(this, "تفقد بريـــدك الألكتروني ورقمك السري", Toast.LENGTH_LONG).show()
                            progressBarSignIn.visibility=View.GONE
                            return@addOnFailureListener
                        }
            }
        }

        tvNewAccount.setOnClickListener {
            val intent = Intent(this, SignUp::class.java)
            startActivity(intent)
        }

        tvForgetPassword.setOnClickListener {
            alertDialog.show()
        }

        view.btnResetDialog.setOnClickListener {
            val tvForgetEmailDialog = view.tvForgetEmailDialog.text.toString()
            if (tvForgetEmailDialog.isNotEmpty()) {
                mAuth!!.sendPasswordResetEmail(tvForgetEmailDialog)
                        .addOnCompleteListener { task: Task<Void> ->
                            if (task.isComplete) {
                                Toast.makeText(applicationContext, "تفقد بــريدك الألكتروني", Toast.LENGTH_LONG).show()
                            } else {
                                Toast.makeText(applicationContext, "حدث خطأ", Toast.LENGTH_LONG).show()
                                return@addOnCompleteListener
                            }
                        }
                alertDialog.dismiss()
            } else Toast.makeText(applicationContext, "أدخل بريــدك الألكتــروني", Toast.LENGTH_LONG).show()
        }
    }
}