package com.jajan.jajanapps.utils.fileuploader

import android.content.Context
import android.net.Uri
import android.util.Log
import android.webkit.MimeTypeMap
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.FileOutputStream

fun prepareImagePart(context: Context, imageUri: Uri, partName: String): MultipartBody.Part {
    val contentResolver = context.contentResolver

    // 1. Dapatkan MIME Type yang sebenarnya dari Uri menggunakan ContentResolver
    val mimeTypeFromUri = contentResolver.getType(imageUri)
    Log.d("FileUploader", "Determined MIME Type from Uri: $mimeTypeFromUri")

    // 2. Tentukan ekstensi file berdasarkan MIME Type.
    //    Prioritaskan ekstensi dari MimeTypeMap, lalu dari MIME type string, default ke "jpeg".
    val fileExtension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeTypeFromUri)
        ?: mimeTypeFromUri?.split("/")?.lastOrNull() // Fallback: ambil dari bagian akhir MIME type (misal: "jpeg" dari "image/jpeg")
        ?: "jpeg" // Default ke "jpeg" jika tidak ada yang ditemukan
    Log.d("FileUploader", "Determined File Extension: .$fileExtension")

    // 3. Tentukan MediaType yang akan digunakan untuk RequestBody secara eksplisit.
    //    Ini adalah bagian krusial untuk memastikan MIME type yang spesifik dan diterima server.
    val mediaType: MediaType? = when (fileExtension.toLowerCase()) {
        "jpeg", "jpg" -> "image/jpeg".toMediaTypeOrNull()
        "png" -> "image/png".toMediaTypeOrNull()
        "gif" -> "image/gif".toMediaTypeOrNull()
        "webp" -> "image/webp".toMediaTypeOrNull()
        // Jika ekstensi tidak cocok dengan yang diizinkan, coba gunakan MIME type dari Uri.
        // Jika masih tidak spesifik, fallback ke application/octet-stream (ini yang ingin kita hindari untuk gambar).
        else -> mimeTypeFromUri?.toMediaTypeOrNull() ?: "application/octet-stream".toMediaTypeOrNull()
    }
    Log.d("FileUploader", "Final MediaType for RequestBody: $mediaType")

    // Buat direktori sementara di cache aplikasi jika belum ada
    val tempDir = File(context.cacheDir, "temp_images")
    tempDir.mkdirs() // Membuat direktori, termasuk direktori induk yang diperlukan

    // Buat file sementara unik di direktori cache dengan ekstensi yang benar
    val tempFile = File(tempDir, "upload_temp_${System.currentTimeMillis()}.$fileExtension")

    try {
        // Salin konten dari Uri ke file sementara
        contentResolver.openInputStream(imageUri)?.use { inputStream ->
            FileOutputStream(tempFile).use { outputStream ->
                inputStream.copyTo(outputStream) // Menyalin byte dari input ke output stream
            }
        }
        Log.d("FileUploader", "File sementara berhasil dibuat: ${tempFile.absolutePath}, ukuran: ${tempFile.length()} bytes")
    } catch (e: Exception) {
        Log.e("FileUploader", "Gagal membuat file sementara dari URI: ${e.message}", e)
//        return null // Kembalikan null jika ada error saat menyalin file
    }

    // Periksa apakah file sementara ada dan tidak kosong setelah penyalinan
    if (!tempFile.exists() || tempFile.length() == 0L) {
        Log.e("FileUploader", "File sementara tidak ada atau kosong setelah penyalinan: ${tempFile.absolutePath}")
//        return null // Kembalikan null jika file tidak valid
    }

    // 4. Buat RequestBody dari file sementara, gunakan MediaType yang sudah ditentukan.
    //    Ini akan memastikan header Content-Type untuk bagian ini adalah yang paling spesifik
    val requestBody = tempFile.asRequestBody(mediaType)
    Log.d("FileUploader", "RequestBody created with Content-Type: ${requestBody.contentType()}")

    // Buat MultipartBody.Part.
    // Parameter pertama adalah 'partName' (misal "imagePerson"), parameter kedua adalah nama file yang akan dikirim,
    // dan parameter ketiga adalah RequestBody yang berisi data file.
    return MultipartBody.Part.createFormData(partName, tempFile.name, requestBody)
//    val contentResolver = context.contentResolver
//
//    val mimeType = contentResolver.getType(imageUri)
//
//    val fileExtension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType) ?: "jpeg"
//
//    val tempDir = File(context.cacheDir, "temp_images")
//    tempDir.mkdirs()
//    Log.d("prepareImagePart", "prepareImagePart: $fileExtension")
//    val inputStream = contentResolver.openInputStream(imageUri)
//    Log.d("prepareImagePart", "prepareImagePart: ${inputStream.toString()}")
//    val file = File(tempDir, "upload_temp_${System.currentTimeMillis()}.$fileExtension")
//
//
//    inputStream?.use { input ->
//        file.outputStream().use { output ->
//            input.copyTo(output)
//        }
//    }
//
//    Log.d("prepareImagePart", "prepareImagePart: 1 $file")
//
//    if(!file.exists() || file.length() == 0L) {
//        Log.d("prepareImagePart", "prepareImagePart: 2 $file")
//        return null
//    }
//
//    val requestBody = file.asRequestBody(mimeType?.toMediaTypeOrNull() ?: "application/octet-stream".toMediaTypeOrNull())
//    Log.d("prepareImagePart", "prepareImagePart: 1 $requestBody")
//    return MultipartBody.Part.createFormData(partName, file.name, requestBody)
}