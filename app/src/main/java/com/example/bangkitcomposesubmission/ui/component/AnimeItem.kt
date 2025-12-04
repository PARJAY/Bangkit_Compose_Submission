package com.example.bangkitcomposesubmission.ui.component

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bangkitcomposesubmission.R
import com.example.bangkitcomposesubmission.model.AnimeModel
import com.example.bangkitcomposesubmission.model.FakeAnimeDataSource
import com.example.bangkitcomposesubmission.ui.theme.BangkitComposeSubmissionTheme

@Composable
fun AnimeItem (
    animeModel: AnimeModel,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        AsyncImage(
            model = animeModel.animeCover,
            contentDescription = "anime Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(100.dp)
                .background(Color.Gray)
        )

        // Column with text
        Column(
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .fillMaxWidth()
                .padding(start = 16.dp),
            Arrangement.SpaceEvenly
        ) {
            Text(
                text = animeModel.animeName,
                fontSize = 24.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Text(
                text = animeModel.genreList.joinToString(", "),
                fontSize = 14.sp,
            )

            Text(
                text = "Rating: ${animeModel.rating}",
                fontSize = 18.sp,
            )
        }
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AnimeItemPreview() {
    BangkitComposeSubmissionTheme {
        Surface {
            AnimeItem(
                FakeAnimeDataSource.animeDummyDataList[0]
            )
        }
    }
}