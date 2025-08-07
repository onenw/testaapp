package com.william.testa.data

data class Machines(
    val name:String,
    val description:String,
    val image_url:String,
    val id:Int?= null,
    val created_at:String? = null
)