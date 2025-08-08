package com.jajan.jajanapps.presentation.camera

import android.Manifest
import android.R
import android.content.pm.PackageManager
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.jajan.jajanapps.base.PhotoCaptureState
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.KEY_IMAGE_URI
import java.io.File

@Composable
fun CameraScreen(
    navController: NavController,
    viewModel: CameraViewModel = viewModel()
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val captureState by viewModel.captureState.collectAsState()

    val outputDirectory = remember {
        val mediaDir = context.externalMediaDirs.firstOrNull()?.let {
            File(it, "imageApps").apply { mkdirs() }
        }
        if (mediaDir != null && mediaDir.exists()) mediaDir else context.filesDir
    }

    if(!outputDirectory.exists()) {
        outputDirectory.mkdirs()
    }

    val previewVIew = remember { PreviewView(context) }

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            hasCameraPermission = isGranted
            if (isGranted) {
                viewModel.startCamera(context, lifecycleOwner, previewVIew)
            } else {
                Toast.makeText(context, "Izin kamera ditolak. Tidak dapat menggunakan kamera.", Toast.LENGTH_SHORT).show()
                navController.popBackStack()
            }
        }
    )

    LaunchedEffect(hasCameraPermission, lifecycleOwner, previewVIew) {
        if (hasCameraPermission) {
            viewModel.startCamera(context, lifecycleOwner, previewVIew)
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    LaunchedEffect(captureState) {
        when (val state = captureState) {
            is PhotoCaptureState.Success -> {
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.set(KEY_IMAGE_URI, state.imageUri.toString())
                navController.popBackStack()
            }
            is PhotoCaptureState.Error -> {
                Toast.makeText(context, "Error Kamera: ${state.message}", Toast.LENGTH_SHORT).show()
                viewModel.resetCaptureState()
            }
            else -> {}
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (hasCameraPermission) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        viewModel.takePhoto(context, outputDirectory)

                    },
                    enabled = captureState !is PhotoCaptureState.Capturing
                ) {
                    if (captureState is PhotoCaptureState.Capturing) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    } else {
                        Text(text = "Take Photo")
                    }
                }

                Button(
                    onClick = { viewModel.toggleCamera(context, lifecycleOwner, previewVIew) },
                    enabled = captureState !is PhotoCaptureState.Capturing
                ) {
                    Text(text = "Toggle Camera")
                }
            }
            AndroidView(
                factory = { ctx ->
                    previewVIew.apply {
                        layoutParams = LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT,
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
            Spacer(modifier = Modifier.height(16.dp))

        } else {
            Text("Aplikasi membutuhkan izin kamera untuk berfungsi.", modifier = Modifier.padding(16.dp))
            Button(onClick = { cameraPermissionLauncher.launch(Manifest.permission.CAMERA) }) {
                Text("Berikan Izin Kamera")
            }
        }
    }
}