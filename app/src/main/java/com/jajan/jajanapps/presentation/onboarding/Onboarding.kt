package com.jajan.jajanapps.presentation.onboarding

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jajan.jajanapps.R
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.paging.OnBoardingPageData

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnBoarding(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    val listOnBoardingPageData = listOf(
        OnBoardingPageData.OnBoardingMap,
        OnBoardingPageData.OnBoardingOrder,
        OnBoardingPageData.OnBoardingFood
    )

    val pagerState = rememberPagerState(pageCount = {
        listOnBoardingPageData.size
    })

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Purple80),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = modifier
                .padding(top = 60.dp)
//                .weight(1f)
        ) {
            Image(painter = painterResource(id = R.drawable.logo_onboarding), contentDescription = "Logo")
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .padding(top = 6.dp)
                .fillMaxWidth()
                .weight(1f)
        ) {
            HorizontalPager(
                state = pagerState,
                pageSize = PageSize.Fill
            ) {index ->
                PagerScreenImage(onBoardingPageData = listOnBoardingPageData[index])
            }
            Image(
                modifier = modifier.fillMaxWidth(),
                painter = painterResource(id = R.drawable.line_circle),
                contentDescription = "Logo")
        }

        PagerScreenText(onBoardingPageData = listOnBoardingPageData[pagerState.currentPage], currentPage = pagerState.currentPage, navController = navController)

    }
}

@Composable
fun PagerScreenImage(
    modifier: Modifier = Modifier,
    onBoardingPageData: OnBoardingPageData
) {
    Image(
        modifier = modifier
            .offset(x = 45.dp, y = (-15).dp)
            .size(330.dp),
        painter = painterResource(id = onBoardingPageData.image),
        contentDescription = "Logo")
}

@Composable
fun PagerScreenText(
    modifier: Modifier = Modifier,
    onBoardingPageData: OnBoardingPageData,
    currentPage: Int,
    navController: NavController
) {
    Column(
        modifier = modifier
            .height(240.dp)
            .fillMaxWidth()
            .background(
                color = Color.White,
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
            ),
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            modifier = modifier
                .padding(
                    start = 16.dp,
                    top = 32.dp,
                    end = 16.dp)
//                .background(Color.White)
                .weight(1f),
            fontSize = 24.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            text = onBoardingPageData.title
        )
        Text(
            modifier = modifier
                .padding(
                    start = 16.dp,
                    top = 8.dp,
                    end = 16.dp)
                .weight(1f),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = onBoardingPageData.description
        )
        Row(
            modifier = modifier
                .height(80.dp)
                .fillMaxWidth()
                .padding(
                    top = 24.dp,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 20.dp
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PageIndicator(
                numberOfPages = 3,
                selectedPage = currentPage
            )
            Button(
//                modifier = modifier.height(48.dp),
                onClick = {
                    navController.navigate(HomeScreenNavigation.Home.route)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Purple80),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Lewati",
                    color = Color.White
                )
            }
        }

    }
}

@Composable
fun PageIndicator(
    numberOfPages: Int,
    modifier: Modifier = Modifier,
    selectedPage: Int = 0,
    selectedColor: Color = Purple80,
    defaultColor: Color = Color.LightGray,
    defaultRadius: Dp = 8.dp,
    selectedLength: Dp = 21.dp,
    space: Dp = 2.dp,
    animationDurationInMillis: Int = 300,
){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(space),
        modifier = modifier,
    ) {
        for (i in 0 until numberOfPages) {
            val isSelected = i == selectedPage
            PageIndicatorView(
                isSelected = isSelected,
                selectedColor = selectedColor,
                defaultColor = defaultColor,
                defaultRadius = defaultRadius,
                selectedLength = selectedLength,
                animationDurationInMillis = animationDurationInMillis
            )
        }
    }
}

@Composable
fun PageIndicatorView(
    isSelected: Boolean,
    selectedColor: Color,
    defaultColor: Color,
    defaultRadius: Dp,
    selectedLength: Dp,
    animationDurationInMillis: Int,
    modifier: Modifier = Modifier
) {
    val color: Color by animateColorAsState(
        targetValue = if (isSelected) {
            selectedColor
        } else {
            defaultColor
        },
        animationSpec = tween(
            durationMillis = animationDurationInMillis
        ), label = ""
    )

    val width: Dp by animateDpAsState(
        targetValue = if (isSelected) {
            selectedLength
        } else {
            defaultRadius
        },
        animationSpec = tween(
            durationMillis = animationDurationInMillis
        ), label = ""
    )

    Canvas(
        modifier = modifier
            .size(
                width = width,
                height = defaultRadius
            )) {
        drawRoundRect(
            color = color,
            topLeft =  Offset.Zero,
            size = Size(
                width = width.toPx(),
                height = defaultRadius.toPx()
            ),
            cornerRadius = CornerRadius(
                x = defaultRadius.toPx(),
                y = defaultRadius.toPx()
            )
        )
    }
}