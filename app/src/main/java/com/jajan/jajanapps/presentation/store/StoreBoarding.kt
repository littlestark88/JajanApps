package com.jajan.jajanapps.presentation.store

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jajan.jajanapps.R
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.emptyhandler.validateEmailField
import com.jajan.jajanapps.utils.emptyhandler.validatePhoneNumber
import com.jajan.jajanapps.utils.emptyhandler.validateRePassword

@Composable
fun StoreBoarding(
    modifier: Modifier = Modifier,
) {
    Column {
        Row(
            modifier = modifier
                .drawBehind {
                    val shadowHeight = 6.dp.toPx()
                    clipRect {
                        translate(left = 0f, top = size.height - shadowHeight) {
                            drawRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Black.copy(alpha = 0.1f),
                                        Color.Transparent
                                    ),
                                    startY = 0f,
                                    endY = shadowHeight
                                ),
                                size = size.copy(height = shadowHeight)
                            )
                        }
                    }
                }
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
        ) {
            Image(
                modifier = modifier
                    .padding(start = 12.dp, bottom = 16.dp, top = 12.dp),
                painter = painterResource(id = R.drawable.arrow_back),
                contentDescription = "Logo"
            )
            Text(
                modifier = modifier
                    .padding(start = 12.dp, bottom = 12.dp, top = 12.dp),
                text = "Kelola toko",
                fontSize = 16.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif
            )

        }
        Row(
            modifier = modifier
                .clickable {

                }
                .padding(
                    top = 12.dp
                )
                .fillMaxWidth()
        ) {
            Icon(
                modifier = modifier
                    .padding(
                        start = 16.dp,
                        top = 10.dp,
                        bottom = 10.dp
                    )
                    .clip(CircleShape),
                painter = painterResource(id = R.drawable.document_cloud),
                contentDescription = "Logo"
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
                        start = 16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Purple80),
                shape = RoundedCornerShape(8.dp),
                onClick = {

                }) {
                Text(text = "Ubah")

            }
        }
        Divider(
            color = Color.Gray,
            thickness = 1.dp
        )
        Button(
            modifier = modifier
                .padding(
                    end = 16.dp,
                    top = 10.dp,
                    bottom = 10.dp,
                    start = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
            shape = RoundedCornerShape(8.dp),
            onClick = {

            }) {
            Text(text = "Verifikasi Store")

        }
    }
}

@Preview(showBackground = true)
@Composable
fun StoreBoardingPreview() {
    StoreBoarding()
}