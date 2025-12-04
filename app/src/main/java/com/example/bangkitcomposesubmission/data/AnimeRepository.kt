package com.example.bangkitcomposesubmission.data

import com.example.bangkitcomposesubmission.model.AnimeModel
import com.example.bangkitcomposesubmission.model.FakeAnimeDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class AnimeRepository {

    private val animeList = mutableListOf<AnimeModel>()

    init {
        if (animeList.isEmpty())
            FakeAnimeDataSource.animeDummyDataList.forEach {
                animeList.add(it)
            }
    }

    fun getAllAnimeData(): List<AnimeModel> = animeList

    companion object {
        @Volatile
        private var instance: AnimeRepository? = null

        fun getInstance(): AnimeRepository =
            instance ?: synchronized(this) {
                AnimeRepository().apply {
                    instance = this
                }
            }
    }
}


//    fun getAnimeModelById(animeId: Int): AnimeModel =
//        animeList.first { it.id == animeId }

//    fun updateAnimeModel(animeId: Int, newCountValue: Int): Flow<Boolean> {
//        val index = animeList.indexOfFirst { it.id == animeId }
//
//        val result = if (index >= 0) {
//            val orderReward = animeList[index]
//            animeList[index] =
//                orderReward.copy(anime = orderReward.anime, count = newCountValue)
//            true
//        } else {
//            false
//        }
//        return flowOf(result)
//    }
//
//    fun getAddedAnimeModels(): Flow<List<AnimeModel>> {
//        return getAllRewards()
//            .map { animeList ->
//                animeList.filter { orderReward ->
//                    orderReward.count != 0
//                }
//            }
//    }