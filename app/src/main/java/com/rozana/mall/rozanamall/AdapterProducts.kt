package com.rozana.mall.rozanamall

import android.content.Context
import android.content.Intent
import android.support.v7.widget.PopupMenu
import android.support.v7.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.android.synthetic.main.adapter_items.view.*

class AdapterProducts(val context: Context, val dataList: ArrayList<AddGetPostToFirestore>)
    : RecyclerView.Adapter<AdapterProducts.ViewHolder>() {

    override fun onCreateViewHolder(p0: ViewGroup, p1: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(p0.context).inflate(R.layout.adapter_items, p0, false)
        return ViewHolder(layoutInflater)
    }

    override fun getItemCount(): Int {
        return dataList.size

    }

    override fun onBindViewHolder(p0: ViewHolder, p1: Int) {
        val data: AddGetPostToFirestore = dataList[p1]
        p0.price.text = data.price
        p0.my_data = data
        Glide.with(context).load(data.urlList[0]).into(p0.imagePost)

    }

    class ViewHolder(view: View, var my_data: AddGetPostToFirestore? = null) : RecyclerView.ViewHolder(view) {
        init {
            view.setOnClickListener {
                val intent = Intent(view.context, More::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                intent.putStringArrayListExtra("photos", my_data?.urlList)
                intent.putExtra("governorate", my_data?.governorate)
                intent.putExtra("price", my_data?.price)
                intent.putExtra("description", my_data?.description)
                intent.putExtra("brand", my_data?.brand)
                intent.putExtra("uid", my_data?.uid)
                intent.putExtra("id", my_data?.id)
                intent.putExtra("categoriesMore", my_data?.categories)
                view.context.startActivity(intent)
            }
            val mAuth = FirebaseAuth.getInstance()
            val uid = mAuth?.currentUser?.uid.toString()
            val db = FirebaseFirestore.getInstance()
            view.setOnLongClickListener {
                if (uid == my_data?.uid) {
                    val popUp = PopupMenu(view.context, it)
                    popUp.inflate(R.menu.edit_delete)
                    popUp.setOnMenuItemClickListener { item ->
                        when (item.itemId) {
       /*                     R.id.itemEdite -> {
                                val intent = Intent(view.context, AddPhoto::class.java)
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                                intent.putExtra("UpdateId", my_data?.id)
                                intent.putExtra("UpdatePrice", my_data?.price)
                                intent.putExtra("UpdateLocation", my_data?.userLocation)
                                intent.putExtra("UpdateCategories", my_data?.categories)
                                intent.putExtra("UpdateGovernorate", my_data?.governorate)
                                intent.putExtra("UpdatePhone", my_data?.userPhone)
                                intent.putExtra("UpdateDescription", my_data?.description)
                                intent.putStringArrayListExtra("UpdatePhotos", my_data?.urlList)
                                intent.putExtra("UpdateUid", my_data?.uid)
                                intent.putExtra("UpdateBrand", my_data?.brand)
                                view.context.startActivity(intent)

                                true
                            }
              */
                            R.id.itemDelete -> {
                                db.collection("Products")
                                        .document("${my_data?.id}")
                                        .delete()
                                        .addOnSuccessListener {
                                            Toast.makeText(view.context, "تم الحذف!", Toast.LENGTH_SHORT).show()
                                        }
                                        .addOnFailureListener {
                                            Toast.makeText(view.context, "فشل!", Toast.LENGTH_SHORT).show()
                                            return@addOnFailureListener
                                        }
                                for (i in 0 until my_data?.urlList!!.size) {
                                    val ref = FirebaseStorage.getInstance().getReferenceFromUrl("${my_data?.urlList!![i]}")
                                    ref.delete()
                                            .addOnFailureListener {
                                                return@addOnFailureListener
                                            }
                                }
                                true
                            }

                            else -> false
                        }
                    }
                    popUp.show(); true
                } else false
            }
        }
        val imagePost = view.imagePost as ImageView
        val price = view.tvPrice as TextView
    }
}