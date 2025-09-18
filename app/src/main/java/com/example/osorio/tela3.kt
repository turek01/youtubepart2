package com.example.osorio

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

data class Mensagem(val autor: String, val conteudo: String)

@Composable
fun Tela3(onVoltarClick: () -> Unit) {
    val context = LocalContext.current

    val mensagens = remember {
        mutableStateListOf(
            Mensagem("João", "Muito bom esse vídeo!"),
            Mensagem("Maria", "Alguém mais está assistindo agora?"),
            Mensagem("Pedro", "Top demais 🔥"),
            Mensagem("Ana", "Estou aprendendo muito aqui!"),
            Mensagem("Lucas", "O apresentador manda bem!")
        )
    }

    var novaMensagem by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        BotaoVoltar(onVoltarClick)
        Spacer(modifier = Modifier.height(12.dp))
        Card(
            modifier = Modifier.fillMaxWidth().height(240.dp),
            colors = CardDefaults.cardColors(Color.LightGray)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Player de vídeo", textAlign = TextAlign.Center)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text("Comentários", style = MaterialTheme.typography.titleMedium)
        LazyColumn(
            modifier = Modifier.weight(1f).padding(vertical = 8.dp)
        ) {
            items(mensagens.reversed()) { msg ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(Color(0xFFEFEFEF))
                ) {
                    Text(text = "${msg.autor}: ${msg.conteudo}", modifier = Modifier.padding(8.dp))
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = novaMensagem,
                onValueChange = { novaMensagem = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Escreva um comentário...") }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = {
                    if (novaMensagem.isNotBlank()) {
                        mensagens.add(Mensagem("Você", novaMensagem))
                        Toast.makeText(context, "Comentário enviado!", Toast.LENGTH_SHORT).show()
                        novaMensagem = ""
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Enviar", color = Color.White)
            }
        }
    }
}

@Composable
fun BotaoVoltar(onVoltarClick: () -> Unit) {
    Button(
        onClick = onVoltarClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
        modifier = Modifier.padding(10.dp, 0.dp, 0.dp, 0.dp)
    ) {
        Text("Voltar", color = Color.White)
    }
}
