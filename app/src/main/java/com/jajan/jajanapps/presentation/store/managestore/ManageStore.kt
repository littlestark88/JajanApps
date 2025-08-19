package com.jajan.jajanapps.presentation.store.managestore

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.product.viewmodel.ProductViewModel
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import org.koin.androidx.compose.koinViewModel
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.paging.compose.itemKey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageStoreLayout(
    navController: NavController,
    modifier: Modifier = Modifier,
    productViewModel: ProductViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val responsePreferences = ResponsePreferences(context)
//    val productStateViewModel by productViewModel.getListProductByStoreId.collectAsStateWithLifecycle()
//    val pagingItems = (productStateViewModel as? UIState.Success)?.data?.collectAsLazyPagingItems()
    val lazyPagingItems = productViewModel
        .getListProductFlow(responsePreferences.getStoreId() ?: "")
        .collectAsLazyPagingItems()

    val isRefreshing by remember { mutableStateOf(false) }

    Column {
        val loadState = lazyPagingItems.loadState
//        LaunchedEffect(Unit) {
//            productViewModel.getListProductListByStoreId(responsePreferences.getStoreId() ?: "")
//        }
        TopBarTittleScreen()
        HorizontalDivider(
            modifier = modifier,
            thickness = 1.dp,
            color = Color.Gray
        )
        ProfileStoreScreen()
        Box {
            when {
                loadState.refresh is LoadState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                loadState.refresh is LoadState.Error -> {
                    val error = (loadState.refresh as LoadState.Error).error
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Gagal memuat: ${error.message ?: "Unknown"}")
                        Button(onClick = { lazyPagingItems.retry() }) {
                            Text("Coba lagi")
                        }
                    }
                }

                loadState.refresh is LoadState.NotLoading && lazyPagingItems.itemCount == 0 -> {
                    Column {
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
                }

                else -> {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = modifier
                            .fillMaxSize()
                    ) {
                        items(
                            count = lazyPagingItems.itemCount,
                            key = lazyPagingItems.itemKey { it.id }) { i ->
                            lazyPagingItems[i]?.let { product ->
                                ProductListLayout(data = product)
                            }
                        }
                        item(span = { GridItemSpan(2) }) {
                            when (loadState.append) {
                                is LoadState.Loading -> {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator()
                                    }
                                }

                                is LoadState.Error -> {
                                    val error = (loadState.append as LoadState.Error).error

                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.padding(16.dp)
                                    ) {
                                        Text("Gagal memuat: ${error.message ?: "Unknown"}")
                                        Button(onClick = { lazyPagingItems.retry() }) {
                                            Text("Coba lagi")
                                        }
                                    }

                                }

                                else -> {}
                            }
                        }

                    }
                }
            }
