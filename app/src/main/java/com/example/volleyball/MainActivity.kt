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
import coil.compose.AsyncImage
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import org.json.JSONArray
import kotlin.concurrent.thread

private const val BASE_URL="http://192.168.1.24"

class MainActivity : ComponentActivity() {

    private val jugadorsState=mutableStateListOf<Jugador>()
    private var isLoading by mutableStateOf(true)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        jugadorsState.clear()
        jugadorsState.addAll(LlistaJugadores.placeholders())

// 2) Carreguem la llista real de la BD
        carregarJugadorsDesDeServidor()
        setContent {
            VolleyballTheme { // ← probablemente es un typo y debería ser F1Theme o tu tema
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { inner ->
                    Column(
                        modifier = Modifier
                            .padding(paddingValues = inner)
                            .fillMaxSize()
                            .padding(all = 16.dp)
                    ) {
                        // Título
                        Text(
                            text = stringResource(R.string.jugadoras),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(height = 12.dp))

                        // Lista
                        JugadorsList(
                            jugadors = jugadorsState,
                            isLoading = isLoading
                        )
                }
            }
        }
    }
}



data class Jugador(
    val id: Int,
    val fullName: String,
    val imageUrl: String,
)

object LlistaJugadores {
    // listaPilots mentre no tenim dades del servidor
    // Placeholders
    fun placeholders(): List<Jugador> = listOf(
        Jugador(-1,"Loading...",""),
        Jugador(-1,"Loading...",""),
        Jugador(-1,"Loading...","")
    )
}


    @Composable
    private fun JugadorListItem(jugador: Jugador, isLoading: Boolean) {
        val context = LocalContext.current
        val clickableEnabled = !isLoading && jugador.id >= 0

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = clickableEnabled) {
                    // Què passa al clicar?
                    val intent = Intent(context, JugadorActivity::class.java)
                    intent.putExtra("jugador_id", jugador.id)
                    context.startActivity(intent)
                },
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(all = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = jugador.imageUrl,
                    contentDescription = jugador.fullName,
                    modifier = Modifier.size(size = 56.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(id = R.drawable.placeholder),
                    error = painterResource(id = R.drawable.placeholder),
                    fallback = painterResource(id = R.drawable.placeholder)
                )
                Spacer(Modifier.width(width = 12.dp))
                Text(
                    text = jugador.fullName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }

    private fun carregarJugadorsDesDeServidor(){
        isLoading = true
        thread{
            try{
                val gestor = GestorSQLExternModern()
                val arr: JSONArray? = gestor.connectar(urlString = "$BASE_URL/get_jugadors.php")
                runOnUiThread{
                    if(arr == null){
                        jugadorsState.clear()
                        jugadorsState.add(Jugador(id = -1, fullName = "Sense connexió", imageUrl = ""))
                        isLoading = false
                        return@runOnUiThread
                    }

                    jugadorsState.clear()
                    for(i in 0 until arr.length()){
                        val obj = arr.getJSONObject(i)

                        // Format del JSON que retorna el PHP:
                        // {"id":"3","nom":"Fernando Alonso","ruta_foto":"/img/pilots/fernando_alonso.jpg", ...}
                        val id = obj.optString("id", "-1").toIntOrNull() ?: -1
                        val nom = obj.optString("nom") // ja ve complet
                        val cognoms = obj.optString("cognoms") // pot no existir

                        val fullName = (listOf(nom, cognoms).
                        filter { it.isNotBlank() }.
                        joinToString(separator = " ").
                        ifBlank { "-" })

                        val rutaRel = obj.optString("ruta_foto") // p.ex. "/img/pilots/kimi.jpg"
                        val url = if(rutaRel.startsWith(prefix = "/")) "$BASE_URL$rutaRel" else rutaRel

                        if(id >= 0){
                            jugadorsState.add(Jugador(id, fullName, imageUrl = url))
                        }
                    }

                    if(jugadorsState.isEmpty()){
                        jugadorsState.add(Jugador(id = -1, fullName = "No hi ha dades", imageUrl = ""))
                    }

                    isLoading = false
                }
            } catch(e: Exception){ // Faltaria gestionar error de connexió a la BD
            }
        }
    }

    @Composable
    private fun JugadorsList(jugadors: List<Jugador>, isLoading: Boolean) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(jugadors) { p -> JugadorListItem(p, isLoading) }
        }
    }

    }