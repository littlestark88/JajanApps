package com.jajan.jajanapps.presentation.store.createstore

import android.Manifest
import android.content.Context
import android.net.Uri
import android.util.Log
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import coil.size.Size
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.store.viewmodel.StoreViewModel
import com.jajan.jajanapps.ui.theme.BlackGray
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.emptyhandler.rememberTextFieldState
import com.jajan.jajanapps.utils.emptyhandler.validateField
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.KEY_IMAGE_URI
import org.koin.androidx.compose.koinViewModel
import java.io.File
import androidx.core.net.toUri
import com.jajan.jajanapps.utils.camera.compressImage
import com.jajan.jajanapps.utils.camera.uriToBitmap
import com.jajan.jajanapps.utils.fileuploader.prepareImagePart
import java.util.UUID

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CreateStoreLayout(
    modifier: Modifier = Modifier,
    imageUri: Uri,
    navController: NavController,
    storeViewModel: StoreViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val responsePreferences = ResponsePreferences(LocalContext.current)
    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)
    val nameStore = rememberTextFieldState()
    val province = "Jambi"
    val regency = "Tebo"
    val district = rememberTextFieldState()
    val village = rememberTextFieldState()
    val address = rememberTextFieldState()
    val storeStateViewModel by storeViewModel.postCreateStore.collectAsState()
    var capturedImageUri by remember { mutableStateOf<Uri?>(null) }


    val cameraResult = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getLiveData<String>(KEY_IMAGE_URI)
        ?.observeAsState()

    LaunchedEffect(cameraResult?.value) {
        cameraResult?.value?.let {
            val uriImage = it.toUri()
            capturedImageUri = uriImage
            navController.currentBackStackEntry?.savedStateHandle?.remove<String>(KEY_IMAGE_URI)
        }
    }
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
                .height(150.dp)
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
                if(capturedImageUri != null) {
                    capturedImageUri?.let { uri ->
                        Image(
                            painter = rememberAsyncImagePainter(
                                ImageRequest.Builder(context)
                                    .data(uri)
                                    .size(Size.ORIGINAL)
                                    .build()
                            ),
                            contentDescription = "Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                } else {
                    Image(
                        modifier = modifier
                            .height(46.dp)
                            .width(46.dp)
                            .clip(CircleShape)
                            .clickable {
                                if (cameraPermissionState.status.isGranted) {
                                    navController.navigate(HomeScreenNavigation.CameraScreen.route)
                                } else {
                                    cameraPermissionState.launchPermissionRequest()
                                }
                            },
                        painter = painterResource(id = R.drawable.ic_camera),
                        contentDescription = "Logo"
                    )
                }


//                } else {
//                    val file = imageUri?.path?.let { File(it) }
//                    if (file != null && file.exists() && file.length() > 0) {
//                        Log.d("ImageViewerScreen", "File exists and size: ${file.length()} bytes")
//                    } else {
//                        Log.e("ImageViewerScreen", "File does NOT exist or is empty/invalid: $imageUri")
//                    }
//                    val painter = rememberAsyncImagePainter(
//                        ImageRequest.Builder(context)
//                            .data(imageUri)
//                            .size(Size.ORIGINAL)
//                            .crossfade(true)
//                            .listener(
//                                onSuccess = { request, result -> {
//
//                                    Log.d("camera register berhasi", "ImageViewerScreen: ${result.dataSource}")
//                                }},
//                                onError = { request, result -> {
//                                    Log.d("camera register error", "ImageViewerScreen: ${result.throwable.toString()}")
//                                }}
//                            )
//                            .build())
//                    Image(
//                        painter = painter,
//                        contentDescription = "Compressed Image Preview",
//                        modifier = Modifier
//                            .height(46.dp)
//                            .width(46.dp)
//                            .padding(horizontal = 16.dp),
//                        contentScale = ContentScale.Fit
//                    )
//                }

//                Log.d("size gambar", "CreateStoreLayout: ${imageUri?.let {
//                    getImageSizeFromUri(context,
//                        it
//                    )
//                }}")
//                imageUri?.let {
//                    imageStore = it.toString()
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
                capturedImageUri?.let { uri ->
//                    coroutineScope.launch(Dispatchers.IO) {
                        var originalFile: File? = null
                        var compressedFile: File? = null
                        try {
                            originalFile = uri.path?.let { File(it) }

                            val originalBitmap = uriToBitmap(context, uri)
                            if (originalBitmap == null) {
//                                withContext(Dispatchers.Main) {
                                    Toast.makeText(context, "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
//                                }
//                                return@launch
                            }

                            val compressedImageDir = File(context.cacheDir, "compressed_images")
                            val compressedFileName = "compressed_${UUID.randomUUID()}.jpg"
                            val compressedUri = compressImage(
                                context,
                                originalBitmap,
                                compressedFileName,
                                compressedImageDir
                            )

                            originalBitmap?.recycle()

                            if (compressedUri == null) {
//                                withContext(Dispatchers.Main) {
                                    Toast.makeText(context, "Gagal mengompres gambar.", Toast.LENGTH_SHORT).show()
//                                }
//                                return@launch
                            }

                            compressedFile = compressedUri?.path?.let { File(it) }
                            val imagePart = compressedUri?.let { prepareImagePart(context, it, "imageStore") }

                            validateField(nameStore)
                            validateField(district)
                            validateField(village)
                            validateField(address)
                            if (!nameStore.value.isError && !district.value.isError && !village.value.isError && !address.value.isError) {
                                val fullAddress =
                                    "${address.value.text}, ${village.value.text}, ${district.value.text}"
                                imagePart?.let {
                                    storeViewModel.postCreateStore(
                                        responsePreferences.getUserId() ?: "",

                                        nameStore = nameStore.value.text,
                                        address = fullAddress,
                                        imageStore = it

                                    )
                                }

                            }
                        } catch (e: Exception) {
//                            withContext(Dispatchers.Main) {
                                Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
//                            }
                        } finally {
                            originalFile?.delete()
                            compressedFile?.delete()
//                        }
                    }
                }
//                val originalBitc   lkvv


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
                capturedImageUri?.path?.let { File(it).delete() }
                Toast.makeText(context, "Berhasil3}", Toast.LENGTH_SHORT).show()
                navController.navigate(HomeScreenNavigation.SuccessCreateStore.route)
            }

            is UIState.Error -> {
                Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
                Log.e("create store", "CreateStoreLayout: ${state.message}", )
            }

        }
    }
}
