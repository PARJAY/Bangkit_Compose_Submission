package com.example.bangkitcomposesubmission.ui.screen.about

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.bangkitcomposesubmission.R
import com.example.bangkitcomposesubmission.ui.theme.BangkitComposeSubmissionTheme



@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    navController: NavController,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.navigateUp() }
                    ){
                        Icon(Icons.Filled.ArrowBack, "backIcon")
                    }
                },
            )
        },
        modifier = Modifier
    ) {
        // Column with profile picture, name, and email
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Profile picture
            Spacer(modifier = Modifier.padding(top = 24.dp))
            Image(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = null, // You should provide a meaningful description
                modifier = Modifier
                    .size(300.dp)
                    .clip(CircleShape)
            )

            // Name
            Text(
                text = "Partha_Wijaya",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 12.dp)
            )

            // Email
            Text(
                text = "parthawijaya@student.unud.ac.id",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserProfileScreenPreview() {
    BangkitComposeSubmissionTheme {
//        AboutScreen(navController = rememberNavController())
    }
}