package com.jajan.jajanapps.presentation.login

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.presentation.navitgation.HomeScreenNavigation
import com.jajan.jajanapps.presentation.user.viewmodel.UserViewModel
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.emptyhandler.rememberTextFieldState
import com.jajan.jajanapps.utils.emptyhandler.validateEmailField
import com.jajan.jajanapps.utils.emptyhandler.validatePassword
import org.koin.androidx.compose.koinViewModel

@Composable
fun LoginLayout(
    modifier: Modifier = Modifier,
    navController: NavController,
    userViewModel: UserViewModel = koinViewModel()
) {
    val userStateViewModel by userViewModel.postUserLogin.collectAsState()
    val email = rememberTextFieldState(errorMessage = "Field email can not be empty")
    val password = rememberTextFieldState(errorMessage = "Field password can not be empty")
    val context = LocalContext.current
    Column {
        Image(
            modifier = modifier
                .padding(start = 16.dp, top = 16.dp),
            painter = painterResource(id = R.drawable.logo_login),
            contentDescription = "Logo"
        )

        Text(
            modifier = modifier
                .padding(
                    start = 16.dp,
                    top = 60.dp
                ),
            fontSize = 16.sp,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            text = "Silahkan masuk untuk melanjutkan"
        )
        Row(
            modifier = modifier.padding(start = 16.dp)
        ) {
            Text(
                fontSize = 14.sp,
                color = Color.Gray,
                fontFamily = FontFamily.SansSerif,
                text = "Belum punya Akun? "
            )
            Text(
                modifier = Modifier.clickable {
                    navController.navigate(HomeScreenNavigation.Register.route)
                },
                fontSize = 14.sp,
                color = Purple80,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Bold,
                text = "Daftar"
            )
        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 24.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Email"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 4.dp,
                    end = 16.dp
                ),
            value = email.value.text,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Purple80,
            ),
            onValueChange = { newText ->
                email.value = email.value.copy(text = newText, isError = false)
            },
            isError = email.value.isError,
            singleLine = true
        )

        if (email.value.isError) {
            Text(
                text = email.value.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Text(
            modifier = modifier.padding(
                start = 16.dp,
                top = 26.dp
            ),
            fontSize = 14.sp,
            color = Color.Gray,
            fontFamily = FontFamily.SansSerif,
            text = "Password"
        )
        OutlinedTextField(
            modifier = modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    top = 4.dp,
                    end = 16.dp
                ),
            value = password.value.text,
            trailingIcon = { Icon(imageVector = Icons.Default.Favorite, contentDescription = "t") },
            onValueChange = { newText ->
                password.value = password.value.copy(text = newText, isError = false)
            },
            isError = password.value.isError,
            singleLine = true)
        if (password.value.isError) {
            Text(
                text = password.value.errorMessage,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Text(
            modifier = modifier
                .padding(
                    top = 16.dp,
                    end = 16.dp
                )
                .align(Alignment.End),
            fontSize = 14.sp,
            color = Purple80,
            fontFamily = FontFamily.SansSerif,
            text = "Lupa Password?"
        )
        Button(
            modifier = modifier
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp
                )
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
            shape = RoundedCornerShape(8.dp),

            onClick = {
//                navController.navigate(HomeScreenNavigation.CameraRegisterStore.route)

                validateEmailField(email)
                validatePassword(password)

                if(!email.value.isError && !password.value.isError) {
                    userViewModel.postUserLogin(
                        email = email.value.text,
                        password = password.value.text
                    )
                }
            }) {
            Text(text = "Masuk")
        }

        LaunchedEffect(key1 = userStateViewModel) {
            when (val state = userStateViewModel) {
                is UIState.Loading -> {
                    Toast.makeText(context, "Berhasil1 ", Toast.LENGTH_SHORT).show()
                }
                is UIState.Empty -> {
                    Toast.makeText(context, "Berhasil2}", Toast.LENGTH_SHORT).show()
                }
                is UIState.Success -> {
                    Toast.makeText(context, "Berhasil3}", Toast.LENGTH_SHORT).show()
                    navController.navigate(HomeScreenNavigation.Account.route)
                }
                is UIState.Error -> {
                    Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
                }
//                is UIState.Idle -> {
//                    Toast.makeText(context, "Berhasil4 ", Toast.LENGTH_SHORT).show()
//                }
            }
        }
    }
}