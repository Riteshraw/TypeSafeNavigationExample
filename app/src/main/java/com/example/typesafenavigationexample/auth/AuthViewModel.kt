package com.example.typesafenavigationexample.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {
    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    fun login(email: String, password: String) {
        _authState.value = AuthState.Loading
        // Simulate authentication
        if (email.isNotEmpty() && password.isNotEmpty()) {
            _isAuthenticated.value = true
            _authState.value = AuthState.Success
        } else {
            _authState.value = AuthState.Error("Invalid credentials")
        }
    }

    fun register(email: String, password: String, confirmPassword: String) {
        _authState.value = AuthState.Loading
        // Simulate registration
        if (email.isNotEmpty() && password.isNotEmpty() && password == confirmPassword) {
            _isAuthenticated.value = true
            _authState.value = AuthState.Success
        } else {
            _authState.value = AuthState.Error("Registration failed")
        }
    }

    fun logout() {
        _isAuthenticated.value = false
        _authState.value = AuthState.Idle
    }

    fun resetAuthState() {
        _authState.value = AuthState.Idle
    }
}

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val message: String) : AuthState()
}