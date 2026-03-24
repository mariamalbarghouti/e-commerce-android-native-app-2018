package com.rozana.mall.rozanamall

import java.util.*

class AddGetPostToFirestore(var urlList: ArrayList<String> ,var categories:String,var governorate: String,
                            var price:String,var description: String,var brand:String,
                            var uid: String?, var id: String = "",var date:Date) {
    constructor() : this(ArrayList(), "", "", "","", "","","", Date())
}