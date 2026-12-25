package com.example.myapplication.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.myapplication.repositori.AplikasiDataSiswa
import com.example.myapplication.viewmodel.DetailSiswaViewModel
import com.example.myapplication.viewmodel.EditSiswaViewModel
import com.example.myapplication.viewmodel.EntryViewModel
import com.example.myapplication.viewmodel.HomeViewModel

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa = (
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiDataSiswa
)

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { EntryViewModel(aplikasiDataSiswa().container.repositorySiswa) }
        initializer { DetailSiswaViewModel(this.createSavedStateHandle(), aplikasiDataSiswa().container.repositorySiswa) }
        initializer { EditSiswaViewModel(this.createSavedStateHandle(), aplikasiDataSiswa().container.repositorySiswa) }
    }
}