package com.example.socialratingsfedu.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.socialratingsfedu.api.RetrofitClient
import com.example.socialratingsfedu.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    private val _history = MutableStateFlow<List<HistoryItem>>(emptyList())
    val history: StateFlow<List<HistoryItem>> = _history

    private val _leaderboard = MutableStateFlow<List<User>>(emptyList())
    val leaderboard: StateFlow<List<User>> = _leaderboard

    private val _promoStatus = MutableStateFlow<String?>(null)
    val promoStatus: StateFlow<String?> = _promoStatus

    private val _isPromoLoading = MutableStateFlow(false)
    val isPromoLoading: StateFlow<Boolean> = _isPromoLoading

    fun loadProfile() {
        val uid = SessionManager.userId ?: return
        viewModelScope.launch {
            try {
                val response = RetrofitClient.instance.getProfile(uid)
                if (response.isSuccessful) {
                    _user.value = response.body()
                }
            } catch (e: Exception) {
                _user.value = null
            }
        }
    }

    fun loadHistory() {
        val uid = SessionManager.userId ?: return
        viewModelScope.launch {
            try {
                _history.value = RetrofitClient.instance.getHistory(uid)
            } catch (e: Exception) {
                _history.value = emptyList()
            }
        }
    }

    fun loadLeaderboard() {
        viewModelScope.launch {
            try {
                _leaderboard.value = RetrofitClient.instance.getLeaderboard()
            } catch (e: Exception) {
                _leaderboard.value = emptyList()
            }
        }
    }

    fun activatePromo(code: String) {
        val uid = SessionManager.userId ?: return
        if (code.isBlank()) {
            _promoStatus.value = "Введите код"
            return
        }

        viewModelScope.launch {
            _isPromoLoading.value = true
            _promoStatus.value = null
            try {
                val response = RetrofitClient.instance.activatePromo(PromoRequest(uid, code))
                if (response.isSuccessful) {
                    _promoStatus.value = response.body()?.message ?: "Успешно"
                    loadProfile()
                    loadHistory()
                } else {
                    val errorBody = response.errorBody()?.string()
                    // Try to parse error as JSON MessageResponse, fallback to raw string
                    val errorMsg = try {
                        val gson = com.google.gson.Gson()
                        val errorObj = gson.fromJson(errorBody, MessageResponse::class.java)
                        errorObj.message
                    } catch (e: Exception) {
                        errorBody ?: "Ошибка"
                    }
                    _promoStatus.value = errorMsg
                }
            } catch (e: Exception) {
                _promoStatus.value = "Ошибка сети"
            } finally {
                _isPromoLoading.value = false
            }
        }
    }
}
