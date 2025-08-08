package com.jajan.jajanapps.utils.camera

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import androidx.camera.core.ImageProxy
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.COMPRESSION_QUALITY_DECREMENT
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.MAX_FILE_SIZE_BYTES
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.MIN_COMPRESSION_QUALITY
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.UUID

fun imageProxyToBitmap(imageProxy: ImageProxy): Bitmap {
    val buffer = imageProxy.planes[0].buffer
    val bytes = ByteArray(buffer.remaining())
    buffer.get(bytes)
    return BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
}

fun rotateBitmap(bitmap: Bitmap, angle: Float): Bitmap {
    val matrix = Matrix().apply {
        postRotate(angle)
    }
    return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
}

suspend fun saveBitmapToFile(context: Context, bitmap: Bitmap): Uri? {
    return withContext(Dispatchers.IO) {
        val fileName = "IMG_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(System.currentTimeMillis())}.jpg"
        val directory = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val contentValues = android.content.ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
                put(MediaStore.MediaColumns.RELATIVE_PATH, "DCIM/Camera")
            }
            context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
        } else {
            val imagesDir = File(context.getExternalFilesDir(null), "CameraX")
            if (!imagesDir.exists()) imagesDir.mkdirs()
            Uri.fromFile(File(imagesDir, fileName))
        }

        directory?.let { uri ->
            context.contentResolver.openOutputStream(uri)?.use { outputStream ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
                outputStream.flush()
            }
            uri
        }
    }
}

//fun saveFileUri(context: Context): Uri {
//    val file = File(
//        context.getExternalFilesDir(Environment.DIRECTORY_PICTURES),
//        "CameraX_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())}.jpg"
//    )
//    val uriFile = Uri.fromFile(file)
//}

fun compressBitmap(bitmap: Bitmap, maxSizeInBytes: Int): Bitmap {
    val outputStream = ByteArrayOutputStream()
    var quality = 15
    bitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)

    while (outputStream.toByteArray().size > maxSizeInBytes && quality > 0) {
        outputStream.reset()
        quality -= 2
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
    }
    val compressedBytes = outputStream.toByteArray()
    return BitmapFactory.decodeByteArray(compressedBytes, 0, compressedBytes.size)
}

fun saveBitmapToCache(context: Context, bitmap: Bitmap): Uri? {
    val fileName = "image_${UUID.randomUUID()}.png"
    val cachePath = File(context.cacheDir, "images")
    cachePath.mkdirs() // Buat direktori jika belum ada

    val file = File(cachePath, fileName)
    return try {
        val stream = FileOutputStream(file)
        stream.flush()
        bitmap.compress(Bitmap.CompressFormat.PNG, 15, stream)
        stream.close()
        Uri.fromFile(file)
    } catch (e: IOException) {
        e.printStackTrace()
        null
    }
}

fun compressImage(
    context: Context,
    bitmap: Bitmap?,
    targetFileName: String,
    targetDirectory: File
): Uri? {
    targetDirectory.mkdirs()
    val file = File(targetDirectory, targetFileName)
    var outputStream: FileOutputStream? = null
    var bos: ByteArrayOutputStream? = null

    return try {
        var compressQuality = 90
        var compressedBytes: ByteArray

        do {
            bos = ByteArrayOutputStream()
            bitmap?.compress(Bitmap.CompressFormat.JPEG, compressQuality, bos)
            compressedBytes = bos.toByteArray()
            bos.close()

            if (compressedBytes.size > MAX_FILE_SIZE_BYTES && compressQuality > MIN_COMPRESSION_QUALITY) {
                compressQuality -= COMPRESSION_QUALITY_DECREMENT
                if (compressQuality < MIN_COMPRESSION_QUALITY)  {
                    compressQuality = MIN_COMPRESSION_QUALITY
                }
            } else {
//                break
            }
        } while (compressedBytes.size > MAX_FILE_SIZE_BYTES)

        outputStream = FileOutputStream(file)
        outputStream.write(compressedBytes)
        outputStream.flush()

        Uri.fromFile(file)
    } catch (ex: IOException) {
        Log.e("ImageCompressor", "Error during image compression or saving: ${ex.message}", ex)
        null
    } finally {
        try {
            bos?.close()
            outputStream?.close()
        } catch (ex: IOException) {
            Log.e("ImageCompressor", "Error closing streams: ${ex.message}", ex)
        }
    }
}

fun uriToBitmap(context: Context, uri: Uri?): Bitmap? {
    return try {
        uri?.let { context.contentResolver.openInputStream(it) }?.use {
            BitmapFactory.decodeStream(it)
        }
    } catch (ex: Exception) {
        Log.e("ImageCompressor", "Error converting URI to Bitmap: ${ex.message}", ex)
        null
    }
}