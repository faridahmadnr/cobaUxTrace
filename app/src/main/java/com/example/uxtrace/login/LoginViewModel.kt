package com.example.uxtrace.login


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uxtrace.data.prefs.PrefsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val rememberMe: Boolean = false,
    val emailError: String = "",
    val passwordError: String = ""
)

class LoginViewModel(
    private val prefs: PrefsManager? = null
) : ViewModel() {


    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var rememberMe by mutableStateOf(false)
        private set

    var emailError by mutableStateOf("")
        private set

    var passwordError by mutableStateOf("")
        private set

    private val adminEmail = "superadmin@gmail.com"
    private val adminPassword = "123456"

    fun onEmailChanged(value: String) {
        email = value
        emailError = ""
    }

    fun onPasswordChanged(value: String) {
        password = value
        passwordError = ""
    }

    fun onRememberMeChanged(value: Boolean) {
        rememberMe = value
    }

    fun login(onSuccess: () -> Unit) {
        emailError = ""
        passwordError = ""

        if (email.isBlank()) emailError = "Email wajib diisi"
        if (password.isBlank()) passwordError = "Password wajib diisi"

        if (emailError.isNotEmpty() || passwordError.isNotEmpty()) return

        if (email == adminEmail && password == adminPassword) {
            onSuccess()
        } else {
            emailError = "Email atau password salah"
        }
    }
}

