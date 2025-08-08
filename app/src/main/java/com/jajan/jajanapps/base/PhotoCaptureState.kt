package com.jajan.jajanapps.base

import android.net.Uri

sealed class PhotoCaptureState {
    object Idle: PhotoCaptureState()
    object Capturing: PhotoCaptureState()
    data class Error(val message: String): PhotoCaptureState()
    data class Success(val imageUri: Uri): PhotoCaptureState()
}