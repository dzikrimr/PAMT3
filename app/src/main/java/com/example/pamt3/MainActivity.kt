package com.example.pamt3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pamt3.screen.DetailMahasiswa
import com.example.pamt3.screen.RegisterMahasiswa
import com.example.pamt3.screen.LoginMahasiswa
import com.example.pamt3.viewmodel.NavigationViewModel
import com.example.pamt3.viewmodel.Screen
import com.example.pamt3.ui.theme.PAMT3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PAMT3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navViewModel: NavigationViewModel = viewModel()

                    when (navViewModel.currentScreen.value) {
                        Screen.LOGIN -> {
                            LoginMahasiswa(
                                onLoginClick = {
                                    navViewModel.navigateToRegister()
                                },
                                onDaftarClick = {
                                    navViewModel.navigateToRegister()
                                }
                            )
                        }
                        Screen.REGISTER -> {
                            RegisterMahasiswa(
                                onRegisterSuccess = { nim, nama, email, alamat ->
                                    navViewModel.navigateToDetail(nim, nama, email, alamat)
                                }
                            )
                        }
                        Screen.DETAIL -> {
                            DetailMahasiswa(
                                nim = navViewModel.registeredNim.value,
                                nama = navViewModel.registeredNama.value,
                                email = navViewModel.registeredEmail.value,
                                alamat = navViewModel.registeredAlamat.value,
                                onDaftarClick = {
                                    navViewModel.navigateToRegister()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}