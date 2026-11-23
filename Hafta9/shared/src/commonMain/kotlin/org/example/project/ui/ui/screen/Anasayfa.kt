package com.example.kisileruygulamasi.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kisileruygulamasi.data.entity.Kisiler
import com.example.kisileruygulamasi.ui.viewmodel.AnasayfaViewModel
import denemehafta6_2.shared.generated.resources.Res
import denemehafta6_2.shared.generated.resources.baseline_clear_24
import denemehafta6_2.shared.generated.resources.outline_add_24
import denemehafta6_2.shared.generated.resources.outline_find_in_page_24
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Anasayfa(
    navController: NavController,
    anasayfaViewModel: AnasayfaViewModel = viewModel { AnasayfaViewModel() }
){
    val aramaYapiliyorMu = remember { mutableStateOf(false) }
    val tf = remember { mutableStateOf("") }
    val kisilerListesi = anasayfaViewModel.kisilerListesi.collectAsState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(key1 = true){
        anasayfaViewModel.kisileriYukle()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    if(aramaYapiliyorMu.value){
                        TextField(
                            value = tf.value,
                            onValueChange = {
                                tf.value = it
                                anasayfaViewModel.ara(it)
                                            },
                            label = {Text(text = "Ara")},
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedLabelColor = Color.Transparent,
                                unfocusedLabelColor = Color.Black,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                            )
                        )
                    }else{
                        Text(text = "Kişiler")
                    }
                        },
                actions = {
                    if(aramaYapiliyorMu.value){
                        IconButton(onClick = {
                            aramaYapiliyorMu.value = false
                            tf.value = ""
                        }){ Icon(painter = painterResource(Res.drawable.baseline_clear_24), contentDescription = "") }
                    }else{
                        IconButton(onClick = {
                            aramaYapiliyorMu.value = true
                        }){ Icon(painter = painterResource(Res.drawable.outline_find_in_page_24), contentDescription = "") }
                    }
                }
            ) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("kisiKayitSayfa") },
                content = {
                    Icon(painter = painterResource(Res.drawable.outline_add_24), contentDescription = "")
                }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            items(
                count = kisilerListesi.value.count(),
                itemContent = {//0,1,2
                    val kisi = kisilerListesi.value[it]
                    Card(modifier = Modifier.padding(all = 5.dp)){
                        Row(
                            modifier = Modifier.fillMaxWidth().clickable {
                                val kisiJson = Json.encodeToString(kisi)
                                navController.navigate("kisiDetaySayfa/$kisiJson")
                            },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ){
                            Column(modifier = Modifier.padding(all = 10.dp)) {
                                Text(text = kisi.kisi_ad, fontSize = 20.sp)
                                Spacer(modifier = Modifier.size(10.dp))
                                Text(text = kisi.kisi_tel)
                            }
                            IconButton(onClick = {
                                scope.launch {
                                    val sb = snackbarHostState
                                        .showSnackbar(message = "${kisi.kisi_ad} silinsin mi?", actionLabel = "Evet")
                                    if(sb == SnackbarResult.ActionPerformed){
                                        anasayfaViewModel.sil(kisi.kisi_id)
                                    }
                                }
                            }){ Icon(painter = painterResource(Res.drawable.baseline_clear_24), contentDescription = "")}
                        }
                    }
                }
            )
        }
    }
}