package com.jajan.jajanapps.presentation.store

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.data.store.model.request.CreateStoreRequest
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.store.viewmodel.StoreViewModel
import com.jajan.jajanapps.ui.theme.BlackGray
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.emptyhandler.rememberTextFieldState
import com.jajan.jajanapps.utils.emptyhandler.validateField
import com.jajan.jajanapps.utils.preferences.UserPreferences
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CreateStoreLayout(
    modifier: Modifier = Modifier,
    imageUri: Uri?,
    navController: NavController,
    storeViewModel: StoreViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val userPreferences = UserPreferences(LocalContext.current)
    val cameraPermissionState = rememberPermissionState(android.Manifest.permission.CAMERA)
    val nameStore = rememberTextFieldState()
    val province = "Jambi"
    val regency = "Tebo"
    val district = rememberTextFieldState()
    val village = rememberTextFieldState()
    val address = rememberTextFieldState()
    val storeStateViewModel by storeViewModel.postCreateStore.collectAsState()
    val imageStore = ""
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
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
                text = "Buat toko",
                fontSize = 16.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif
            )

        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 12.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Upload foto toko anda"
        )
        Card(
            modifier = modifier
                .padding(start = 16.dp, top = 8.dp, end = 16.dp)
                .fillMaxWidth()
                .height(88.dp)
                .align(alignment = Alignment.CenterHorizontally),
            border = BorderStroke(1.dp, BlackGray),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp)
        ) {
            Box(
                modifier = modifier
                    .padding(
                        top = 16.dp,
                        bottom = 16.dp
                    )
                    .align(Alignment.CenterHorizontally)
            ) {
                Image(
                    modifier = modifier
                        .height(46.dp)
                        .width(46.dp)
                        .clip(CircleShape)
                        .clickable {
                            if (cameraPermissionState.status.isGranted) {
                                navController.navigate(HomeScreenNavigation.Camera.route)
                            } else {
                                cameraPermissionState.launchPermissionRequest()
                            }
                        },
                    painter = painterResource(id = R.drawable.ic_camera),
                    contentDescription = "Logo"
                )
//                imageUri?.let {
//                    Log.d("TAG", "CreateStoreLayout: $it")
//                    Image(
//                        bitmap = loadBitmapFromUri(
//                            context = context,
//                            uri = it
//                        ).asImageBitmap(),
//                        contentDescription = "Foto"
//                    )
//                } ?: Toast.makeText(context, "Kosong", Toast.LENGTH_SHORT).show()


            }
        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 16.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Nama Toko"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = nameStore.value.text,
            onValueChange = { newText ->
                nameStore.value =
                    nameStore.value.copy(text = newText, isError = false)
            },
            isError = nameStore.value.isError,
            singleLine = true
        )
        if (nameStore.value.isError) {
            Text(
                text = nameStore.value.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 16.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Provinsi"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = province,
            onValueChange = {},
            enabled = false,
            singleLine = true
        )
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 16.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Kabupaten"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = regency,
            onValueChange = {},
            enabled = false,
            singleLine = true
        )
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 16.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Kecamatan"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = district.value.text,
            onValueChange = { newText ->
                district.value =
                    district.value.copy(text = newText, isError = false)
            },
            isError = nameStore.value.isError,
            singleLine = true
        )
        if (district.value.isError) {
            Text(
                text = district.value.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 16.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Kelurahan"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = village.value.text,
            onValueChange = { newText ->
                village.value =
                    village.value.copy(text = newText, isError = false)
            },
            isError = nameStore.value.isError,
            singleLine = true
        )
        if (village.value.isError) {
            Text(
                text = village.value.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 16.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Alamat Toko"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = address.value.text,
            onValueChange = { newText ->
                address.value =
                    address.value.copy(text = newText, isError = false)
            },
            isError = nameStore.value.isError,
        )
        if (address.value.isError) {
            Text(
                text = address.value.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }

        Button(
            modifier = modifier
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp
                )
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
            shape = RoundedCornerShape(8.dp),

            onClick = {
                validateField(nameStore)
                validateField(district)
                validateField(village)
                validateField(address)
                if (!nameStore.value.isError && !district.value.isError && !village.value.isError && !address.value.isError) {
                    val fullAddress =
                        "${address.value.text}, ${village.value.text}, ${district.value.text}"
                    storeViewModel.postCreateStore(
                        userPreferences.getUserId() ?: "",
                        CreateStoreRequest(
                            nameStore = nameStore.value.text,
                            address = fullAddress,
                            imageStore = imageStore
                        )
                    )

                }
            }) {
            Text(text = "Buat toko")
        }
        when (val state = storeStateViewModel) {
            is UIState.Loading -> {
                Toast.makeText(context, "Berhasil1 ", Toast.LENGTH_SHORT).show()
            }

            is UIState.Empty -> {
                Toast.makeText(context, "Berhasil2}", Toast.LENGTH_SHORT).show()
            }

            is UIState.Success -> {
                Toast.makeText(context, "Berhasil3}", Toast.LENGTH_SHORT).show()
                navController.navigate(HomeScreenNavigation.SuccessCreateStore.route)
            }

            is UIState.Error -> {
                Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
            }

            is UIState.Idle -> {

            }
        }
    }
}

fun loadBitmapFromUri(context: Context, uri: Uri): Bitmap {
    val inputStream = context.contentResolver.openInputStream(uri)
    val bitmap = BitmapFactory.decodeStream(inputStream)
    inputStream?.close()

    val rotatedBitmap = rotateBitmap(bitmap, 90f)

    return rotatedBitmap
}

fun rotateBitmap(bitmap: Bitmap, angle: Float): Bitmap {
    val matrix = Matrix().apply {
        postRotate(angle)
    }
    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
}