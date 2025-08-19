package com.jajan.jajanapps.presentation.product.createproduct

import android.Manifest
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.core.text.isDigitsOnly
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
import com.jajan.jajanapps.presentation.product.viewmodel.ProductViewModel
import com.jajan.jajanapps.ui.theme.BlackGray
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.camera.compressImage
import com.jajan.jajanapps.utils.camera.uriToBitmap
import com.jajan.jajanapps.utils.emptyhandler.rememberTextFieldState
import com.jajan.jajanapps.utils.fileuploader.prepareImagePart
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.KEY_IMAGE_URI
import org.koin.androidx.compose.koinViewModel
import java.io.File
import java.lang.Exception
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun CreateProductLayout(
    modifier: Modifier = Modifier,
    navController: NavController,
    productViewModel: ProductViewModel = koinViewModel()
) {
    val nameProduct = rememberTextFieldState()
    val price = rememberTextFieldState()
    val listCategory = listOf("Makanan", "Minuman", "Snack", "Lainnya")
    var isExpanded by remember { mutableStateOf(false) }
    var selectedText by remember { mutableStateOf(listCategory[0]) }
    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)
    var capturedImageUri by remember { mutableStateOf<Uri?>(null) }
    val context = LocalContext.current
    val productStateViewModel by productViewModel.postCreateProduct.collectAsState()
    val cameraResult = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getLiveData<String>(KEY_IMAGE_URI)
        ?.observeAsState()
    val responsePreferences = ResponsePreferences(LocalContext.current)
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
                text = "Tambah Produk",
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
            text = "Upload foto produk"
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
                if (capturedImageUri != null) {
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
            text = "Nama Produk"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = nameProduct.value.text,
            onValueChange = { newText ->
                nameProduct.value =
                    nameProduct.value.copy(text = newText, isError = false)
            },
            isError = nameProduct.value.isError,
            singleLine = true
        )
        if (nameProduct.value.isError) {
            Text(
                text = nameProduct.value.errorMessage,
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
            text = "Harga"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp
                ),
            value = price.value.text,
            onValueChange = { newText ->
                if (newText.isDigitsOnly()) {
                    price.value =
                        price.value.copy(text = newText, isError = false)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = price.value.isError,
            singleLine = true
        )
        if (price.value.isError) {
            Text(
                text = price.value.errorMessage,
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
            text = "Kategori"
        )
        ExposedDropdownMenuBox(
            expanded = false,
            onExpandedChange = { isExpanded = !isExpanded },
        ) {
            OutlinedTextField(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(
                        start = 16.dp,
                        top = 8.dp,
                        end = 16.dp
                    )
                    .menuAnchor(),
                readOnly = true,
                value = selectedText,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isExpanded) },
                onValueChange = { newText ->
//                    price.value =
//                        price.value.copy(text = newText, isError = false)
                },
//                isError = price.value.isError,
                singleLine = true
            )
            ExposedDropdownMenu(
                expanded = isExpanded,
                onDismissRequest = { isExpanded = false }
            ) {
                listCategory.forEach { selectedOption ->
                    DropdownMenuItem(
                        text = { Text(text = selectedOption) },
                        onClick = {
                            selectedText = selectedOption
                            isExpanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }

//        if (price.value.isError) {
//            Text(
//                text = price.value.errorMessage,
//                color = MaterialTheme.colorScheme.error,
//                style = MaterialTheme.typography.bodySmall,
//                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
//            )
//        }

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
                    var originalFile: File? = null
                    var compressedFile: File? = null

                    try {
                        originalFile = uri.path?.let { File(it) }

                        val originalBitmap = uriToBitmap(context, uri)
                        if(originalBitmap == null) {
                            Toast.makeText(context, "Gagal memuat gambar", Toast.LENGTH_SHORT).show()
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
                            Toast.makeText(context, "Gagal mengompres gambar.", Toast.LENGTH_SHORT).show()
                        }

                        compressedFile = compressedUri?.path?.let { File(it) }
                        val imagePart = compressedUri?.let { prepareImagePart(context, it, "imageProduct") }

                        imagePart?.let {
                            productViewModel.postCreateProduct(
                                userId = responsePreferences.getUserId() ?: "",
                                nameProduct = nameProduct.value.text,
                                priceProduct = price.value.text.toLong(),
                                categoryProduct = selectedText,
                                imageProduct = it
                            )
                        }
                    } catch (e: Exception) {
                        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    } finally {
                        originalFile?.delete()
                        compressedFile?.delete()
                    }
                }
            }
        )

        {
            Text("Tambah Produk")
        }
    }

    when (val state = productStateViewModel) {
        is UIState.Loading -> {
            Toast.makeText(context, "Berhasil1 ", Toast.LENGTH_SHORT).show()
        }

        is UIState.Empty -> {
            Toast.makeText(context, "Berhasil2}", Toast.LENGTH_SHORT).show()
        }

        is UIState.Success -> {
//                compressedFile?.delete()
            capturedImageUri?.path?.let { File(it).delete() }
            Toast.makeText(context, "Berhasil3}", Toast.LENGTH_SHORT).show()
//            navController.navigate(HomeScreenNavigation.SuccessCreateStore.route)
        }

        is UIState.Error -> {
            Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
            Log.e("create store", "CreateStoreLayout: ${state.message}", )
        }

    }
}
