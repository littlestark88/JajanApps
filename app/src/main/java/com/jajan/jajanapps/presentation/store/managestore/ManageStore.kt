package com.jajan.jajanapps.presentation.store.managestore

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.domain.product.model.ProductList
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.product.viewmodel.ProductViewModel
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import org.koin.androidx.compose.koinViewModel

@Composable
fun ManageStoreLayout(
    navController: NavController,
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val responsePreferences = ResponsePreferences(context)
    val productStateViewModel by productViewModel.getListProductByStoreId.collectAsState()
    var dataList by remember { mutableStateOf<List<ProductList>>(emptyList()) }
    Column {
        LaunchedEffect(Unit) {
            productViewModel.getListProductListByStoreId(responsePreferences.getStoreId() ?: "")
        }
//        LaunchedEffect(key1 = productStateViewModel) {

//        }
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
        Divider(
            modifier = modifier,
            color = Color.Gray,
            thickness = 1.dp
        )
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (val state = productStateViewModel) {
                is UIState.Loading -> {
                    Toast.makeText(context, "Berhasil1 ", Toast.LENGTH_SHORT).show()
                }

                is UIState.Empty -> {
                    Toast.makeText(context, "Berhasil2 ", Toast.LENGTH_SHORT).show()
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
                        text = "Kamu belum memiliki produk",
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
                        text = "Saat ini kamu belum memiliki produk, silahkan tambah produk dahulu.",
                        textAlign = TextAlign.Center
                    )
                }

                is UIState.Success -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = modifier
                            .padding(start = 16.dp, top = 16.dp)
                            .fillMaxWidth()
                    ) {
                        items(state.data) {
                            ProductListLayout(data = it)
                        }
                    }
                    Toast.makeText(context, "Berhasil3 ", Toast.LENGTH_SHORT).show()
                }

                is UIState.Error -> {
                    Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
                    Log.d("manage store", "ManageStoreLayout: ${state.message}")
                }

            }


        }
        Button(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    end = 16.dp,
                    bottom = 16.dp,
                    start = 16.dp,
                    top = 10.dp
                ),
            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                navController.navigate(HomeScreenNavigation.CreateProduct.route)
            }
        ) {
            Text("Tambah Produk")
        }
    }

}