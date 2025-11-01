package com.example.volleyball

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.volleyball.ui.theme.VolleyballTheme
import androidx.compose.ui.platform.LocalContext
import android.app.Activity
import com.example.volleyball.Item_Etapa

class BoskovicActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VolleyballTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PlayerCardBoskovic(
                        modifier = Modifier
                            .padding(innerPadding)
                            .verticalScroll(rememberScrollState())
                            .fillMaxSize()
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PlayerCardBoskovic(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(id = R.string.fitxa_titol),
            fontWeight = FontWeight.Bold
        )

        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(id = R.string.nom_label), fontWeight = FontWeight.SemiBold)
            Text(text = stringResource(id = R.string.nom_boskovic_value))
        }

        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(id = R.string.nacionalitat_label), fontWeight = FontWeight.SemiBold)
            Text(text = stringResource(id = R.string.nacionalitat_boskovic_value))
        }

        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(id = R.string.naix_label), fontWeight = FontWeight.SemiBold)
            Text(text = stringResource(id = R.string.naix_boskovic_value))
        }

        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(id = R.string.debut_label), fontWeight = FontWeight.SemiBold)
            Text(text = stringResource(id = R.string.debut_boskovic_value))
        }

        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(text = stringResource(id = R.string.team_label), fontWeight = FontWeight.SemiBold)
            Text(text = stringResource(id = R.string.team_boskovic_value))
        }

        Image(
            painter = painterResource(id = R.drawable.tijana),
            contentDescription = stringResource(id = R.string.nom_boskovic_value),
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentScale = ContentScale.Crop
        )

        HistorialEquipsBoskovic(
            llista_etapes = boskovic_etapes()
        )

        Button(
            onClick = { (context as? Activity)?.finish() },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text(text = stringResource(id = R.string.back_button))
        }
    }
}

@Composable
fun HistorialEquipsBoskovic(llista_etapes: List<EtapaEquip>) {
    Column() {
        Text(
            text = stringResource(id = R.string.teams_history),
            fontWeight = FontWeight.Bold
        )

        androidx.compose.material3.HorizontalDivider(
            modifier = Modifier.padding(top = 4.dp, bottom = 8.dp)
        )

        llista_etapes.forEach { etapa ->
            Item_Etapa(etapa_equip = etapa)
        }
    }
}

fun boskovic_etapes(): List<EtapaEquip> = listOf(
    EtapaEquip(
        team = "OK Vizura",
        years = "2011-2015",
        logoRes = R.drawable.vizura
    ),
    EtapaEquip(
        team = "Eczacıbaşı Dynavit",
        years = "2015-2019",
        logoRes = R.drawable.eczacibasi
    ),
    EtapaEquip(
        team = "VakıfBank SK",
        years = "2019-2023",
        logoRes = R.drawable.vakifbank
    )
)

@Preview(name = "English", showBackground = true, locale = "en")
@Composable
fun PlayerCardBoskovicPreviewEn() {
    PlayerCardBoskovic()
}

@Preview(name = "Català", showBackground = true, locale = "ca")
@Composable
fun PlayerCardBoskovicPreviewCa() {
    PlayerCardBoskovic()
}

@Preview(name = "Español", showBackground = true, locale = "es")
@Composable
fun PlayerCardBoskovicPreviewEs() {
    PlayerCardBoskovic()
}

@Preview(name = "Français", showBackground = true, locale = "fr")
@Composable
fun PlayerCardBoskovicPreviewFr() {
    PlayerCardBoskovic()
}

@Preview(name = "Deutsch", showBackground = true, locale = "de")
@Composable
fun PlayerCardBoskovicPreviewDe() {
    PlayerCardBoskovic()
}

@Preview(name = "Italiano", showBackground = true, locale = "it")
@Composable
fun PlayerCardBoskovicPreviewIt() {
    PlayerCardBoskovic()
}

@Preview(showBackground = true)
@Composable
fun PlayerCardBoskovicPreview() {
    VolleyballTheme {
        PlayerCardBoskovic(modifier = Modifier.padding(16.dp))
    }
}