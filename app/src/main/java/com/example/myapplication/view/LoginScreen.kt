package com.example.myapplication.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.R
import com.example.myapplication.ui.theme.OurPeach40
import com.example.myapplication.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: (String) -> Unit,
    loginViewModel: LoginViewModel = viewModel()
) {
    val passwordFocusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    val fondoOscuro = Color(0xFF1E1B18)
    val textoClaro = Color(0xFFF2ECFF)

    val ejecutarLogin = {
        if (!loginViewModel.isLoading) {
            focusManager.clearFocus()
            loginViewModel.iniciarSesion(context) { rolDetectado ->
                onLoginSuccess(rolDetectado)
            }
        }
    }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .background(fondoOscuro)
            .padding(32.dp)
    ) {

        Image(
            painter = painterResource(id = R.drawable.logooursour),
            contentDescription = "Logo de Our Sour",
            modifier = Modifier
                .size(180.dp)
                .padding(bottom = 16.dp)
        )

        Text(
            text = "Bienvenido",
            fontSize = 25.sp,
            color = textoClaro,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        OutlinedTextField(
            value = loginViewModel.mail,
            onValueChange = { loginViewModel.cambiarMail(it) },
            label = { Text("Correo", color = OurPeach40) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            singleLine = true,
            enabled = !loginViewModel.isLoading,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = OurPeach40,
                unfocusedBorderColor = OurPeach40.copy(alpha = 0.5f),
                focusedTextColor = textoClaro,
                unfocusedTextColor = textoClaro,
                cursorColor = OurPeach40
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            keyboardActions = KeyboardActions(onNext = { passwordFocusRequester.requestFocus() })
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = loginViewModel.pass,
            onValueChange = { loginViewModel.cambiarPass(it) },
            label = { Text("Contraseña", color = OurPeach40) },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(passwordFocusRequester),
            visualTransformation = PasswordVisualTransformation(),
            shape = RoundedCornerShape(30.dp),
            singleLine = true,
            enabled = !loginViewModel.isLoading,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = OurPeach40,
                unfocusedBorderColor = OurPeach40.copy(alpha = 0.5f),
                focusedTextColor = textoClaro,
                unfocusedTextColor = textoClaro,
                cursorColor = OurPeach40
            ),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(
                onDone = {
                    ejecutarLogin()
                }
            )
        )

        loginViewModel.errorMensaje?.let { mensajeError ->
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = mensajeError,
                color = Color(0xFFFF6B6B),
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            onClick = { ejecutarLogin() },
            enabled = !loginViewModel.isLoading,
            shape = RoundedCornerShape(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = OurPeach40,
                contentColor = Color.White
            )
        ) {
            if (loginViewModel.isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                Text("Iniciar Sesión", fontSize = 16.sp)
            }
        }
    }
}