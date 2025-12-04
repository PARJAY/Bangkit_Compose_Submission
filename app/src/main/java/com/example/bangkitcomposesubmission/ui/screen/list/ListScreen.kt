package com.example.bangkitcomposesubmission.ui.screen.list

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.bangkitcomposesubmission.SharedViewModel
import com.example.bangkitcomposesubmission.model.AnimeModel
import com.example.bangkitcomposesubmission.model.FakeAnimeDataSource
import com.example.bangkitcomposesubmission.ui.component.AnimeItem
import com.example.bangkitcomposesubmission.ui.navigation.Screen
import com.example.bangkitcomposesubmission.ui.theme.BangkitComposeSubmissionTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navController: NavController,
    sharedviewModel : SharedViewModel,
    animeModel: List<AnimeModel> = FakeAnimeDataSource.animeDummyDataList
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                actions = {
                    IconButton(onClick = {navController.navigate(Screen.AboutScreen.route)}) {
                        Icon(Icons.Filled.Person, "personIcon")
                    }
                },
            )
        }
    ) {
        LazyColumn (
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            items(animeModel) { anime ->
                AnimeItem(anime, Modifier.clickable {
                    sharedviewModel.setAnimeModel(anime)
                    navController.navigate(Screen.DetailScreen.route)
                })
            }
        }
    }
}

@Preview
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun BannerPreview() {
    val sharedviewModel: SharedViewModel = viewModel()
    BangkitComposeSubmissionTheme {
        ListScreen(
            navController = rememberNavController(),
            sharedviewModel,
            animeModel = FakeAnimeDataSource.animeDummyDataList
        )
    }
}