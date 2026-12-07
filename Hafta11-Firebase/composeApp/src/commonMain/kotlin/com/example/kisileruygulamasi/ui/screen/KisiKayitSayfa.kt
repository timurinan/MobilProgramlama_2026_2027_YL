package com.example.kisileruygulamasi.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kisileruygulamasi.data.entity.Kisiler
import com.example.kisileruygulamasi.data.entity.kisiFormuValidator
import com.example.kisileruygulamasi.ui.viewmodel.KisiKayitViewModel
import io.konform.validation.Invalid
import io.konform.validation.Valid
import io.konform.validation.messagesAtPath
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KisiKayitSayfa(
    navController: NavController,
    kisiKayitViewModel: KisiKayitViewModel = koinViewModel<KisiKayitViewModel>()
){
    val tfKisiAd = remember { mutableStateOf("") }
    val tfKisiTel = remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = { TopAppBar(
            title = { Text(text = "Kişi Kayıt") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }){
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "")
                }
            }
        ) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = tfKisiAd.value,
                onValueChange = {tfKisiAd.value = it},
                label = {Text(text = "Kişi Ad")})

            TextField(
                value = tfKisiTel.value,
                onValueChange = { tfKisiTel.value = it },
                label = {Text(text = "Kişi Tel")})

            Button(modifier = Modifier.size(250.dp,50.dp),
                onClick = {
                    val (adHata, telHata) = validateKisi("",tfKisiAd.value, tfKisiTel.value)
                    if (adHata!=null){
                        scope.launch {
                            snackbarHostState.showSnackbar(adHata.toString())
                        }
                    }else if (telHata!=null){
                        scope.launch {
                            snackbarHostState.showSnackbar(telHata.toString())
                        }
                    }else{
                        kisiKayitViewModel.kaydet(tfKisiAd.value,tfKisiTel.value)
                        navController.popBackStack()
                    }

                }){ Text(text = "KAYDET") }

        }
    }
}
private fun validateKisi(kisi_id: String,kisi_ad: String,kisi_tel: String): Pair<String?, String?> {
    val result = kisiFormuValidator(
        Kisiler(
            kisi_id=kisi_id.trim(),
            kisi_ad = kisi_ad.trim(),
            kisi_tel = kisi_tel.trim()
        )
    )
    return when (result) {
        is Valid -> null to null
        is Invalid -> {
            val adHata = result.errors.messagesAtPath(Kisiler::kisi_ad).firstOrNull()
            val telHata = result.errors.messagesAtPath(Kisiler::kisi_tel).firstOrNull()
            adHata to telHata
        }
    }
}