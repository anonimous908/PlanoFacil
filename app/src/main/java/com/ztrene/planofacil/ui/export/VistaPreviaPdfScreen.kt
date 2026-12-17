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
import androidx.compose.ui.res.stringResource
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

private val PdfViewOptions = listOf(
    R.string.pdf_view_customer,
    R.string.pdf_view_workshop
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VistaPreviaPdfScreen(
    modifier: Modifier = Modifier,
    projectTitle: String? = null,
    dimensionsSummary: String? = null,
    areaSummary: String? = null,
    specSummary: String? = null,
    onBack: () -> Unit = {},
    onShare: () -> Unit = {}
) {
    val title = projectTitle ?: stringResource(R.string.sample_project_title)
    val dimensions = dimensionsSummary ?: stringResource(R.string.sample_project_dimensions)
    val area = areaSummary ?: stringResource(R.string.sample_project_pdf_area)
    val spec = specSummary ?: stringResource(R.string.sample_project_pdf_spec)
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
                        Eyebrow(text = stringResource(R.string.pdf_export_eyebrow))
                        Text(stringResource(R.string.pdf_title), style = MaterialTheme.typography.titleLarge, color = colors.onBackground)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.pdf_back))
                    }
                },
                actions = {
                    IconButton(onClick = onShare) {
                        Icon(Icons.Default.Share, contentDescription = stringResource(R.string.pdf_share))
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
                            Eyebrow(text = stringResource(R.string.pdf_ready), color = colors.primary)
                            Text(stringResource(R.string.pdf_pages_meta), style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                        }
                        Button(
                            onClick = onShare,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                            shape = MaterialTheme.shapes.large,
                            colors = ButtonDefaults.buttonColors(containerColor = PlanoWhatsAppGreen, contentColor = Color.White)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.pdf_send_whatsapp))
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
                PdfViewOptions.forEachIndexed { index, labelRes ->
                    SegmentedButton(
                        selected = index == selectedView,
                        onClick = { selectedView = index },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = PdfViewOptions.size)
                    ) {
                        Text(stringResource(labelRes), maxLines = 1, softWrap = false)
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
                            Text(stringResource(R.string.pdf_company_initials), style = MaterialTheme.typography.labelSmall, color = colors.onPrimaryContainer)
                        }
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(stringResource(R.string.pdf_sample_company), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = colors.onSurface)
                        Text(stringResource(R.string.pdf_sample_contact), style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                    }
                    StatusPill(
                        text = stringResource(R.string.pdf_no_clashes),
                        containerColor = PlanoSuccessContainer,
                        contentColor = PlanoOnSuccessContainer,
                        icon = Icons.Default.Check
                    )
                }

                Hairline(modifier = Modifier.padding(vertical = 10.dp))

                Text(stringResource(R.string.pdf_planta_label, title.uppercase()), style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                Text(dimensions, style = MaterialTheme.typography.labelSmall, color = colors.onSurface)
                Spacer(modifier = Modifier.height(6.dp))
                Image(
                    painter = painterResource(id = R.drawable.preview_planta_2d),
                    contentDescription = stringResource(R.string.pdf_planta_image_description),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth().height(200.dp)
                )

                Hairline(modifier = Modifier.padding(vertical = 10.dp))

                Text(stringResource(R.string.pdf_alzado_label), style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
                Text(
                    text = stringResource(if (selectedView == 0) R.string.pdf_customer_caption else R.string.pdf_workshop_caption),
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                Image(
                    painter = painterResource(id = R.drawable.preview_alzado_2d),
                    contentDescription = stringResource(R.string.pdf_alzado_image_description),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))
                Surface(color = colors.surfaceContainerHigh, shape = MaterialTheme.shapes.extraSmall, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
                        Text(area, style = MaterialTheme.typography.labelSmall, color = colors.onSurface)
                        Text(spec, style = MaterialTheme.typography.labelSmall, color = colors.onSurfaceVariant)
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
