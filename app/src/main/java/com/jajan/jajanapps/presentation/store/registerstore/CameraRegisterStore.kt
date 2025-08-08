package com.jajan.jajanapps.presentation.store.registerstore

import android.Manifest.permission.CAMERA
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.utils.camera.compressBitmap
import com.jajan.jajanapps.utils.camera.imageProxyToBitmap
import com.jajan.jajanapps.utils.camera.rotateBitmap
import com.jajan.jajanapps.utils.camera.saveBitmapToFile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@Composable
fun CameraRegisterStore(
    modifier: Modifier = Modifier,
    navController: NavController,
    imageBitmap: (Bitmap) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val imageCapture: ImageCapture = remember {
        ImageCapture.Builder()
            .setCaptureMode(ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY)
            .build() }

    val cameraExecutor: ExecutorService = remember { Executors.newSingleThreadExecutor() }

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, CAMERA) == PackageManager.PERMISSION_GRANTED
        )
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
        if (!isGranted) {
            Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    DisposableEffect(lifecycleOwner) {
        if (!hasCameraPermission) {
            cameraPermissionLauncher.launch(CAMERA)
        }

        onDispose {
            cameraExecutor.shutdown()
        }
    }

    if (hasCameraPermission) {
        Column(
            modifier = modifier.fillMaxSize()
        ) {
            CameraScreen(
                modifier = modifier.weight(1f),
                imageCapture = imageCapture,
                lifecycleOwner = lifecycleOwner
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    cameraExecutor.execute{
                        imageCapture.takePicture(
                            cameraExecutor,
                            object : ImageCapture.OnImageCapturedCallback() {
                                @SuppressLint("RestrictedApi")
                                override fun onCaptureSuccess(image: ImageProxy) {
                                    val bitmap = imageProxyToBitmap(image)
                                    val rotateImage = rotateBitmap(bitmap, image.imageInfo.rotationDegrees.toFloat())

                                    image.close()
                                    lifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                                        val compressedBitmap = compressBitmap(rotateImage, 1 * 1024 * 1024)
//                                        val savedUri = saveBitmapToFile(context, compressedBitmap)
                                        withContext(Dispatchers.Main) {
                                            imageBitmap(compressedBitmap)
                                        }
                                    }
                                    super.onCaptureSuccess(image)
                                }

                                override fun onError(exception: ImageCaptureException) {

//                                    Toast.makeText(context, exception.message, Toast.LENGTH_SHORT).show()
                                    println("Gagal mengambil foto: ${exception.message}")
                                }
                            }
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ambil Foto")
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Aplikasi memerlukan izin kamera untuk berfungsi.")
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = { cameraPermissionLauncher.launch(CAMERA) }) {
                Text("Berikan Izin Kamera")
            }
        }
    }
}

@Composable
fun CameraScreen(
    modifier: Modifier = Modifier,
    imageCapture: ImageCapture,
    lifecycleOwner: LifecycleOwner

) {
    AndroidView(
        factory = { context ->
            val previewView = PreviewView(context).apply {
                this.scaleType = PreviewView.ScaleType.FILL_CENTER
            }

            val cameraProviderFuture = ProcessCameraProvider.getInstance(context)
            cameraProviderFuture.addListener({
                val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()
                val preview = Preview.Builder()
                    .build()
                    .also {
                        it.setSurfaceProvider(previewView.surfaceProvider)
                    }

                val cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA

                try {
                    cameraProvider.unbindAll()
                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview,
                        imageCapture
                    )
                } catch (ex: Exception) {
                    ex.printStackTrace()
                }
            }, ContextCompat.getMainExecutor(context))

            previewView
        },
        modifier = modifier
    )
}