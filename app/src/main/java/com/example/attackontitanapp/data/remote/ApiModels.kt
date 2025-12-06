package com.example.attackontitanapp.data.remote

import com.google.gson.annotations.SerializedName

data class CharacterResponse(
    val info: Info,
    val results: List<Character>
)

data class Info(
    val count: Int,
    val pages: Int,
    @SerializedName("next_page") val nextPage: String?,
    @SerializedName("prev_page") val prevPage: String?
)

data class Character(
    val id: Int,
    val name: String,
    val img: String,
    val alias: List<String>,
    val species: List<String>,
    val gender: String?,
    val age: String?,
    val height: String?,
    val relatives: List<Relative>?,
    val birthplace: String?,
    val residence: String?,
    val status: String?,
    val occupation: String?,
    val groups: List<Group>?,
    val roles: List<String>?,
    val episodes: List<String>?
)

data class Relative(
    val family: String,
    val members: List<String>
)

data class Group(
    val name: String,
    val sub_groups: List<String>?
)