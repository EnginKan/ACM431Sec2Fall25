package com.yeditepe.acm31sec2project.week9.serviceclient

import com.google.gson.annotations.SerializedName

data class Product(
 val id: Int,

 @SerializedName("title")
 val product_title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String
)
