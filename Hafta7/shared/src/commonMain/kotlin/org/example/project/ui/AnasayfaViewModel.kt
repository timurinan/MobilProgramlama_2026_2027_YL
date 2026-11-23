package com.example.mvvmkullanimi

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class AnasayfaViewModel : ViewModel() {
    var sonuc = MutableStateFlow("0")
    var matematikRepository = MatematikRepository()

    fun topla(alinanSayi1:String,alinanSayi2: String){
        CoroutineScope(Dispatchers.Main).launch{
            sonuc.value = matematikRepository.topla(alinanSayi1, alinanSayi2)
        }
    }

    fun carp(alinanSayi1:String,alinanSayi2: String){
        CoroutineScope(Dispatchers.Main).launch{
            sonuc.value = matematikRepository.carp(alinanSayi1, alinanSayi2)
        }
    }
}