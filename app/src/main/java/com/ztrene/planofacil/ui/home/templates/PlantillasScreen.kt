package com.ztrene.planofacil.ui.home.templates

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

@Immutable
private data class PlantillaItem(
    val id: String,
    val tituloRes: Int,
    val subtituloRes: Int,
    val medidasBadgeRes: Int,
    val categoriaRes: Int
)

private val TemplateCategories = listOf(
    R.string.template_category_all,
    R.string.template_category_kitchens,
    R.string.template_category_bedrooms,
    R.string.template_category_closets,
    R.string.template_category_bathrooms,
    R.string.template_category_houses
)

private val DefaultTemplates = listOf(
    PlantillaItem(
        "cocina_l",
        R.string.template_cocina_l_title,
        R.string.template_cocina_l_subtitle,
        R.string.template_cocina_l_badge,
        R.string.template_category_kitchens
    ),
    PlantillaItem(
        "recamara",
        R.string.template_recamara_title,
        R.string.template_recamara_subtitle,
        R.string.template_recamara_badge,
        R.string.template_category_bedrooms
    ),
    PlantillaItem(
        "closet",
        R.string.template_closet_title,
        R.string.template_closet_subtitle,
        R.string.template_closet_badge,
        R.string.template_category_closets
    ),
    PlantillaItem(
        "bano",
        R.string.template_bano_title,
        R.string.template_bano_subtitle,
        R.string.template_bano_badge,
        R.string.template_category_bathrooms
    ),
    PlantillaItem(
        "cocina_lineal",
        R.string.template_cocina_lineal_title,
        R.string.template_cocina_lineal_subtitle,
        R.string.template_cocina_lineal_badge,
        R.string.template_category_kitchens
    ),
    PlantillaItem(
        "casa_2_pisos",
        R.string.template_casa_2_pisos_title,
        R.string.template_casa_2_pisos_subtitle,
        R.string.template_casa_2_pisos_badge,
        R.string.template_category_houses
    )
)

@Composable
fun PlantillasScreen(
    modifier: Modifier = Modifier,
    onSelectTemplate: () -> Unit = {},
    onNewPlan: () -> Unit = onSelectTemplate,
    onOpenPlanes: () -> Unit = {},
    onSelectHomeTab: (Int) -> Unit = {},
    showBottomBar: Boolean = true
) {
    val newPlanDescription = stringResource(R.string.templates_new_blank_description)
    var selectedCategory by rememberSaveable { mutableIntStateOf(R.string.template_category_all) }

    val filtered = remember(selectedCategory) {
        if (selectedCategory == R.string.template_category_all) DefaultTemplates
        else DefaultTemplates.filter { it.categoriaRes == selectedCategory }
    }

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        contentWindowInsets = if (showBottomBar) {
            ScaffoldDefaults.contentWindowInsets
        } else {
            WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
        },
        bottomBar = {
            if (showBottomBar) {
                HomeBottomBar(selectedTab = 1, onSelectTab = onSelectHomeTab)
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNewPlan,
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.semantics { contentDescription = newPlanDescription }
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.templates_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .weight(1f)
                            .semantics { heading() }
                    )
                    TextButton(onClick = onOpenPlanes) {
                        Text(stringResource(R.string.templates_plans))
                    }
                }
            }

            item(key = "categories") {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(TemplateCategories, key = { it }) { category ->
                        val selected = selectedCategory == category
                        FilterChip(
                            selected = selected,
                            onClick = { selectedCategory = category },
                            label = { Text(stringResource(category)) },
                            leadingIcon = if (selected) {
                                {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        modifier = Modifier.size(FilterChipDefaults.IconSize)
                                    )
                                }
                            } else null
                        )
                    }
                }
            }

            item(key = "templates_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (selectedCategory == R.string.template_category_all) stringResource(R.string.templates_recommended) else stringResource(selectedCategory),
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .semantics { heading() }
                    )
                    if (selectedCategory != R.string.template_category_all) {
                        TextButton(onClick = { selectedCategory = R.string.template_category_all }) {
                            Text(stringResource(R.string.templates_see_all))
                        }
                    }
                }
            }

            items(filtered, key = { it.id }) { item ->
                TemplateCard(
                    item = item,
                    onClick = onSelectTemplate,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun TemplateCard(
    item: PlantillaItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedCard(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(152.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.preview_planta_2d),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.85f),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = stringResource(item.medidasBadgeRes),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.inverseOnSurface,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(item.tituloRes),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = stringResource(item.categoriaRes),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(item.subtituloRes),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PlantillasPreview() {
    PlanoFacilTheme { PlantillasScreen() }
}
