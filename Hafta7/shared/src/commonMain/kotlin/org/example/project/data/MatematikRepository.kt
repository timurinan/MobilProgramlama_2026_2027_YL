package com.example.mvvmkullanimi

class MatematikRepository {
    var matematikDataSource = MatematikDataSource()

    suspend fun topla(alinanSayi1:String,alinanSayi2: String) : String  {
       return matematikDataSource.topla(alinanSayi1, alinanSayi2)
    }

    suspend fun carp(alinanSayi1:String,alinanSayi2: String) : String
    = matematikDataSource.carp(alinanSayi1, alinanSayi2)
}