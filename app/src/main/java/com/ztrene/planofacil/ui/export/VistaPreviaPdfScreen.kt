package com.ztrene.planofacil.ui.export

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.Eyebrow
import com.ztrene.planofacil.ui.designsystem.component.Hairline
import com.ztrene.planofacil.ui.designsystem.component.PlanoCard
import com.ztrene.planofacil.ui.designsystem.component.StatusPill
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme
import com.ztrene.planofacil.ui.designsystem.theme.PlanoOnSuccessContainer
import com.ztrene.planofacil.ui.designsystem.theme.PlanoSuccessContainer
import com.ztrene.planofacil.ui.designsystem.theme.PlanoWhatsAppGreen

private val PdfViewOptions = listOf("Vista Cliente", "Vista Taller")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VistaPreviaPdfScreen(
    modifier: Modifier = Modifier,
    projectTitle: String = "Cocina Sra. López",
    dimensionsSummary: String = "320 × 240 cm · 7.68 m²",
    areaSummary: String = "Piso: 7.68 m² · Muros: 26.8 m²",
    specSummary: String = "Melamina 18 mm · 6 módulos",
    onBack: () -> Unit = {},
    onShare: () -> Unit = {}
) {
    var selectedView by rememberSaveable { mutableIntStateOf(0) }
    val colors = MaterialTheme.colorScheme

    Scaffold(
        modifier = modifier,
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colors.background),
                title = {
                    Column {
                        Eyebrow(text = "Exportar")
                        Text("Vista previa PDF", style = MaterialTheme.typography.titleLarge, color = colors.onBackground)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    IconButton(onClick = onShare) {
                        Icon(Icons.Default.Share, contentDescription = "Compartir")
                    }
                }
            )
        },
        bottomBar = {
            Surface(color = colors.surface) {
                Column {
                    Hairline()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Eyebrow(text = "PDF listo", color = colors.primary)
                            Text("A4 · 2 páginas", style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                        }
                        Button(
                            onClick = onShare,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                            shape = MaterialTheme.shapes.large,
                            colors = ButtonDefaults.buttonColors(containerColor = PlanoWhatsAppGreen, contentColor = Color.White)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Enviar PDF por WhatsApp")
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                PdfViewOptions.forEachIndexed { index, label ->
                    SegmentedButton(
                        selected = index == selectedView,
                        onClick = { selectedView = index },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = PdfViewOptions.size)
                    ) {
                        Text(label, maxLines = 1, softWrap = false)
                    }
                }
            }

            PlanoCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = colors.primaryContainer,
                        shape = MaterialTheme.shapes.extraSmall,
                        border = BorderStroke(1.dp, colors.primary.copy(alpha = 0.2f)),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("CM", style = MaterialTheme.typography.labelSmall, color = colors.onPrimaryContainer)
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("CARPINTERÍA MODERNA", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = colors.onSurface)
                        Text("Tel. 55 1234 5678 · Plano #042", style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                    }
                    StatusPill(
                        text = "Sin choques",
                        containerColor = PlanoSuccessContainer,
                        contentColor = PlanoOnSuccessContainer,
                        icon = Icons.Default.Check
                    )
                }

                Hairline(modifier = Modifier.padding(vertical = 10.dp))

                Text("PLANTA 2D · ${projectTitle.uppercase()}", style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                Text(dimensionsSummary, style = MaterialTheme.typography.labelSmall, color = colors.onSurface)
                Spacer(modifier = Modifier.height(6.dp))
                Image(
                    painter = painterResource(id = R.drawable.preview_planta_2d),
                    contentDescription = "Lámina de Planta 2D en PDF",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth().height(200.dp)
                )

                Hairline(modifier = Modifier.padding(vertical = 10.dp))

                Text("ALZADO FRONTAL 2D", style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                Text(
                    text = if (selectedView == 0) "Vista limpia para cliente" else "Vista técnica de taller con cotas",
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                Image(
                    painter = painterResource(id = R.drawable.preview_alzado_2d),
                    contentDescription = "Lámina de Alzado 2D en PDF",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))
                Surface(color = colors.surfaceContainerHigh, shape = MaterialTheme.shapes.extraSmall, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                        Text(areaSummary, style = MaterialTheme.typography.labelSmall, color = colors.onSurface)
                        Text(specSummary, style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=915dp,dpi=420")
@Composable
private fun VistaPreviaPdfPreview() {
    PlanoFacilTheme { VistaPreviaPdfScreen() }
}
