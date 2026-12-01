package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.MintSuccess
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonMagenta
import com.example.ui.theme.SunsetCoral
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ViceObsidian
import com.example.ui.theme.ViceOutline
import com.example.ui.theme.ViceSurfaceElevated

private val QuickPlayerNames = listOf("Lucia", "Jason", "ViceRunner", "LeonidaVI")

@Composable
fun PlayerEntryScreen(
    onEnterWithPlayerName: (String) -> Unit
) {
    var playerName by remember { mutableStateOf("") }
    var showEmptyError by remember { mutableStateOf(false) }

    val submitName = {
        val trimmed = playerName.trim()
        if (trimmed.isEmpty()) {
            showEmptyError = true
        } else {
            showEmptyError = false
            onEnterWithPlayerName(trimmed)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ViceObsidian)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_vice_hero_1796165993963),
            contentDescription = "Paisagem noturna neon de Vice Beach e Leonida",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .align(Alignment.TopCenter)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to ViceObsidian.copy(alpha = 0.25f),
                            0.28f to ViceObsidian.copy(alpha = 0.72f),
                            0.46f to ViceObsidian,
                            1.0f to ViceObsidian
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.Center),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = ViceObsidian.copy(alpha = 0.8f),
                border = BorderStroke(1.dp, NeonCyan.copy(alpha = 0.6f))
            ) {
                Text(
                    text = "LEONIDA • ACESSO DIRETO SEM CONTA",
                    style = MaterialTheme.typography.labelSmall,
                    color = NeonCyan,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(110.dp))

            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "GUIA GTA VI",
                        style = MaterialTheme.typography.displayLarge,
                        color = TextPrimary
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.45f)
                            .height(3.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(NeonMagenta, SunsetCoral, NeonCyan)
                                )
                            )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Missões com medalha de ouro, easter eggs, armas raras, cartas colecionáveis e mapa interativo de Leonida com rastreador de progresso em tempo real.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary
                    )
                }

                // Feature highlights
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        EntryFeatureMiniCard(
                            icon = Icons.Filled.Map,
                            title = "Mapa Interativo",
                            subtitle = "Zoom, filtros e pins",
                            accent = NeonCyan,
                            modifier = Modifier.weight(1f)
                        )
                        EntryFeatureMiniCard(
                            icon = Icons.Filled.Flag,
                            title = "Missões & Ouro",
                            subtitle = "Passo-a-passo tático",
                            accent = NeonMagenta,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        EntryFeatureMiniCard(
                            icon = Icons.Filled.AutoAwesome,
                            title = "Armas & Cartas",
                            subtitle = "Segredos de Leonida",
                            accent = SunsetCoral,
                            modifier = Modifier.weight(1f)
                        )
                        EntryFeatureMiniCard(
                            icon = Icons.Filled.Speed,
                            title = "Progresso Live",
                            subtitle = "Rastreador 100%",
                            accent = MintSuccess,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // Passwordless in-game player name input card
                Surface(
                    shape = MaterialTheme.shapes.large,
                    color = ViceSurfaceElevated,
                    border = BorderStroke(1.dp, NeonMagenta.copy(alpha = 0.45f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "ESCOLHE O TEU NOME NO JOGO",
                            style = MaterialTheme.typography.labelMedium,
                            color = NeonCyan
                        )

                        OutlinedTextField(
                            value = playerName,
                            onValueChange = {
                                if (it.length <= 40) {
                                    playerName = it
                                    showEmptyError = false
                                }
                            },
                            label = { Text("Nome do jogador (sem password)") },
                            placeholder = { Text("Ex: Lucia, Jason ou o teu nick", color = TextMuted) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Filled.Person,
                                    contentDescription = null,
                                    tint = NeonMagenta
                                )
                            },
                            isError = showEmptyError,
                            supportingText = if (showEmptyError) {
                                { Text("Escreve um nome para começar.") }
                            } else null,
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                            keyboardActions = KeyboardActions(onDone = { submitName() }),
                            shape = MaterialTheme.shapes.medium,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NeonMagenta,
                                unfocusedBorderColor = ViceOutline
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("player_name_input")
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            QuickPlayerNames.forEach { preset ->
                                SuggestionChip(
                                    onClick = {
                                        playerName = preset
                                        showEmptyError = false
                                    },
                                    label = {
                                        Text(
                                            text = preset,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        containerColor = ViceObsidian.copy(alpha = 0.7f),
                                        labelColor = TextSecondary
                                    ),
                                    border = BorderStroke(1.dp, ViceOutline)
                                )
                            }
                        }

                        Button(
                            onClick = submitName,
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NeonMagenta,
                                contentColor = TextPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("enter_app_button")
                        ) {
                            Text(
                                text = "Entrar em Leonida",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Text(
                    text = "Sem início de sessão nem palavras-passe. Todo o teu progresso fica guardado automaticamente neste dispositivo.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary.copy(alpha = 0.78f)
                )
            }
        }
    }
}

@Composable
private fun EntryFeatureMiniCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = ViceSurfaceElevated.copy(alpha = 0.9f),
        border = BorderStroke(1.dp, ViceOutline)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .background(accent.copy(alpha = 0.16f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}
