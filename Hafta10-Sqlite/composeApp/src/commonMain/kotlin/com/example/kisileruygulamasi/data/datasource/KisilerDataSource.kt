package com.example.kisileruygulamasi.data.datasource

import com.example.kisileruygulamasi.data.entity.Kisiler
import com.example.kisileruygulamasi.room.Veritabani
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class KisilerDataSource(var veritabani: Veritabani) {

    suspend fun kaydet(kisi_ad:String,kisi_tel:String){
        var kisi=Kisiler(0,kisi_ad,kisi_tel)
        veritabani.getKisilerDao().kaydet(kisi)
    }

    suspend fun guncelle(kisi_id:Int,kisi_ad:String,kisi_tel:String){
        var guncel_kisi=Kisiler(kisi_id, kisi_ad, kisi_tel)
        veritabani.getKisilerDao().guncelle(guncel_kisi)
    }

    suspend fun sil(kisi_id:Int){
        val silinen_kisi=Kisiler(kisi_id,"", kisi_tel = "")
        veritabani.getKisilerDao().sil(silinen_kisi)
    }

    suspend fun kisileriYukle() : List<Kisiler> = withContext(Dispatchers.IO) {
        return@withContext veritabani.getKisilerDao().kisileriYukle()
    }

    suspend fun ara(aramaKelimesi:String) : List<Kisiler> = withContext(Dispatchers.IO) {
        return@withContext veritabani.getKisilerDao().ara(aramaKelimesi)
    }
}