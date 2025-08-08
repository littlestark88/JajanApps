package com.jajan.jajanapps.utils.preferences

object ResponsePreferencesKeys {
    const val USER = "user"
    const val TOKEN = "token"
    const val USER_ID = "user_id"
    const val STORE_ID = "store_id"
    const val IS_VERIFICATION_USER = "is_verification_user"
    const val IS_CREATED_STORE = "is_verification_user"

    const val CLIENT_ERROR = "Terjadi kesalahan, mohon periksa masukan anda"
    const val SERVER_ERROR = "Terjadi kesalahan pada Server, coba lagi nanti"
    const val NETWORK_ERROR = "Koneksi internet bermasalah, coba lagi nanti"
    const val HTTP_UNKNOWN_ERROR = "HTTP Error tidak diketahui (exc: 4xx/5xx)"
    const val UNKNOWN_ERROR = "Error tidak diketahui"
    const val FILENAME_FORMAT = "yyyy-MM-dd-HH-mm-ss-SSS"
    const val KEY_IMAGE_URI = "imageUri"
    const val MAX_FILE_SIZE_BYTES = 1 * 1024 * 1024
    const val COMPRESSION_QUALITY_DECREMENT = 5
    const val MIN_COMPRESSION_QUALITY = 60

}