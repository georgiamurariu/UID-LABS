package com.example.myapplication.authScreen

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AuthViewModel: ViewModel() {
    var username by mutableStateOf("")
        private set

    var usernameError by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var passwordError by mutableStateOf("")
        private set

    var authMessage by mutableStateOf("")
        private set



    fun updateUsername(value: String){
        username = value
    }

    fun updatePassword(value : String){
        password = value
    }

    fun signIn(): Boolean{

        usernameError = when {
            username.isBlank() -> "Username cannot be empty!!"
            username.length < 3 -> "Username is too short!"
            else -> ""
        }

        passwordError = when {
            password.isBlank() -> "Password cannot be empty!"
            password.length < 6 -> "Password is too short!"
            else -> ""
        }

        if(passwordError.isEmpty() && usernameError.isEmpty()){
            if(username == "admin" && password == "password"){
                authMessage = "Login successful!"
                return true
            } else{
                authMessage = "Login failed. Username or password are incorrect!";
                return false
            }
        } else {
            authMessage = ""
            return false
        }
//        if(username.isBlank()){ //Blank ia in considerare si "    "
//            usernameError = "Username cannot be empty!"
//        }
//        else if(username.length < 3){
//            usernameError = "Username must have more than 3 characters!"
//        }
    }
    fun resetAuth(){
        password = ""
        authMessage = ""
        usernameError = ""
        passwordError = ""
    }
}