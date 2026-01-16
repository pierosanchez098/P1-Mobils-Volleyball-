// Important
package com.example.volleyball
import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.volleyball.GestorSQLExternModern
import com.example.volleyball.R
import com.example.volleyball.ui.components.HistorialEquips
import com.example.volleyball.ui.theme.VolleyballTheme
import org.json.JSONArray
import org.json.JSONObject
import kotlin.concurrent.thread

// Configuració
private const val BASE_URL = "http://192.168.1.24"
private const val EXTRA_JUGADOR_ID = "jugador_id"

public data class EtapaEquip(
    val team: String,
    val years: String,
    val logoUrl: String // URL absoluta per al logo (Coil)
)

class JugadorActivity : ComponentActivity() {

    // Estat
    private var isLoading by mutableStateOf(true)

    // Camps de la fitxa
    private var fullName by mutableStateOf("Loading...")
    private var nacionalitat by mutableStateOf("Loading...")
    private var naixement by mutableStateOf("Loading...")
    private var debut by mutableStateOf("Loading...")
    private var equipActual by mutableStateOf("Loading...")
    private var fotoUrl by mutableStateOf("")
    private val etapes = mutableStateListOf<EtapaEquip>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val jugador_id = intent.getIntExtra(EXTRA_JUGADOR_ID, -1)
        carregar_jugador_de_bd(jugador_id)
        setContent { jugador_screen() }
    }


    // Ruta absoluta a partir de la relativa
    private fun absolutize(ruta: String): String {
        val clean = ruta.trim()
        return when {
            clean.isEmpty() -> ""
            clean.startsWith("http://", true) ||
                    clean.startsWith("https://", true) -> clean

            clean.startsWith("/") -> "$BASE_URL$clean"
            else -> "$BASE_URL/$clean"
        }
    }

    private fun carregar_jugador_de_bd(jugador_id: Int) {
        thread {
            try {
                val gestor = GestorSQLExternModern()
                val arr: JSONArray? = gestor.connectar("$BASE_URL/get_jugador.php?id=$jugador_id")

                runOnUiThread {
                    if (arr == null || arr.length() == 0) {
                        isLoading = false
                    } else {
                        val obj = arr.getJSONObject(0)
                        parsejarJugador(obj)
                        isLoading = false
                    }
                }
                // Faltaria gestionar els errors
            } catch (e: Exception) {
            }
        }
    }

    @Composable
    private fun jugador_screen() {
        // Placeholders
        isLoading = true
        etapes.clear()
        fullName = "Loading..."
        nacionalitat = "Loading..."
        naixement = "Loading..."
        debut = "Loading..."
        equipActual = "Loading..."
        fotoUrl = ""

        VolleyballTheme {
            Scaffold(modifier = Modifier.fillMaxSize()) { inner ->
                JugadorCard(
                    isLoading = isLoading,
                    fullName = fullName,
                    nacionalitat = nacionalitat,
                    naixement = naixement,
                    debut = debut,
                    equipActual = equipActual,
                    fotoUrl = fotoUrl,
                    llistaEtapes = etapes,
                    modifier = Modifier
                        .padding(inner)
                        .verticalScroll(rememberScrollState())
                        .fillMaxSize()
                        .padding(16.dp)
                )
            }
        }
    }

    private fun parsejarJugador(obj: JSONObject) {
        val nom = obj.optString("nom")
        val cognoms = obj.optString("cognoms")
        fullName = listOf(nom, cognoms)
            .filter { it.isNotBlank() }
            .joinToString(" ")
            .ifBlank { "" }

        nacionalitat = obj.optString("nacionalitat").ifBlank { "" }
        naixement = obj.optString("data_naix", obj.optString("naixement")).ifBlank { "" }
        debut = obj.optString("debut_year", obj.optString("debut")).ifBlank { "" }
        equipActual = obj.optString("current_team", obj.optString("equip_actual")).ifBlank { "" }

        // Foto principal
        fotoUrl = absolutize(obj.optString("ruta_foto"))

        // Equips: [{team, years, logo}]
        etapes.clear()
        val equipsArr = obj.optJSONArray("equips")
        if (equipsArr != null) {
            for (i in 0 until equipsArr.length()) {
                val e = equipsArr.optJSONObject(i)
                val team = e.optString("team")
                val years = e.optString("years")
                val logoPath = e.optString("logo")   // exemple "/img/equips/mclaren.jpg"
                val logoUrl = absolutize(logoPath)
                if (team.isNotBlank()) {
                    etapes.add(EtapaEquip(team, years, logoUrl))
                }
            }
        }
    }

    @Composable
    fun JugadorCard(
        isLoading: Boolean,
        fullName: String,
        nacionalitat: String,
        naixement: String,
        debut: String,
        equipActual: String,
        fotoUrl: String,
        llistaEtapes: List<EtapaEquip>,
        modifier: Modifier = Modifier
    ) {
        val context = LocalContext.current
        Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(text = stringResource(R.string.fitxa_titol), fontWeight = FontWeight.Bold)

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = stringResource(R.string.nom_label), fontWeight = FontWeight.SemiBold)
                Text(text = fullName)
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = stringResource(R.string.nacionalitat_label), fontWeight = FontWeight.SemiBold)
                Text(text = nacionalitat)
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = stringResource(R.string.naix_label), fontWeight = FontWeight.SemiBold)
                Text(text = naixement)
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = stringResource(R.string.debut_label), fontWeight = FontWeight.SemiBold)
                Text(text = debut)
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = stringResource(R.string.team_label), fontWeight = FontWeight.SemiBold)
                Text(text = equipActual)
            }

            AsyncImage(
                model = ImageRequest.Builder(context).data(fotoUrl).crossfade(true).build(),
                contentDescription = "Foto del jugador/a",
                modifier = Modifier.fillMaxWidth().height(220.dp),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.placeholder),
                error = painterResource(R.drawable.placeholder),
                fallback = painterResource(R.drawable.placeholder)
            )

            HistorialEquips(llistaEtapes)

            Button(
                onClick = { (context as? Activity)?.finish() },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                enabled = !isLoading
            ) {
                Text(text = stringResource(R.string.back_button))
            }
        }
    }
}

