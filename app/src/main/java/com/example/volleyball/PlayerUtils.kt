package com.example.volleyball

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class EtapaEquip(
    val team: String,
    val years: String,
    val logoRes: Int
)

@Composable
fun Item_Etapa(etapa_equip: EtapaEquip) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Image(
            painter = painterResource(id = etapa_equip.logoRes),
            contentDescription = etapa_equip.team,
            modifier = Modifier.height(28.dp),
            contentScale = ContentScale.Fit
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = etapa_equip.team, fontWeight = FontWeight.SemiBold)
            Text(text = etapa_equip.years)
        }
    }
}