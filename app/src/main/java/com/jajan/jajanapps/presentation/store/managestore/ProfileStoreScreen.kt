package com.jajan.jajanapps.presentation.store.managestore

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jajan.jajanapps.R
import com.jajan.jajanapps.ui.theme.Purple80

@Composable
fun ProfileStoreScreen(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(
//                    top = 12.dp
            )
            .fillMaxWidth()
    ) {
        Image(
            painter = painterResource(R.drawable.tes),
            contentDescription = "Image",
            modifier = Modifier
                .padding(start = 16.dp, top = 10.dp, bottom = 10.dp, end = 12.dp)
//                    .height(50.dp)
//                    .width(50.dp)
                .size(50.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = modifier
                .padding(8.dp)
        ) {
            Text(
                modifier = modifier.padding(top = 2.dp),
                fontSize = 14.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                text = "Ubah Nama",
            )
            Text(
                fontSize = 12.sp,
                color = Color.Gray,
                fontFamily = FontFamily.SansSerif,
                text = "Atur ulang Nama kamu Disini "
            )
        }
        Spacer(modifier = modifier.weight(1f))
        Button(
            modifier = modifier
                .padding(
                    end = 16.dp,
                    top = 10.dp,
                    bottom = 10.dp,
                    start = 12.dp
                ),
            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
            shape = RoundedCornerShape(8.dp),
            onClick = {

            }
        ) {
            Text("Ubah")
        }
    }
}