package com.example.socialratingsfedu.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.socialratingsfedu.api.RetrofitClient
import com.example.socialratingsfedu.model.LoginRequest
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

object SessionManager {
    var userId: Long? = null
}

class AuthViewModel : ViewModel() {
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun login(login: String, pass: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            Log.d("AUTH", "Попытка входа для: $login")
            try {
                val response = RetrofitClient.instance.login(LoginRequest(login, pass))
                if (response.isSuccessful) {
                    val user = response.body()
                    if (user?.id != null) {
                        SessionManager.userId = user.id
                        Log.d("AUTH", "Вход успешен, id: ${user.id}")
                        onSuccess()
                    } else {
                        _error.value = "Ошибка: пустой ответ от сервера"
                    }
                } else {
                    val errorMsg = response.errorBody()?.string() ?: "Ошибка ${response.code()}"
                    Log.e("AUTH", "Ошибка сервера: $errorMsg")
                    _error.value = "Сервер: $errorMsg"
                }
            } catch (e: Exception) {
                Log.e("AUTH", "Критическая ошибка сети", e)
                _error.value = "Нет связи с сервером (10.0.2.2:8080). Проверьте Firewall."
            } finally {
                _isLoading.value = false
            }
        }
    }
}
