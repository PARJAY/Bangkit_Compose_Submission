package com.example.bangkitcomposesubmission.di

import com.example.bangkitcomposesubmission.data.AnimeRepository

object Injection {
    fun provideRepository(): AnimeRepository = AnimeRepository.getInstance()
}