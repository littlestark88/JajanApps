package com.jajan.jajanapps.presentation.camera

import android.content.Context
import android.net.Uri
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModel
import com.jajan.jajanapps.base.PhotoCaptureState
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.FILENAME_FORMAT
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.File
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class CameraViewModel : ViewModel() {
    private val _captureState = MutableStateFlow<PhotoCaptureState>(PhotoCaptureState.Idle)
    val captureState: StateFlow<PhotoCaptureState> = _captureState

    private var cameraExecutor: ExecutorService = Executors.newSingleThreadExecutor()
    private var imageCapture: ImageCapture? = null
    private var cameraProvider: ProcessCameraProvider? = null

    val lensFacing: MutableState<Int> = mutableIntStateOf(CameraSelector.LENS_FACING_FRONT)

    fun startCamera(
        context: Context,
        lifecycleOwner: LifecycleOwner,
        previewView: PreviewView,
    ) {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(context)

        cameraProviderFuture.addListener({
            cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder()
                .build()
                .also {
                    it.setSurfaceProvider(previewView.surfaceProvider)
                }

            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()

            val cameraSelector = CameraSelector.Builder()
                .requireLensFacing(lensFacing.value)
                .build()

            try {
                cameraProvider?.unbindAll()

                cameraProvider?.bindToLifecycle(
                    lifecycleOwner,
                    cameraSelector,
                    preview,
                    imageCapture
                )
            } catch (ex: Exception) {
                _captureState.value = PhotoCaptureState.Error(ex.message ?: "Error")
            }
        }, ContextCompat.getMainExecutor(context))
    }

    fun takePhoto(
        context: Context,
        outputDirectory: File,
    ) {
        val imageCapture = imageCapture ?: return

        _captureState.value = PhotoCaptureState.Capturing

        val photoFile = File(
            outputDirectory,
            SimpleDateFormat(FILENAME_FORMAT, Locale.US).format(System.currentTimeMillis()) + ".jpg"
        )
        val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
                    val savedUri = outputFileResults.savedUri ?: Uri.fromFile(photoFile)
                    _captureState.value = PhotoCaptureState.Success(savedUri)
                }

                override fun onError(ex: ImageCaptureException) {
                    _captureState.value =
                        PhotoCaptureState.Error("Gagal mengambil foto: ${ex.message}")
                }
            }
        )
    }

    fun toggleCamera(
        context: Context,
        lifecycleOwner: LifecycleOwner,
        previewView: PreviewView,
    ) {
        lensFacing.value =
            if (CameraSelector.LENS_FACING_FRONT == lensFacing.value) {
                CameraSelector.LENS_FACING_BACK
            } else {
                CameraSelector.LENS_FACING_FRONT
            }
        startCamera(context, lifecycleOwner, previewView)
    }

    fun resetCaptureState() {
        _captureState.value = PhotoCaptureState.Idle
    }

    override fun onCleared() {
        super.onCleared()
        cameraExecutor.shutdown()
        cameraProvider?.unbindAll()
    }

}