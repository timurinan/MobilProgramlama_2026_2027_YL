package com.example.kisileruygulamasi.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity
data class Kisiler(@PrimaryKey(autoGenerate = true) var kisi_id:Int,
                   var kisi_ad:String,
                   var kisi_tel:String) {
}