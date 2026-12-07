package com.example.kisileruygulamasi.data.repo

import com.example.kisileruygulamasi.data.datasource.KisilerDataSource
import com.example.kisileruygulamasi.data.entity.Kisiler
import kotlinx.coroutines.flow.MutableStateFlow

class KisilerRepository (var kisilerDataSource: KisilerDataSource){

    var kisilerListesi = MutableStateFlow<List<Kisiler>>(listOf())

    init {
        kisilerListesi=kisilerDataSource.kisilerListesi
    }

    suspend fun kaydet(kisi_ad:String,kisi_tel:String) = kisilerDataSource.kaydet(kisi_ad, kisi_tel)

    suspend fun guncelle(kisi_id:String,kisi_ad:String,kisi_tel:String) = kisilerDataSource.guncelle(kisi_id, kisi_ad, kisi_tel)

    suspend fun sil(kisi_id:String) = kisilerDataSource.sil(kisi_id)

    suspend fun kisileriYukle() = kisilerDataSource.kisileriYukle()

    suspend fun ara(aramaKelimesi:String) = kisilerDataSource.ara(aramaKelimesi)
}