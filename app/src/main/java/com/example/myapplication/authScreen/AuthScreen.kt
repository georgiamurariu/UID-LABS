package com.example.myapplication.authScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    viewModel: AuthViewModel,
    onLoginSuccess: (String) -> Unit = {}
){
    Scaffold(
        topBar = {
            TopAppBar(
                // Lab 8: Show the title of the current screen.
                title = { Text("Sign in") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(25.dp)

        ) {
            Text(
                text = "Username",
                fontSize = 30.sp
            )

            TextField(
                value = viewModel.username,
                onValueChange = { newUsername ->
                    viewModel.updateUsername(newUsername)
                },
//            supportingText = {
//                Text(
//                    text = viewModel.username
//                )
//                isError =
//            }
            )

            if (viewModel.usernameError.isNotEmpty()) {
                Text(
                    text = viewModel.usernameError,
                    color = Color.Red
                )
            }


            Spacer(Modifier.height(30.dp)) //Sau padding

            Text(
                text = "Password",
                fontSize = 30.sp
            )

            TextField(
                value = viewModel.password,
                onValueChange = { newPassword ->
                    viewModel.updatePassword(newPassword)
                },
                visualTransformation = PasswordVisualTransformation()
            )

            if (viewModel.passwordError.isNotEmpty()) {
                Text(
                    text = viewModel.passwordError,
                    color = Color.Red
                )
            }

            Button(
                onClick = {
                    if(viewModel.signIn()){
                        onLoginSuccess(viewModel.username)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 50.dp),
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                )
            ) {
                Text(
                    text = "Sign in"
                )
            }

            if (viewModel.authMessage.isNotEmpty()) {
                Text(
                    text = viewModel.authMessage,
                    color = if (viewModel.authMessage == "Login successful!") Color.Green else Color.Red
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AuthScreenPreview(){
//    AuthScreen()
}