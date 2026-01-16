package com.example.volleyball.ui.components

import com.example.volleyball.EtapaEquip
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.volleyball.R

@Composable
fun HistorialEquips(llista: List<EtapaEquip>) {

    Column{
        Text(
            text = stringResource(R.string.teams_history),
            fontWeight = FontWeight.Bold
        )

        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
        )

        llista.forEach { etapa ->
            ItemEtapa(etapa)
        }
    }
}
@Composable
fun ItemEtapa(etapa: EtapaEquip) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = etapa.logoUrl,
            contentDescription = etapa.team,
            modifier = Modifier.height(28.dp),
            contentScale = ContentScale.Fit,
            placeholder = painterResource(R.drawable.placeholder),
            error = painterResource(R.drawable.placeholder),
            fallback = painterResource(R.drawable.placeholder)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = etapa.team,
                fontWeight = FontWeight.SemiBold
            )

            Text(text = etapa.years)
        }
    }
}