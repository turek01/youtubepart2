package com.example.osorio

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Tela2(onVoltarClick: () -> Unit, onConfiguracoesClick: () -> Unit) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        cabecalho(onVoltarClick, onConfiguracoesClick)
        Spacer(modifier = Modifier.height(16.dp))
        linhaInscreverESubscritos {
            Toast.makeText(context, "Você se inscreveu!", Toast.LENGTH_SHORT).show()
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Vídeos do canal", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            linhaVideos()
            linhaVideos()
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Reels e Shots", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(bottom = 8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            cardReel("Reel 1", Modifier.weight(1f))
            cardReel("Reel 2", Modifier.weight(1f))
            cardReel("Reel 3", Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        botaoVoltar(onVoltarClick)
    }
}

@Composable
fun cabecalho(onVoltarClick: () -> Unit, onConfiguracoesClick: () -> Unit) {
    Card(colors = CardDefaults.cardColors(Color.LightGray), modifier = Modifier.height(100.dp).fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(20.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onVoltarClick) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar", tint = Color.Red)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Icon(Icons.Default.Face, contentDescription = "", modifier = Modifier.size(40.dp), tint = Color.Red)
            Spacer(modifier = Modifier.width(20.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Christian Turek", style = MaterialTheme.typography.headlineSmall)
                Text("Crie um Canal", style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onConfiguracoesClick) {
                Icon(Icons.Filled.Settings, contentDescription = "Configurações", tint = Color.Red)
            }
        }
    }
}

@Composable
fun linhaInscreverESubscritos(onInscreverClick: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Button(onClick = onInscreverClick, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
            Text("Inscrever-se", color = Color.White)
        }
        Text("700 inscritos", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun linhaVideos() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        cardVideo("Vídeo 1", Modifier.weight(1f))
        cardVideo("Vídeo 2", Modifier.weight(1f))
    }
}

@Composable
fun cardVideo(titulo: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier.height(100.dp), colors = CardDefaults.cardColors(Color.LightGray)) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(titulo, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun cardReel(titulo: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier.height(220.dp), colors = CardDefaults.cardColors(Color.LightGray)) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(titulo, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun botaoVoltar(onVoltarClick: () -> Unit) {
    Button(onClick = onVoltarClick, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
        Text("Voltar", color = Color.White)
    }
}
