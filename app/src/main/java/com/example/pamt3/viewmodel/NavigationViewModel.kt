package com.example.pamt3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State

enum class Screen {
    LOGIN,
    REGISTER,
    DETAIL
}

class NavigationViewModel : ViewModel() {
    private val _currentScreen = mutableStateOf(Screen.LOGIN)
    val currentScreen: State<Screen> = _currentScreen

    private val _registeredNim = mutableStateOf("")
    val registeredNim: State<String> = _registeredNim

    private val _registeredNama = mutableStateOf("")
    val registeredNama: State<String> = _registeredNama

    private val _registeredEmail = mutableStateOf("")
    val registeredEmail: State<String> = _registeredEmail

    private val _registeredAlamat = mutableStateOf("")
    val registeredAlamat: State<String> = _registeredAlamat

    fun navigateToLogin() {
        _currentScreen.value = Screen.LOGIN
    }

    fun navigateToRegister() {
        _currentScreen.value = Screen.REGISTER
    }

    fun navigateToDetail(nim: String, nama: String, email: String, alamat: String) {
        _registeredNim.value = nim
        _registeredNama.value = nama
        _registeredEmail.value = email
        _registeredAlamat.value = alamat
        _currentScreen.value = Screen.DETAIL
    }
}