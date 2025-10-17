package com.example.recycler_view

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Team(
    val name: String,
    val city: String,
    val foundationYear: Int,
    val leagueTitles: Int,
    val logo: Int
) : Parcelable