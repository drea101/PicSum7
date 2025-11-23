package com.example.picsumapiapp.model

data class PicsumPhoto(
    val id: String,
    val author: String,
    val width: Int,
    val height: Int,
    val downloadUrl: String
)
