package com.example.bangkitcomposesubmission.ui.screen.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bangkitcomposesubmission.SharedViewModel

@Composable
fun DetailScreen(
    sharedviewModel : SharedViewModel
) {
    val anime = sharedviewModel.getAnimeModel()

    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Row with anime details
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = anime.value?.animeCover,
                    contentDescription = "anime Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(width = 120.dp, height = 150.dp),
                )

                Spacer(modifier = Modifier.width(16.dp))

                // Text details
                Column {
                    Text(text = anime.value!!.animeName, fontSize = 20.sp, modifier = Modifier.padding(bottom = 16.dp))
                    Text(text = "Studio: ${anime.value?.studioName}", fontSize = 14.sp)
                    Text(text = "Duration: ${anime.value?.totalAndDurationEpisode}", fontSize = 14.sp)
                    Text(text = "Rating: ${anime.value?.rating}", fontSize = 14.sp)
                    Text(text = "Release Date: ${anime.value?.releaseDate}", fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Text for "Genre List"
            Text(text = "Genre List", fontSize = 16.sp, fontWeight = FontWeight.Bold)

            // Text (genre list from animeModel)
            Text(text = anime.value!!.genreList.joinToString(", "), fontSize = 14.sp)

            Spacer(modifier = Modifier.height(16.dp))

            // Text for "Deskripsi"
            Text(text = "Deskripsi", fontSize = 16.sp, fontWeight = FontWeight.Bold)

            // Text (deskripsi from animeModel)
            Text(text = anime.value!!.description, fontSize = 14.sp)
        }
    }
}

// Debugging and Preview
//@Preview
//@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
//@Composable
//private fun BannerPreview() {
//    BangkitComposeSubmissionTheme {
//        DetailScreen(
//            FakeAnimeDataSource.animeDummyDataList[0]
//        )
//    }
//}