package com.example.kisileruygulamasi.data.entity

import io.konform.validation.Validation
import io.konform.validation.constraints.maxLength
import io.konform.validation.constraints.minLength
import kotlinx.serialization.Serializable

@Serializable
data class Kisiler(var kisi_id:String,
                   var kisi_ad:String,
                   var kisi_tel:String)
    val kisiFormuValidator = Validation<Kisiler> {
        Kisiler::kisi_ad {
            minLength(2) hint "Ad alanı en az 2 karakter olmalıdır."
            maxLength(50) hint "Ad alanı en fazla 50 karakter olabilir."
            constrain("Ad alanı yalnızca boşluktan oluşamaz.") { it.trim().isNotEmpty() }
        }

        Kisiler::kisi_tel {
            minLength(10) hint "Telefon numarası en az 10 haneli olmalıdır."
            maxLength(15) hint "Telefon numarası en fazla 15 karakter olabilir."
        }


    }
