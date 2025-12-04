package com.example.bangkitcomposesubmission

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.bangkitcomposesubmission.model.AnimeModel

class SharedViewModel : ViewModel() {
    private val animeModelData = MutableLiveData<AnimeModel>()

    fun getAnimeModel(): LiveData<AnimeModel> = animeModelData

    fun setAnimeModel(animeModel: AnimeModel) {
        animeModelData.value = animeModel
    }
}