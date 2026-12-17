package com.ztrene.planofacil.ui.home.projects

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScaffoldDefaults
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ztrene.planofacil.R
import com.ztrene.planofacil.ui.designsystem.component.HomeBottomBar
import com.ztrene.planofacil.ui.designsystem.theme.PlanoFacilTheme

@Immutable
data class ProyectoPreviewItem(
    val id: String,
    val nombre: String,
    val medidas: String,
    val area: String,
    val actualizado: String
)

val PreviewProjectsSample: List<ProyectoPreviewItem> = listOf(
    ProyectoPreviewItem("cocina", "Cocina Sra. López", "320 × 240 cm", "7.68 m²", "Hoy"),
    ProyectoPreviewItem("recamara", "Recámara principal", "360 × 300 cm", "10.8 m²", "Ayer"),
    ProyectoPreviewItem("casa2", "Casa de 2 pisos", "800 × 650 cm", "104 m²", "10 dic"),
    ProyectoPreviewItem("bano", "Baño visitas", "210 × 150 cm", "3.15 m²", "8 dic"),
    ProyectoPreviewItem("estudio", "Estudio en casa", "340 × 280 cm", "9.52 m²", "5 dic")
)

@Composable
fun MisProyectosScreen(
    modifier: Modifier = Modifier,
    projects: List<ProyectoPreviewItem> = PreviewProjectsSample,
    onOpenProject: (ProyectoPreviewItem) -> Unit = {},
    onDuplicateProject: (ProyectoPreviewItem) -> Unit = {},
    onDeleteProject: (ProyectoPreviewItem) -> Unit = {},
    onNewPlan: () -> Unit = {},
    onSelectHomeTab: (Int) -> Unit = {},
    initialGridMode: Boolean = true,
    showBottomBar: Boolean = true
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var isGridMode by rememberSaveable { mutableStateOf(initialGridMode) }

    val trimmedQuery = searchQuery.trim()
    val filtered = remember(projects, trimmedQuery) {
        if (trimmedQuery.isEmpty()) projects
        else projects.filter {
            it.nombre.contains(trimmedQuery, ignoreCase = true) ||
                it.medidas.contains(trimmedQuery, ignoreCase = true)
        }
    }
    val recentProject = if (trimmedQuery.isEmpty()) filtered.firstOrNull() else null
    val listItems = if (isGridMode && recentProject != null) filtered.drop(1) else filtered

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        contentWindowInsets = if (showBottomBar) {
            ScaffoldDefaults.contentWindowInsets
        } else {
            WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
        },
        bottomBar = {
            if (showBottomBar) HomeBottomBar(selectedTab = 0, onSelectTab = onSelectHomeTab)
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onNewPlan,
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Nuevo plano") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Proyectos",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).semantics { heading() }
                    )
                    SingleChoiceSegmentedButtonRow {
                        SegmentedButton(
                            selected = isGridMode,
                            onClick = { isGridMode = true },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            icon = {}
                        ) { Text("Cuadrícula", maxLines = 1) }
                        SegmentedButton(
                            selected = !isGridMode,
                            onClick = { isGridMode = false },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            icon = {}
                        ) { Text("Lista", maxLines = 1) }
                    }
                }
            }

            item(key = "search_bar") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = CircleShape,
                    placeholder = { Text("Buscar proyecto...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = if (searchQuery.isNotEmpty()) {
                        {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Limpiar búsqueda")
                            }
                        }
                    } else null,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    )
                )
            }

            when {
                projects.isEmpty() -> item(key = "empty_projects") {
                    ProyectosEmptyState(onNewPlan = onNewPlan, onSeeTemplates = { onSelectHomeTab(1) })
                }

                filtered.isEmpty() -> item(key = "empty_search") {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp, horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Sin resultados para \"$trimmedQuery\"", style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Prueba con otro nombre o borra la búsqueda.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = { searchQuery = "" }) { Text("Limpiar búsqueda") }
                    }
                }

                else -> {
                    if (isGridMode && recentProject != null) {
                        item(key = "recent_header") { SectionHeading("Reciente") }
                        item(key = "recent_card") {
                            ProjectCard(
                                item = recentProject,
                                subtitle = "${recentProject.medidas} · ${recentProject.actualizado}",
                                isFeatured = true,
                                onOpen = { onOpenProject(recentProject) },
                                onDuplicate = { onDuplicateProject(recentProject) },
                                onDelete = { onDeleteProject(recentProject) }
                            )
                        }
                    }

                    if (listItems.isNotEmpty()) {
                        item(key = "all_header") {
                            SectionHeading(if (trimmedQuery.isNotEmpty()) "Resultados" else "Todos los planos")
                        }

                        if (isGridMode) {
                            items(listItems.chunked(2), key = { row -> row.joinToString("_") { it.id } }) { pair ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    pair.forEach { project ->
                                        ProjectCard(
                                            item = project,
                                            subtitle = "${project.area} · ${project.actualizado}",
                                            isFeatured = false,
                                            onOpen = { onOpenProject(project) },
                                            onDuplicate = { onDuplicateProject(project) },
                                            onDelete = { onDeleteProject(project) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        } else {
                            items(listItems, key = { it.id }) { proyecto ->
                                ProjectListRow(
                                    item = proyecto,
                                    onOpen = { onOpenProject(proyecto) },
                                    onDuplicate = { onDuplicateProject(proyecto) },
                                    onDelete = { onDeleteProject(proyecto) }
                                )
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeading(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.semantics { heading() }
    )
}

@Composable
private fun ProjectCard(
    item: ProyectoPreviewItem,
    subtitle: String,
    isFeatured: Boolean,
    onOpen: () -> Unit,
    onDuplicate: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedCard(
        onClick = onOpen,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Image(
            painter = painterResource(R.drawable.preview_planta_2d),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .then(if (isFeatured) Modifier.height(156.dp) else Modifier.aspectRatio(1.15f))
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 12.dp, end = 4.dp, top = 8.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(item.nombre, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            ProjectOptionsButton(item.nombre, onOpen, onDuplicate, onDelete)
        }
    }
}

@Composable
private fun ProjectListRow(
    item: ProyectoPreviewItem,
    onOpen: () -> Unit,
    onDuplicate: () -> Unit,
    onDelete: () -> Unit
) {
    ListItem(
        modifier = Modifier.clickable(onClick = onOpen),
        leadingContent = {
            Image(
                painter = painterResource(R.drawable.preview_planta_2d),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(56.dp).clip(MaterialTheme.shapes.small)
            )
        },
        headlineContent = {
            Text(item.nombre, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
        },
        supportingContent = {
            Text(
                text = "${item.medidas} · ${item.area} · ${item.actualizado}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        trailingContent = { ProjectOptionsButton(item.nombre, onOpen, onDuplicate, onDelete) }
    )
}

@Composable
private fun ProjectOptionsButton(
    projectName: String,
    onOpen: () -> Unit,
    onDuplicate: () -> Unit,
    onDelete: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Opciones de $projectName",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(text = { Text("Abrir plano") }, onClick = { expanded = false; onOpen() })
            DropdownMenuItem(text = { Text("Duplicar") }, onClick = { expanded = false; onDuplicate() })
            DropdownMenuItem(
                text = { Text("Eliminar", color = MaterialTheme.colorScheme.error) },
                onClick = { expanded = false; onDelete() }
            )
        }
    }
}

@Composable
private fun ProyectosEmptyState(
    onNewPlan: () -> Unit,
    onSeeTemplates: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 48.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = CircleShape, modifier = Modifier.size(64.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Create, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Aún no hay planos", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Crea tu primer plano o empieza desde una plantilla.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = onNewPlan) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Nuevo plano")
        }
        TextButton(onClick = onSeeTemplates) { Text("Ver plantillas") }
    }
}

@Preview(name = "Proyectos Cuadrícula", showBackground = true, showSystemUi = true)
@Composable
private fun MisProyectosCuadriculaPreview() {
    PlanoFacilTheme { MisProyectosScreen(initialGridMode = true) }
}

@Preview(name = "Proyectos Lista", showBackground = true, showSystemUi = true)
@Composable
private fun MisProyectosListaPreview() {
    PlanoFacilTheme { MisProyectosScreen(initialGridMode = false) }
}
