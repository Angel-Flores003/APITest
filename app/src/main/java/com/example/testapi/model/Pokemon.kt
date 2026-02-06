package com.example.testapi.model

import com.google.gson.annotations.SerializedName
import java.util.Objects

data class Pokemon(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("weight")
    val weight: Int,
    @SerializedName("height")
    val height: Int,
//    @SerializedName("species")
//    val species: List<Specie>
)

data class Specie(
    @SerializedName("name")
    val name: String,
    @SerializedName("url")
    val url: String
)