package com.example.kisileruygulamasi.data.datasource

import androidx.compose.ui.text.toLowerCase
import com.example.kisileruygulamasi.data.entity.Kisiler
import com.example.kisileruygulamasi.data.entity.kisiFormuValidator
import dev.gitlive.firebase.firestore.CollectionReference
import io.konform.validation.Invalid
import io.konform.validation.Valid
import io.konform.validation.messagesAtDataPath
import io.konform.validation.messagesAtPath
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.withContext

class KisilerDataSource(var collectionKisiler:CollectionReference) {

    var kisilerListesi = MutableStateFlow<List<Kisiler>>(listOf())

    suspend fun kaydet(kisi_ad:String,kisi_tel:String) {
        val kisi_id=rasgeleStringId()
        val yeni_kisi=Kisiler(kisi_id,kisi_ad,kisi_tel)
        collectionKisiler.document(kisi_id).set(yeni_kisi)
    }

    suspend fun guncelle(kisi_id:String,kisi_ad:String,kisi_tel:String){
        val guncellenenKisi=HashMap<String,Any>()
        guncellenenKisi["kisi_ad"]=kisi_ad
        guncellenenKisi["kisi_tel"]=kisi_tel
        collectionKisiler.document(kisi_id).update(guncellenenKisi)
    }

    suspend fun sil(kisi_id:String){
        collectionKisiler.document(kisi_id).delete()
    }

    suspend fun kisileriYukle()  {
        collectionKisiler.snapshots.collect{querySnapshot->
            val kisiler=querySnapshot.documents.map {documentSnapshot ->
                documentSnapshot.data<Kisiler>()

            }
            kisilerListesi.value=kisiler

        }
    }

    suspend fun ara(aramaKelimesi:String) {

        collectionKisiler.snapshots.collect{querySnapshot->
            val kisiler=querySnapshot.documents.map {documentSnapshot ->
                documentSnapshot.data<Kisiler>()

            }

            val liste=ArrayList<Kisiler>()
            for (kisi in kisiler){
                if (kisi.kisi_ad.lowercase().contains(aramaKelimesi.lowercase())){
                    liste.add(kisi)
                }
            }
            kisilerListesi.value=liste

        }
    }
    private fun rasgeleStringId(): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        return (1..20)
            .map { chars.random() }
            .joinToString("")
    }


    }