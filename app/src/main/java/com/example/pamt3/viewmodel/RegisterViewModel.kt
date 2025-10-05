package com.example.pamt3.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State

class RegisterViewModel : ViewModel() {
    private val _nim = mutableStateOf("")
    val nim: State<String> = _nim

    private val _nama = mutableStateOf("")
    val nama: State<String> = _nama

    private val _email = mutableStateOf("")
    val email: State<String> = _email

    private val _alamat = mutableStateOf("")
    val alamat: State<String> = _alamat

    fun onNimChange(newValue: String) {
        _nim.value = newValue
    }

    fun onNamaChange(newValue: String) {
        _nama.value = newValue
    }

    fun onEmailChange(newValue: String) {
        _email.value = newValue
    }

    fun onAlamatChange(newValue: String) {
        _alamat.value = newValue
    }

    fun registerMahasiswa(onSuccess: (String, String, String, String) -> Unit) {
        if (_nim.value.isNotBlank() &&
            _nama.value.isNotBlank() &&
            _email.value.isNotBlank() &&
            _alamat.value.isNotBlank()
        ) {
            onSuccess(_nim.value, _nama.value, _email.value, _alamat.value)

            _nim.value = ""
            _nama.value = ""
            _email.value = ""
            _alamat.value = ""
        }
    }
}