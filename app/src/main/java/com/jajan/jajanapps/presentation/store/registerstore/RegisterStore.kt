package com.jajan.jajanapps.presentation.store.registerstore


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jajan.jajanapps.R

@Composable
fun RegisterStoreLayout(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    Column {
        Image(
            modifier = modifier
                .padding(start = 12.dp, top = 12.dp)
                .clickable {
                    navController.popBackStack()
                },
            painter = painterResource(id = R.drawable.arrow_back),
            contentDescription = "Logo Back"
        )
        Image(
            modifier = modifier
                .padding(start = 16.dp, top = 16.dp),
            painter = painterResource(id = R.drawable.logo_login),
            contentDescription = "Logo"
        )
        Button(
            modifier = modifier
                .padding(start = 16.dp, top = 16.dp),
            onClick = {

            }
        ) {
            Text("Camera")
        }
    }
}