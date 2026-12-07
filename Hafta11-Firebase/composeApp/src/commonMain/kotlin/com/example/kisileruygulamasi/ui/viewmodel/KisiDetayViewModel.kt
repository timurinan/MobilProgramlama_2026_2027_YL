package com.example.kisileruygulamasi.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kisileruygulamasi.data.repo.KisilerRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class KisiDetayViewModel( var kisilerRepository: KisilerRepository) : ViewModel() {

    fun guncelle(kisi_id:String,kisi_ad:String,kisi_tel:String){
        CoroutineScope(Dispatchers.Main).launch {
            kisilerRepository.guncelle(kisi_id, kisi_ad, kisi_tel)
        }
    }
}