package com.example.osorio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            TelaHome(
                onPerfilClick = { navController.navigate("perfil") },
                onVideoClick = { navController.navigate("tela3") }
            )
        }
        composable("perfil") {
            Tela2(
                onVoltarClick = { navController.popBackStack() },
                onConfiguracoesClick = { navController.navigate("tela4") } // abre Tela4
            )
        }
        composable("tela3") {
            Tela3(onVoltarClick = { navController.popBackStack() })
        }
        composable("tela4") {
            Tela4(onVoltarClick = { navController.popBackStack() })
        }
    }
}

@Composable
fun TelaHome(onPerfilClick: () -> Unit, onVideoClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Cabeçalho
        Card(
            colors = CardDefaults.cardColors(Color.LightGray),
            modifier = Modifier.height(64.dp).fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(28.dp).background(Color.Red),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Color.White)
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    "YouTube",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onPerfilClick) {
                    Icon(Icons.Filled.Face, contentDescription = "Perfil", tint = Color.Red)
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        // Categorias
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ChipCat("Tudo", selecionado = true)
            ChipCat("Música")
            ChipCat("Jogos")
            ChipCat("Tecnologia")
            ChipCat("Notícias")
        }

        Spacer(Modifier.height(12.dp))

        // Vídeos
        VideoCardSimples(
            titulo = "Jetpack Compose do zero: Layouts essenciais",
            canal = "Canal Android BR",
            info = "12 mil visualizações • há 3 dias",
            duracao = "12:34",
            onClick = onVideoClick
        )
        Spacer(Modifier.height(10.dp))
        VideoCardSimples(
            titulo = "Kotlin na prática: dicas rápidas",
            canal = "Dev Kotlinando",
            info = "48 mil visualizações • há 1 semana",
            duracao = "08:19",
            onClick = onVideoClick
        )
        Spacer(Modifier.height(10.dp))
        VideoCardSimples(
            titulo = "Material 3: compondo uma UI simples",
            canal = "CodeLab Express",
            info = "7,8 mil visualizações • há 5 dias",
            duracao = "22:10",
            onClick = onVideoClick
        )

        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun ChipCat(texto: String, selecionado: Boolean = false) {
    Card(
        colors = CardDefaults.cardColors(if (selecionado) Color.Black else Color.LightGray),
        modifier = Modifier.height(34.dp)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 12.dp).fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                texto,
                color = if (selecionado) Color.White else Color.Unspecified,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun VideoCardSimples(
    titulo: String,
    canal: String,
    info: String,
    duracao: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Card(
            colors = CardDefaults.cardColors(Color.LightGray),
            modifier = Modifier.fillMaxWidth().height(190.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomEnd
            ) {
                Card(
                    colors = CardDefaults.cardColors(Color.Black),
                    modifier = Modifier.padding(8.dp).height(22.dp)
                ) {
                    Box(
                        modifier = Modifier.padding(horizontal = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(duracao, color = Color.White, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.Top,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Filled.Face, contentDescription = null, modifier = Modifier.size(36.dp), tint = Color.Red)
            Spacer(Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, maxLines = 2)
                Text("$canal • $info", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}