package com.jajan.jajanapps.presentation.register

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.jajan.jajanapps.R
import com.jajan.jajanapps.base.UIState
import com.jajan.jajanapps.domain.user.model.RegisterUser
import com.jajan.jajanapps.presentation.user.viewmodel.UserViewModel
import com.jajan.jajanapps.ui.theme.Purple80
import com.jajan.jajanapps.utils.emptyhandler.rememberTextFieldState
import com.jajan.jajanapps.utils.emptyhandler.validateEmailField
import com.jajan.jajanapps.utils.emptyhandler.validateRePassword
import com.jajan.jajanapps.utils.emptyhandler.validatePhoneNumber
import org.koin.androidx.compose.koinViewModel


@Composable
fun RegisterLayout(
    modifier: Modifier = Modifier,
    userViewModel: UserViewModel = koinViewModel(),
    navController: NavController,
) {
    val context = LocalContext.current
    val registerStateViewModel by userViewModel.postUserRegister.collectAsState()
    val email = rememberTextFieldState(errorMessage = "Field email can not be empty")
    val phoneNumber = rememberTextFieldState(errorMessage = "Field phone number can not be empty")
    val password = rememberTextFieldState(errorMessage = "Field password can not be empty")
    val rePassword = rememberTextFieldState(errorMessage = "Field re-password can not be empty")
    var passwordVisible by remember { mutableStateOf(false) }
    var rePasswordVisible by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    Column(
        modifier
            .verticalScroll(scrollState)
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

            Row(
                modifier = modifier.padding(
                    start = 16.dp,
                    top = 33.dp
                )
            ) {
                Text(
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontFamily = FontFamily.SansSerif,
                    text = "Sudah punya Akun? "
                )
                Text(
                    modifier = modifier.clickable {
                        navController.popBackStack()
                    },
                    fontSize = 14.sp,
                    color = Purple80,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    text = "Masuk"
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
                text = "No HP"
            )
            OutlinedTextField(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(
                        start = 16.dp,
                        top = 4.dp,
                        end = 16.dp
                    ),
                value = phoneNumber.value.text,
                onValueChange = { newText ->
                    phoneNumber.value =
                        phoneNumber.value.copy(text = newText, isError = false)
                },
                isError = phoneNumber.value.isError,
                singleLine = true
            )
            if (phoneNumber.value.isError) {
                Text(
                    text = phoneNumber.value.errorMessage,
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
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (passwordVisible) "Hide Password" else "Show Password"
                        )
                    }
                },
                onValueChange = { newText ->
                    password.value = phoneNumber.value.copy(text = newText, isError = false)
                },
                isError = password.value.isError,
                singleLine = true
            )
            if (password.value.isError) {
                Text(
                    text = password.value.errorMessage,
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
                text = "Masukkan Ulang Password"
            )
            OutlinedTextField(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(
                        start = 16.dp,
                        top = 4.dp,
                        end = 16.dp
                    ),
                value = rePassword.value.text,
                visualTransformation = if (rePasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(
                        onClick = {
                            rePasswordVisible = !rePasswordVisible
                        }) {
                        Icon(
                            imageVector = if (rePasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = if (rePasswordVisible) "Hide Password" else "Show Password"
                        )
                    }

                },
                onValueChange = { newText ->
                    rePassword.value = rePassword.value.copy(text = newText, isError = false)
                },
                isError = rePassword.value.isError,
                singleLine = true
            )
            if (rePassword.value.isError) {
                Text(
                    text = rePassword.value.errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
        }
        Spacer(
            modifier = modifier
                .weight(1f)
        )
        Button(
            modifier = modifier
                .padding(16.dp)
                .fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Purple80),
            shape = RoundedCornerShape(8.dp),
            onClick = {
                validateEmailField(email)
                validatePhoneNumber(phoneNumber)

                validateRePassword(password, rePassword)

                if (!email.value.isError && !phoneNumber.value.isError && !password.value.isError && !rePassword.value.isError) {
                    userViewModel.postUserRegister(
                        email = email.value.text,
                        phoneNumber = phoneNumber.value.text,
                        password = password.value.text
                    )
                }


            }) {
            Text(text = "Daftar")

        }
        when (val state = registerStateViewModel) {
            is UIState.Loading -> {
                Toast.makeText(context, "Berhasil1", Toast.LENGTH_SHORT).show()
            }

            is UIState.Empty -> {
                Toast.makeText(context, "Berhasil2", Toast.LENGTH_SHORT).show()
            }

            is UIState.Success -> {
//                showDialog = true
                RegisterSuccessLayout(
                    showDialog = true,
                    onDismiss = { showDialog = false
                    }
                )
            }

            is UIState.Error -> {
                Toast.makeText(context, "Berhasil4 ${state.message}", Toast.LENGTH_SHORT).show()
            }

            is UIState.Idle -> {

            }

        }
    }
}