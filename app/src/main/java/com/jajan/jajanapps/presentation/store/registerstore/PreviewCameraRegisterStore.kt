package com.jajan.jajanapps.presentation.store.registerstore

import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import coil.size.Size
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.store.viewmodel.StoreViewModel
import com.jajan.jajanapps.utils.fileuploader.prepareImagePart
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import org.koin.androidx.compose.koinViewModel
import java.io.File

@Composable
fun ImageViewerScreen(
    imageUri: Uri?,
    onBackClick: () -> Unit,
    navController: NavController,
    storeViewModel: StoreViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val storeStateViewModel by storeViewModel.postRegisterStore.collectAsState()
    val responsePreferences = ResponsePreferences(context)
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (imageUri!= null) {
            val file = imageUri.path?.let { File(it) }
            if (file != null && file.exists() && file.length() > 0) {
                Log.d("ImageViewerScreen", "File exists and size: ${file.length()} bytes")
            } else {
                Log.e("ImageViewerScreen", "File does NOT exist or is empty/invalid: $imageUri")
            }
//            Toast.makeText(context, imageUri.toString(), Toast.LENGTH_SHORT).show()
            val painter = rememberAsyncImagePainter(
                ImageRequest.Builder(context)
                    .data(imageUri)
                    .size(Size.ORIGINAL)
                    .crossfade(true)
                    .listener(
                        onSuccess = { request, result -> {

                            Log.d("camera register berhasi", "ImageViewerScreen: ${result.dataSource}")
                        }},
                        onError = { request, result -> {
                            Log.d("camera register error", "ImageViewerScreen: ${result.throwable.toString()}")
                        }}
                    )
                    .build())
            Text(text = "Pratinjau Gambar: ", modifier = Modifier.padding(bottom = 16.dp))
            Image(
                painter = painter,
                contentDescription = "Compressed Image Preview",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(horizontal = 16.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onBackClick) {
                Text("Kembali ke kamera")
            }
            Button(onClick = {
                val imageUpload = prepareImagePart(context, imageUri, "imagePerson")
                storeViewModel.postRegisterStore(
                    userId = responsePreferences.getUserId() ?: "",
                    imagePerson = imageUpload
                )
            }) {
                Text("Register Store")
            }
        } else {
            Text("Tidak ada gambar untuk di tampilkan.")
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = onBackClick) {
                Text("Kembali")
            }
        }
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
                Toast.makeText(context, "Berhasil3}", Toast.LENGTH_SHORT).show()
            }
            is UIState.Error -> {
                Toast.makeText(context, "Berhasil4 preview ${state.message}", Toast.LENGTH_SHORT).show()
            }

        }
    }
}