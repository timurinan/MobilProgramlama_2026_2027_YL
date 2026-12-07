package com.example.kisileruygulamasi.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kisileruygulamasi.data.entity.Kisiler
import com.example.kisileruygulamasi.data.repo.KisilerRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class AnasayfaViewModel (var kisilerRepository: KisilerRepository) : ViewModel() {

    var kisilerListesi = MutableStateFlow<List<Kisiler>>(listOf())

    init {
        kisileriYukle()
        kisilerListesi=kisilerRepository.kisilerListesi
    }

    fun sil(kisi_id:String){
        CoroutineScope(Dispatchers.Main).launch {
            kisilerRepository.sil(kisi_id)
        }
    }

    fun kisileriYukle(){
        CoroutineScope(Dispatchers.Main).launch {
            kisilerRepository.kisileriYukle()
        }
    }

    fun ara(aramaKelimesi:String) {
        CoroutineScope(Dispatchers.Main).launch {
            kisilerRepository.ara(aramaKelimesi)
        }
    }
}

