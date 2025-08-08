package com.jajan.jajanapps.presentation.account

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.store.viewmodel.StoreViewModel
import com.jajan.jajanapps.ui.theme.BlackGray
import com.jajan.jajanapps.ui.theme.Blue
import com.jajan.jajanapps.ui.theme.BlueSky
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.ui.theme.Red
import com.jajan.jajanapps.ui.theme.Yellow
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import org.koin.androidx.compose.koinViewModel

@Composable
fun AccountLayout(
    modifier: Modifier = Modifier,
    navController: NavController,
    storeViewModel: StoreViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val storeStateViewModel by storeViewModel.getStoreById.collectAsState()
    val responsePreferences = ResponsePreferences(context)
    var isCreatedStore by remember { mutableStateOf(false) }
    var nameStore by remember { mutableStateOf("") }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LaunchedEffect(Unit) {
            storeViewModel.getStoreById(responsePreferences.getUserId() ?: "")
        }
        Box(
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
                    .padding(top = 16.dp, bottom = 16.dp)
                    .align(Alignment.Center),
                painter = painterResource(id = R.drawable.logo_login),
                contentDescription = "Logo"
            )

        }

        Card(
            modifier = modifier
                .padding(16.dp)
                .fillMaxWidth(),
            border = BorderStroke(1.dp, BlackGray),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = modifier
                    .padding(
                        top = 16.dp,
                        start = 16.dp,
                        bottom = 16.dp
                    )
            ) {
                Image(
                    modifier = modifier
                        .height(46.dp)
                        .width(46.dp)
                        .clip(CircleShape),
                    painter = painterResource(id = R.drawable.home_bottom),
                    contentDescription = "Logo"
                )
                Column(
                    modifier = modifier
                        .padding(start = 12.dp)
                ) {
                    Text(
                        fontSize = 14.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        text = "User1234"
                    )
                    Text(
                        fontSize = 12.sp,
                        color = Color.Gray,
                        fontFamily = FontFamily.SansSerif,
                        text = "Belum punya Akun? "
                    )
                    Text(
                        fontSize = 12.sp,
                        color = Color.Gray,
                        fontFamily = FontFamily.SansSerif,
                        text = "Belum punya Akun? "
                    )
                }
            }
        }
        if (responsePreferences.getIsVerificationUser()) {
            if (isCreatedStore) {
                Card(
                    modifier = modifier
                        .padding(16.dp),
                    border = BorderStroke(1.dp, BlackGray),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = modifier
                            .padding(
                                top = 16.dp,
                                start = 16.dp,
                                bottom = 16.dp
                            )
                    ) {
                        Image(
                            modifier = modifier
                                .height(46.dp)
                                .width(46.dp)
                                .clip(CircleShape),
                            painter = painterResource(id = R.drawable.home_bottom),
                            contentDescription = "Logo"
                        )
                        Column(
                            modifier = modifier
                                .padding(start = 12.dp)
                        ) {
                            Text(
                                fontSize = 14.sp,
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.SansSerif,
                                text = "User1234"
                            )
                            Text(
                                fontSize = 12.sp,
                                color = Color.Gray,
                                fontFamily = FontFamily.SansSerif,
                                text = "Belum punya Akun? "
                            )
                            Text(
                                fontSize = 12.sp,
                                color = Color.Gray,
                                fontFamily = FontFamily.SansSerif,
                                text = "Belum punya Akun? "
                            )
                        }
                    }
                    Button(
                        modifier = modifier
                            .padding(
                                top = 8.dp,
                                start = 12.dp,
                                end = 12.dp,
                                bottom = 16.dp
                            )
                            .fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple80),
                        shape = RoundedCornerShape(8.dp),
                        onClick = {
                            if (nameStore != "") {
                                navController.navigate(HomeScreenNavigation.ManageStore.route)
                            } else {
                                navController.navigate(HomeScreenNavigation.CreateStore.route)
                            }
                        }) {
                        Text(text = "Kelola Toko")
                    }
                }
            } else {
                Card(
                    modifier = modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = BlueSky),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = modifier
                            .padding(
                                top = 12.dp,
                                start = 16.dp,
                                bottom = 12.dp,
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.information),
                            contentDescription = "Logo",
                            tint = Blue
                        )
                        Text(
                            modifier = modifier
                                .padding(
                                    start = 8.dp
                                )
                                .fillMaxWidth()
                                .weight(1f),
                            fontSize = 12.sp,
                            color = Color.Black,
                            fontFamily = FontFamily.SansSerif,
                            text = "Kamu punya usaha restoran atau cafe Yuk gabung bersama Jajan"
                        )
                        Button(
                            modifier = modifier
                                .padding(
                                    start = 8.dp,
                                    end = 16.dp
                                ),
                            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
                            shape = RoundedCornerShape(8.dp),
                            onClick = {
                                navController.navigate(HomeScreenNavigation.CameraRegisterStore.route)
                            }) {
                            Text(text = "Gabung")
                        }
                    }
                }
            }
        } else {
            Card(
                modifier = modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Yellow),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = modifier
                        .padding(
                            top = 12.dp,
                            start = 16.dp,
                            bottom = 12.dp,
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        modifier = modifier
                            .padding(
                                start = 16.dp
                            )
                            .fillMaxWidth()
                            .weight(1f),
                        fontSize = 12.sp,
                        color = Color.Black,
                        fontFamily = FontFamily.SansSerif,
                        text = "Akun anda belum diverifikasi, silahkan diverifikasi terlebih dahulu"
                    )
                    Text(
                        modifier = Modifier
                            .clickable {

                            }
                            .padding(end = 16.dp),
                        fontSize = 14.sp,
                        color = Purple80,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        text = "Verifikasi"
                    )
                }
            }
        }


        Row(
            modifier = modifier
                .clickable {
                    responsePreferences.clearPreferences()
                    navController.navigate(HomeScreenNavigation.Login.route)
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
                        top = 15.5.dp,
                        bottom = 15.5.dp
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
            Icon(
                modifier = modifier
                    .padding(
                        end = 16.dp,
                        top = 15.5.dp,
                        bottom = 15.5.dp
                    )
                    .clip(CircleShape),
                painter = painterResource(id = R.drawable.arrow_right),
                contentDescription = "Logo"
            )
        }
        Divider(
            modifier = modifier.padding(
                start = 16.dp,
                end = 16.dp
            ),
            color = Color.Black,
            thickness = 1.dp
        )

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
                        top = 15.5.dp,
                        bottom = 15.5.dp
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
                    text = "Ubah No HP",
                )
                Text(
                    fontSize = 12.sp,
                    color = Color.Gray,
                    fontFamily = FontFamily.SansSerif,
                    text = "Atur ulang No HP kamu Disini "
                )
            }
            Spacer(modifier = modifier.weight(1f))
            Icon(
                modifier = modifier
                    .padding(
                        end = 16.dp,
                        top = 15.5.dp,
                        bottom = 15.5.dp
                    )
                    .clip(CircleShape),
                painter = painterResource(id = R.drawable.arrow_right),
                contentDescription = "Logo"
            )
        }
        Divider(
            modifier = modifier.padding(
                start = 16.dp,
                end = 16.dp
            ),
            color = Color.Black,
            thickness = 1.dp
        )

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
                        top = 15.5.dp,
                        bottom = 15.5.dp
                    )
                    .clip(CircleShape),
                painter = painterResource(id = R.drawable.key),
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
                    text = "Ubah Password",
                )
                Text(
                    fontSize = 12.sp,
                    color = Color.Gray,
                    fontFamily = FontFamily.SansSerif,
                    text = "Atur ulang password kamu Disini "
                )
            }
            Spacer(modifier = modifier.weight(1f))
            Icon(
                modifier = modifier
                    .padding(
                        end = 16.dp,
                        top = 15.5.dp,
                        bottom = 15.5.dp
                    )
                    .clip(CircleShape),
                painter = painterResource(id = R.drawable.arrow_right),
                contentDescription = "Logo"
            )
        }
        Divider(
            modifier = modifier.padding(
                start = 16.dp,
                end = 16.dp
            ),
            color = Color.Black,
            thickness = 1.dp
        )
        Row(
            modifier = modifier
                .padding(
                    top = 162.dp
                )
        ) {
            Icon(
                modifier = modifier
                    .padding(
                        start = 16.dp,
                        top = 8.dp,
                        bottom = 8.dp
                    )
                    .clip(CircleShape),
                painter = painterResource(id = R.drawable.logout),
                contentDescription = "Logo",
                tint = Red
            )
            Text(
                modifier = modifier.padding(
                    top = 8.dp,
                    bottom = 8.dp,
                    start = 8.dp,
                    end = 16.dp
                ),
                fontSize = 14.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                text = "Keluar",
            )
        }
        LaunchedEffect(key1 = storeStateViewModel) {
            when (val state = storeStateViewModel) {
                is UIState.Loading -> {
                    Toast.makeText(context, "Berhasil1 ", Toast.LENGTH_SHORT).show()
                }

                is UIState.Empty -> {
                    Toast.makeText(context, "Berhasil2}", Toast.LENGTH_SHORT).show()
                }

                is UIState.Success -> {
                    val data = state.data.data
                    isCreatedStore = data.isCreatedStore
                    nameStore = data.nameStore
                    Toast.makeText(context, "Berhasil3}", Toast.LENGTH_SHORT).show()

                }

                is UIState.Error -> {
                    Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AccountPreview() {
    AccountLayout(
        navController = NavController(LocalContext.current)
    )
}