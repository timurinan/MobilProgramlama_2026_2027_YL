package com.example.kisileruygulamasi.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.kisileruygulamasi.data.entity.Kisiler

@Dao
interface KisilerDao {

    @Query("select * from kisiler")
    suspend fun kisileriYukle():List<Kisiler>

    @Query("select * from kisiler where kisi_ad like '%'||:aramaKelimesi|| '%'")
    suspend fun ara(aramaKelimesi:String):List<Kisiler>

    @Insert()
    suspend fun kaydet(kisi:Kisiler)

    @Update
    suspend fun guncelle(kisi:Kisiler)

    @Delete
    suspend fun sil(kisi:Kisiler)
}