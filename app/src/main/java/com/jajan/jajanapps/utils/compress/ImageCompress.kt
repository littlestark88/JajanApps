package com.jajan.jajanapps.utils.compress

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

fun compressImage(context: Context, imageUri: Uri, maxFileSize: Long = 1_000_000): Uri {
    val file = File(imageUri.path ?: "")
    var bitmap = BitmapFactory.decodeFile(file.path)

    var quality = 100
    var outputStream = ByteArrayOutputStream()

    // Mengurangi kualitas hingga ukuran file di bawah 1MB
    bitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
    while (outputStream.size() > maxFileSize && quality > 10) {
        quality -= 10
        outputStream.reset()
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
    }

    // Jika ukuran masih besar, kurangi resolusi gambar
    while (outputStream.size() > maxFileSize) {
        val width = (bitmap.width * 0.8).toInt()
        val height = (bitmap.height * 0.8).toInt()
        bitmap = Bitmap.createScaledBitmap(bitmap, width, height, true)
        outputStream.reset()
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, outputStream)
    }

    // Simpan hasil kompresi ke file baru
    val compressedFile = File(context.cacheDir, "compressed_image.jpg")
    FileOutputStream(compressedFile).use { fos ->
        fos.write(outputStream.toByteArray())
    }

    return Uri.fromFile(compressedFile)
}