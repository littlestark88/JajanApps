package com.jajan.jajanapps.presentation.store.managestore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.jajan.jajanapps.R
import com.jajan.jajanapps.domain.product.model.ProductList
import com.jajan.jajanapps.ui.theme.DMSansFamily
import com.jajan.jajanapps.ui.theme.Purple80

@Composable
fun ProductListLayout(
    modifier: Modifier = Modifier,
    data: ProductList
) {

    Card(
        modifier = modifier
            .padding(8.dp)
            .height(280.dp)
            .width(151.dp)
            .background(color = Color.White),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Image(
                painter = rememberAsyncImagePainter(model = data.imageProduct),
                contentDescription = "product.name",
                contentScale = ContentScale.Crop,
                modifier = modifier
                    .fillMaxWidth()
                    .height(140.dp)
            )

            Text(
                modifier = modifier
                    .padding(start = 12.dp, top = 10.dp),
                text = "Rp. ${data.price}",
                fontSize = 14.sp,
                color = Purple80,
                fontFamily = DMSansFamily,
                fontWeight = FontWeight.Bold
            )
            Text(
                modifier = modifier
                    .padding(start = 12.dp, top = 6.dp),
                text = data.nameProduct,
                fontSize = 14.sp,
                color = Color.Black,
                fontFamily = DMSansFamily,
                fontWeight = FontWeight.Bold
            )
            Spacer(
                modifier = modifier.weight(1f)
            )
            Button (
                modifier = modifier

                    .padding(
                        start = 12.dp, end = 12.dp, bottom = 6.dp
                    )
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Purple80),
                shape = RoundedCornerShape(8.dp),
                onClick = {

                },
            ) {
                Text("Ubah")
            }
        }
    }
}
