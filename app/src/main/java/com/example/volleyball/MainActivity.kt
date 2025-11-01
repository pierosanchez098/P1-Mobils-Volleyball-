package com.example.volleyball

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.volleyball.ui.theme.VolleyballTheme
import kotlin.reflect.KClass

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VolleyballTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    JugadoresScreen(
                        jugadores = LlistaJugadores.all(),
                        modifier = Modifier
                            .padding(paddingValues = innerPadding)
                            .fillMaxSize()
                            .padding(all = 16.dp)
                    )
                }
            }
        }
    }
}

data class Jugadora(
    val fullName: String,
    val faceRes: Int,
    val activityClass: KClass<out ComponentActivity>
)

object LlistaJugadores {
    fun all(): List<Jugadora> {
        return listOf(
            Jugadora("Liubov Sokolova", R.drawable.soko, LiubovActivity::class),
            Jugadora("Tijana Bošković", R.drawable.tijana, BoskovicActivity::class),
            Jugadora("Kim Yeon-koung", R.drawable.kim, KimActivity::class)
        )
    }
}

@Composable
fun JugadoraListItem(jugadora: Jugadora) {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                context.startActivity(
                    Intent(context, jugadora.activityClass.java)
                )
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = jugadora.faceRes),
                contentDescription = jugadora.fullName,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(width = 12.dp))
            Text(
                text = jugadora.fullName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun JugadoresScreen(
    jugadores: List<Jugadora>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = stringResource(id = R.string.jugadoras),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(height = 12.dp))
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(space = 8.dp)
        ) {
            items(items = jugadores) { p ->
                JugadoraListItem(jugadora = p)
            }
        }
    }
}

@Preview(showBackground = true, name = "Jugadoras list")
@Composable
fun JugadoresScreenPreview() {
    VolleyballTheme {
        JugadoresScreen(
            jugadores = LlistaJugadores.all(),
            modifier = Modifier
                .fillMaxSize()
                .padding(all = 16.dp)
        )
    }
}