package com.jajan.jajanapps.presentation.store.managestore

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jajan.jajanapps.R

@Composable
fun TopBarTittleScreen(
    modifier: Modifier = Modifier
) {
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
                .padding(start = 12.dp, bottom = 16.dp, top = 12.dp),
            text = "Kelola Toko",
            fontSize = 16.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif
        )

    }
}