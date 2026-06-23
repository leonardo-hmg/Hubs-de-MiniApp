package com.exemplo.hubappscompose

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ============================================================================
// ETAPA 1: DIRECIONAMENTOS E AS ROTAS (ENUM)
// ============================================================================
enum class Tela {
    MENU, CONTADOR, CONVERSOR, DADO
}

// ============================================================================
// ETAPA 4: ORQUESTRANDO TUDO NA MAINACTIVITY
// ============================================================================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Inicializa a variável controladora de tela baseado em estado
                    var telaAtual by remember { mutableStateOf(Tela.MENU) }

                    // Analisa o estado atual e desenha a tela correspondente
                    when (telaAtual) {
                        Tela.MENU -> TelaMenu(onNavegar = { destino -> telaAtual = destino })
                        Tela.CONTADOR -> TelaContador(onVoltar = { telaAtual = Tela.MENU })
                        Tela.CONVERSOR -> TelaConversor(onVoltar = { telaAtual = Tela.MENU })
                        Tela.DADO -> TelaDado(onVoltar = { telaAtual = Tela.MENU })
                    }
                }
            }
        }
    }
}

// ============================================================================
// ETAPA 2: TELA INICIAL DE SELEÇÃO (MENU)
// ============================================================================
@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC)) // Fundo cinza azulado claro
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Exercícios Compose",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1E3A8A)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Botão para o App 1 - Contador
        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("1. Contador de Cliques")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botão para o App 2 - Conversor
        Button(
            onClick = { onNavegar(Tela.CONVERSOR) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("2. Conversor de Temperatura")
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Botão para o App 3 - Dado Virtual
        Button(
            onClick = { onNavegar(Tela.DADO) },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("3. Dado Virtual")
        }
    }
}

// ============================================================================
// ETAPA 3: APLICATIVO 1 - CONTADOR DE CLIQUES
// ============================================================================
@Composable
fun TelaContador(onVoltar: () -> Unit) {
    var cliques by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Contador de Cliques",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Cliques: $cliques",
            fontSize = 36.sp,
            color = Color(0xFF3B82F6)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { cliques++ }) {
            Text("Incrementar (+1)")
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

// ============================================================================
// DESAFIO 1: TELA CONVERSOR (CELSIUS -> FAHRENHEIT)
// ============================================================================
@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    var textoCelsius by remember { mutableStateOf("") }
    var resultadoFahrenheit by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Conversor de Temperatura",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0284C7)
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = textoCelsius,
            onValueChange = { textoCelsius = it },
            label = { Text("Temperatura em °C") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                // Prevenção de travamento usando toDoubleOrNull()
                val celsius = textoCelsius.toDoubleOrNull()
                if (celsius != null) {
                    val fahrenheit = (celsius * 1.8) + 32
                    resultadoFahrenheit = String.format("%.1f °F", fahrenheit)
                } else {
                    resultadoFahrenheit = "Por favor, insira um valor válido."
                }
            },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("Converter")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (resultadoFahrenheit.isNotEmpty()) {
            Text(
                text = resultadoFahrenheit,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF1E293B)
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}

// ============================================================================
// DESAFIO 2: TELA DADO VIRTUAL (SORTEIO DE 1 A 6)
// ============================================================================
@Composable
fun TelaDado(onVoltar: () -> Unit) {
    var valorDado by remember { mutableStateOf("Toque para jogar") }
    var tirouSeis by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Dado Virtual",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF059669)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Exibição centralizada com destaque visual
        Text(
            text = valorDado,
            fontSize = if (valorDado.toIntOrNull() != null) 72.sp else 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (tirouSeis) Color(0xFFDC2626) else Color(0xFF059669)
        )

        // Desafio Extra: Texto comemorativo ao tirar o número 6
        if (tirouSeis) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "🎉 Incrível! Você tirou a pontuação máxima! 🎉",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFDC2626)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                val sorteio = (1..6).random()
                valorDado = sorteio.toString()
                tirouSeis = (sorteio == 6)
            },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669))
        ) {
            Text("Rolar Dado")
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}