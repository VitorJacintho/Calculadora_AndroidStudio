package com.example.mycalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculathorScreen()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyPreview() {
    CalculathorScreen()
}

@Composable
fun CalculathorScreen() {
    var visor by remember { mutableStateOf("0") }

    fun calcular(botao: String) {
        when {
            botao == "C" -> {
                visor = "0"
            }
            botao == "=" -> {
                val partes = visor.split(" ")
                if (partes.size == 3) {
                    val n1 = partes[0].replace(",", ".").toDoubleOrNull() ?: 0.0
                    val op = partes[1]
                    val n2 = partes[2].replace(",", ".").toDoubleOrNull() ?: 0.0
                    
                    val resultado = when (op) {
                        "+" -> n1 + n2
                        "-" -> n1 - n2
                        "X" -> n1 * n2
                        "/" -> n1 / n2
                        else -> 0.0
                    }
                    visor = resultado.toString().removeSuffix(".0").replace(".", ",")
                }
            }
            botao in listOf("+", "-", "X", "/") -> {
                if (!visor.contains(" ")) {
                    visor = visor + " " + botao + " "
                }
            }
            botao == "," -> {
                val partes = visor.split(" ")
                val ultimaParte = partes.last()
                if (!ultimaParte.contains(",")) {
                    visor = visor + ","
                }
            }
            botao in "0".."9" -> {
                if (visor == "0") {
                    visor = botao
                } else {
                    visor = visor + botao
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = visor,
                color = Color.White,
                fontSize = 48.sp,
                maxLines = 1
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(2.5f)
                .padding(8.dp)
                .background(Color.DarkGray)
        ) {
            val rows = listOf(
                listOf("C", "()", "%", "/"),
                listOf("7", "8", "9", "X"),
                listOf("4", "5", "6", "-"),
                listOf("1", "2", "3", "+"),
                listOf("+/-", "0", ",", "=")
            )

            for (rowLabels in rows) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (label in rowLabels) {
                        CalcButton(label) { calcular(label) }
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.CalcButton(text: String, onClick: () -> Unit) {
    val isOperator = text in listOf("/", "X", "-", "+", "=")
    val isSpecial = text in listOf("C", "()", "%")
    
    val containerColor = when {
        isOperator -> Color(0xFFFF9800)
        isSpecial -> Color.LightGray
        else -> Color(0xFF333333)
    }
    
    val contentColor = if (isSpecial) Color.Black else Color.White

    Button(
        onClick = onClick,
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .padding(vertical = 4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Text(
            text = text,
            fontSize = 24.sp
        )
    }
}
