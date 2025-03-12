package com.jajan.jajanapps.utils.paging

import androidx.annotation.DrawableRes
import com.jajan.jajanapps.R

sealed class OnBoardingPageData(
    @DrawableRes
    val image: Int,
    val title: String,
    val description: String
) {
    data object OnBoardingMap: OnBoardingPageData(
        image = R.drawable.map,
        title = "Temukan Tempat Makan favorite Kamu",
        description = "Cari tempat makan favorite disekitar kamu"
    )

    data object OnBoardingOrder: OnBoardingPageData(
        image = R.drawable.order,
        title = "Order Lansung Lewat Aplikasi",
        description = "Kamu akan lansung dihubungkan ke pihak restoran untuk bertransaksi"
    )

    data object OnBoardingFood: OnBoardingPageData(
        image = R.drawable.food,
        title = "Punya Bisnis Makanan & Minuman?",
        description = "Kamu bisa gabung sebagai penjual maupun daftarkan makanan & minuman"
    )
}