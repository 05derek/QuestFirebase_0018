package com.example.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.modeldata.DetailSiswa
import com.example.myapplication.modeldata.UIStateSiswa
import com.example.myapplication.modeldata.toDetailSiswa
import com.example.myapplication.repositori.RepositorySiswa
import kotlinx.coroutines.launch

class DetailViewModel(private val repositorySiswa: RepositorySiswa) : ViewModel() {
    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    fun getDataSiswa(id: Int) {
        viewModelScope.launch {
            val siswa = repositorySiswa.getDataSiswa().find { it.id == id.toLong() }
            uiStateSiswa = UIStateSiswa(
                detailSiswa = siswa?.toDetailSiswa() ?: DetailSiswa()
            )
        }
    }
}