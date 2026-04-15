package com.example.personalaplication.model

import java.net.URL

//definir que datos existen
/*
name - academicProgram - semester
description - age - city
email - hobbies - pastimes
favoriteSports - interests - image
 */
//usamos data class para almacenar datos
data class Profile(
    val name: String,
    val academicProgram: String,
    val semester: Int,
    val description: String,
    val age: Int,
    val city: String,
    val email: String,
    val hobbies: List<String>,
    val pastimes: List<String>,
    val favoriteSports: List<String>,
    val interests: List<String>,
    val imageResId: Int
)
