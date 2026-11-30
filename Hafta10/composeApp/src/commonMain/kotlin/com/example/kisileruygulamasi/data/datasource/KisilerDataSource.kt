package com.example.kisileruygulamasi.data.datasource

import com.example.kisileruygulamasi.data.entity.Kisiler
import com.example.kisileruygulamasi.room.Veritabani
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class KisilerDataSource(var veritabani: Veritabani) {
    suspend fun kaydet(kisi_ad:String,kisi_tel:String){
        val yeniKisi = Kisiler(0,kisi_ad, kisi_tel)
        veritabani.getKisilerDao().kaydet(yeniKisi)
    }

    suspend fun guncelle(kisi_id:Int,kisi_ad:String,kisi_tel:String){
        val guncellenenKisi = Kisiler(kisi_id,kisi_ad, kisi_tel)
        veritabani.getKisilerDao().guncelle(guncellenenKisi)
    }

    suspend fun sil(kisi_id:Int){
        val silinenKisi = Kisiler(kisi_id,"", "")
        veritabani.getKisilerDao().sil(silinenKisi)
    }

    suspend fun kisileriYukle() : List<Kisiler> = withContext(Dispatchers.IO) {
        return@withContext veritabani.getKisilerDao().kisileriYukle()
    }

    suspend fun ara(aramaKelimesi:String) : List<Kisiler> = withContext(Dispatchers.IO) {
        return@withContext veritabani.getKisilerDao().ara(aramaKelimesi)
    }
}