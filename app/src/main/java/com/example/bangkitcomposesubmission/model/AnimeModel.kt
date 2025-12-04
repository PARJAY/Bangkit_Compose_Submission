package com.example.bangkitcomposesubmission.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AnimeModel(
    val animeName: String,
    val releaseDate: String,
    val studioName: String,
    val totalAndDurationEpisode: String,
    val rating: Double,
    val genreList: List<String>,
    val animeCover: String,
    val description: String
) : Parcelable