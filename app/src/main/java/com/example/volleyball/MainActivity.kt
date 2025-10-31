package com.example.volleyball

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.volleyball.ui.theme.VolleyballTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VolleyballTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlayerCard(
                        modifier = Modifier
                            .padding(paddingValues = innerPadding)
                            .verticalScroll(state = rememberScrollState())
                            .fillMaxSize()
                            .padding(all = 16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PlayerCard(modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(space = 12.dp)) {
        Text(text = "Ficha de la jugadora",
            fontWeight = FontWeight.Bold
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Nombre:", fontWeight = FontWeight.SemiBold)
            Text(text = "Liubov Sokolova")
        }
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Nacionalidad:", fontWeight = FontWeight.SemiBold)
            Text(text = "Rusa")
        }
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Fecha de nacimiento:", fontWeight = FontWeight.SemiBold)
            Text(text = "04/12/1977")
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Año de debut:", fontWeight = FontWeight.SemiBold)
            Text(text = "1990")
        }

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Escuderia actual:", fontWeight = FontWeight.SemiBold)
            Text(text = "Retirada")
        }

        Image(
            painter = painterResource(id = R.drawable.soko),
            contentDescription = "Foto de la voleybolista",
            modifier = Modifier
                .fillMaxWidth()
                .height(height = 220.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PlayerCardPreview() {
    FilTheme {
        PlayerCard(modifier = Modifier.padding(all = 16.dp))
    }
}

