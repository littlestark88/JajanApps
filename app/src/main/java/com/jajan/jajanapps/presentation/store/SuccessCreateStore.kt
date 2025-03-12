package com.jajan.jajanapps.presentation.store

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jajan.jajanapps.R

@Composable
fun SuccessCreateStoreLayout(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Column {
        Spacer(modifier = modifier
            .weight(1f)
        )
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.account),
                contentDescription = "Image Register Success"
            )
            Text(
                modifier = modifier
                    .padding(
                        top = 12.dp
                    ),
                fontSize = 16.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                text = "Toko Berhasil Dibuat",
                textAlign = TextAlign.Center
            )
            Text(
                modifier = modifier.padding(
                    top = 12.dp,
                    start = 60.dp,
                    end = 60.dp
                ),
                fontSize = 14.sp,
                color = Color.Gray,
                fontFamily = FontFamily.SansSerif,
                text = "Selamat toko kamu berhasil dibuat. temukan tempat makan favorit kamu",
                textAlign = TextAlign.Center
            )
        }
        Spacer(modifier = modifier
            .weight(1f)
        )
        Button(
            modifier = modifier
                .padding(16.dp)
                .fillMaxWidth(),

            onClick = { }) {
            Text(text = "Kelola toko")
        }
    }
}