//            when (val state = productStateViewModel) {
//                is UIState.Loading -> {
//                    Toast.makeText(context, "Berhasil1 ", Toast.LENGTH_SHORT).show()
//                }
//
//                is UIState.Empty -> {
//                    Toast.makeText(context, "Berhasil2 ", Toast.LENGTH_SHORT).show()
//
//                }
//
//                is UIState.Success -> {
//                    val flow = state.data
//                    val items = flow.collectAsLazyPagingItems()
//
//                    val pullRefreshState = rememberPullToRefreshState()
//
//                    val loadState = items.loadState
//                    val isAppendLoading = loadState.append is LoadState.Loading
//                    val isAppendError = loadState.append is LoadState.Error
//                    val isRefreshLoading = loadState.refresh is LoadState.Loading
//                    val isRefreshError = loadState.refresh is LoadState.Error
//
//                    when {
//                        isRefreshLoading -> {
//                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//                                CircularProgressIndicator()
//                            }
//                        }
//                        isRefreshError -> {
//                            val error = (loadState.refresh as LoadState.Error).error
//                            Column(
//                                modifier = Modifier
//                                    .fillMaxSize()
//                                    .padding(16.dp),
//                                verticalArrangement = Arrangement.Center,
//                                horizontalAlignment = Alignment.CenterHorizontally
//                            ) {
//                                Text("Gagal memuat: ${error.message ?: "Unknown"}")
//                                Button(onClick = { items.retry() }) {
//                                    Text("Coba lagi")
//                                }
//                            }
//                        }
//                        items.itemCount == 0 -> {
//                            Column {
//                                Image(
//                                    painter = painterResource(id = R.drawable.account),
//                                    contentDescription = "Image Register Success"
//                                )
//                                Text(
//                                    modifier = modifier
//                                        .padding(
//                                            top = 12.dp
//                                        ),
//                                    fontSize = 16.sp,
//                                    color = Color.Black,
//                                    fontWeight = FontWeight.Bold,
//                                    fontFamily = FontFamily.SansSerif,
//                                    text = "Kamu belum memiliki produk",
//                                    textAlign = TextAlign.Center
//                                )
//                                Text(
//                                    modifier = modifier.padding(
//                                        top = 12.dp,
//                                        start = 60.dp,
//                                        end = 60.dp
//                                    ),
//                                    fontSize = 14.sp,
//                                    color = Color.Gray,
//                                    fontFamily = FontFamily.SansSerif,
//                                    text = "Saat ini kamu belum memiliki produk, silahkan tambah produk dahulu.",
//                                    textAlign = TextAlign.Center
//                                )
//                            }
//                        }
//                        else -> {
//                            LazyVerticalGrid(
//                                columns = GridCells.Fixed(2),
//                                modifier = modifier
//                                    .fillMaxSize()
//                            ) {
//                                items(
//                                    count = items.itemCount,
//                                    key = { i -> items[i]?.id ?: i }) { i ->
//                                    items[i]?.let { product ->
//                                        ProductListLayout(data = product)
//                                    }
//                                }
//                                if (isAppendLoading) {
//                                    item(span = { GridItemSpan(2) }) {
//                                        Box(
//                                            modifier = Modifier
//                                                .fillMaxWidth()
//                                                .height(48.dp),
//                                            contentAlignment = Alignment.Center
//                                        ) {
//                                            CircularProgressIndicator()
//                                        }
//                                    }
//                                }
//
//                                if (isAppendError) {
//                                    val error = (loadState.append as LoadState.Error).error
//                                    item(span = { GridItemSpan(2) }) {
//                                        Column(
//                                            horizontalAlignment = Alignment.CenterHorizontally,
//                                            modifier = Modifier.padding(16.dp)
//                                        ) {
//                                            Text("Gagal memuat: ${error.message ?: "Unknown"}")
//                                            Button(onClick = { items.retry() }) {
//                                                Text("Coba lagi")
//                                            }
//                                        }
//                                    }
//                                }
//                            }
//                        }
//                    }
//
//
////                    val vs = rememberPagingVisualState(items)
//
//
//
////                    when {
////                        vs.showInitialLoading -> Toast.makeText(
////                            context,
////                            "Loading ",
////                            Toast.LENGTH_SHORT
////                        ).show()
////
////                        vs.showEmpty -> {
////                            Image(
////                                painter = painterResource(id = R.drawable.account),
////                                contentDescription = "Image Register Success"
////                            )
////                            Text(
////                                modifier = modifier
////                                    .padding(
////                                        top = 12.dp
////                                    ),
////                                fontSize = 16.sp,
////                                color = Color.Black,
////                                fontWeight = FontWeight.Bold,
////                                fontFamily = FontFamily.SansSerif,
////                                text = "Kamu belum memiliki produk",
////                                textAlign = TextAlign.Center
////                            )
////                            Text(
////                                modifier = modifier.padding(
////                                    top = 12.dp,
////                                    start = 60.dp,
////                                    end = 60.dp
////                                ),
////                                fontSize = 14.sp,
////                                color = Color.Gray,
////                                fontFamily = FontFamily.SansSerif,
////                                text = "Saat ini kamu belum memiliki produk, silahkan tambah produk dahulu.",
////                                textAlign = TextAlign.Center
////                            )
////                        }
////
////                        else -> {
////                            LazyVerticalGrid(
////                                columns = GridCells.Fixed(2),
////                                modifier = modifier
////                                    .fillMaxWidth()
////                                    .fillMaxHeight()
////                            ) {
////                                items(
////                                    count = items.itemCount,
////                                    key = { i -> items[i]?.id ?: i }) { i ->
////                                    items[i]?.let { product ->
////                                        ProductListLayout(data = product)
////                                    }
////                                }
////                                if (vs.showAppendLoading) item {
////                                    Toast.makeText(context, "Loading ", Toast.LENGTH_SHORT).show()
////                                }
////                                vs.error?.let { e ->
////                                    item {
////                                        Column {
////                                            Text("Gagal memuat: ${e.message ?: "Unknown"}")
////                                            Button(onClick = { items.retry() }) { Text("Coba lagi") }
////                                        }
////                                    }
////                                }
////                            }
////                        }
////
////                    }
//
////                    Toast.makeText(context, "Berhasil3 ", Toast.LENGTH_SHORT).show()
//                }
//
//                is UIState.Error -> {
//                    Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
//                    Log.d("manage store", "ManageStoreLayout: ${state.message}")
//                }
//            }
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        end = 16.dp,
                        bottom = 16.dp,
                        start = 16.dp,
                        top = 10.dp
                    )
                    .align(Alignment.BottomEnd),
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
}

@Preview
@Composable
fun ManageStorePreview() {
    val navController = rememberNavController()
    ManageStoreLayout(navController = navController)
}
