package com.ztrene.planofacil.ui.editor.catalog

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.Eyebrow
import com.ztrene.planofacil.ui.designsystem.component.PlanoCard
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

@Immutable
private data class ModuloCatalogoItem(
    val nombreRes: Int,
    val medidaRes: Int,
    val categoriaRes: Int,
    val icon: ImageVector
)

private val CatalogCategories = listOf(
    R.string.catalog_category_all,
    R.string.catalog_category_kitchen,
    R.string.catalog_category_construction,
    R.string.catalog_category_bedroom,
    R.string.catalog_category_bathroom,
    R.string.catalog_category_free
)

private val CatalogModules = listOf(
    ModuloCatalogoItem(
        R.string.catalog_module_refrigerador_name,
        R.string.catalog_module_refrigerador_measure,
        R.string.catalog_category_kitchen,
        Icons.Default.Home
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_tarja_name,
        R.string.catalog_module_tarja_measure,
        R.string.catalog_category_kitchen,
        Icons.Default.Home
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_estufa_name,
        R.string.catalog_module_estufa_measure,
        R.string.catalog_category_kitchen,
        Icons.Default.Home
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_cajonera_name,
        R.string.catalog_module_cajonera_measure,
        R.string.catalog_category_kitchen,
        Icons.Default.Home
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_puerta_name,
        R.string.catalog_module_puerta_measure,
        R.string.catalog_category_construction,
        Icons.Default.Build
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_cama_name,
        R.string.catalog_module_cama_measure,
        R.string.catalog_category_bedroom,
        Icons.Default.Star
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_inodoro_name,
        R.string.catalog_module_inodoro_measure,
        R.string.catalog_category_bathroom,
        Icons.Default.Place
    ),
    ModuloCatalogoItem(
        R.string.catalog_module_caja_name,
        R.string.catalog_module_caja_measure,
        R.string.catalog_category_free,
        Icons.Default.AddCircle
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoModulosScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {},
    onSelectModule: () -> Unit = {}
) {
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current
    var selectedCategory by rememberSaveable { mutableIntStateOf(R.string.catalog_category_all) }
    var query by rememberSaveable { mutableStateOf("") }

    val filtered = CatalogModules.filter { item ->
        (selectedCategory == R.string.catalog_category_all || item.categoriaRes == selectedCategory) &&
            (query.isBlank() || context.getString(item.nombreRes).contains(query, ignoreCase = true))
    }

    Scaffold(
        modifier = modifier,
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = colors.background),
                title = {
                    Column {
                        Eyebrow(text = stringResource(R.string.catalog_eyebrow), color = colors.onSurfaceVariant)
                        Text(stringResource(R.string.catalog_title), style = MaterialTheme.typography.titleLarge, color = colors.onBackground)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.catalog_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text(stringResource(R.string.catalog_search_hint)) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                shape = MaterialTheme.shapes.large,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 8.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CatalogCategories.forEach { cat ->
                    val selected = cat == selectedCategory
                    FilterChip(
                        selected = selected,
                        onClick = { selectedCategory = cat },
                        label = { Text(stringResource(cat)) },
                        shape = MaterialTheme.shapes.small,
                        leadingIcon = if (selected) {
                            { Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) }
                        } else null
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (filtered.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxWidth().weight(1f).padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(stringResource(R.string.catalog_empty_title), style = MaterialTheme.typography.titleLarge, color = colors.onSurface)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = stringResource(R.string.catalog_empty_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 160.dp),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filtered, key = { it.nombreRes }) { item ->
                        ModuloCard(item = item, onClick = onSelectModule)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModuloCard(item: ModuloCatalogoItem, onClick: () -> Unit) {
    val muted = MaterialTheme.colorScheme.onSurfaceVariant
    PlanoCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 14.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Surface(
                color = MaterialTheme.colorScheme.primaryFixed,
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(item.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Eyebrow(text = stringResource(item.categoriaRes), color = muted, style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(item.nombreRes),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = stringResource(item.medidaRes),
                style = MaterialTheme.typography.labelSmall,
                color = muted,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=411dp,height=915dp,dpi=420")
@Composable
private fun CatalogoModulosPreview() {
    PlanoFacilTheme { CatalogoModulosScreen() }
}
