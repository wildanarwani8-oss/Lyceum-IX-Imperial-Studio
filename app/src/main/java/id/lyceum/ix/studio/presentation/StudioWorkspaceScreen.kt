package id.lyceum.ix.studio.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import id.lyceum.ix.platform.database.LyceumDatabase
import id.lyceum.ix.platform.database.entity.StudioProjectEntity
import id.lyceum.ix.studio.data.StudioProjectRepository
import id.lyceum.ix.studio.domain.StudioProjectRules
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.coroutines.launch

@Composable
fun StudioWorkspaceScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val repository = remember(context) {
        StudioProjectRepository(LyceumDatabase.getInstance(context).studioDao())
    }
    val projects by repository.observeProjects().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    var selectedProjectId by remember { mutableStateOf<String?>(null) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var createTitle by remember { mutableStateOf("") }
    var createDescription by remember { mutableStateOf("") }
    var renameProjectId by remember { mutableStateOf<String?>(null) }
    var renameTitle by remember { mutableStateOf("") }
    var pendingDeleteId by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val selectedProject = projects.firstOrNull { it.id == selectedProjectId }
    val renameProject = projects.firstOrNull { it.id == renameProjectId }
    val deleteProject = projects.firstOrNull { it.id == pendingDeleteId }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (selectedProject != null) {
            ProjectWorkspace(
                project = selectedProject,
                onBack = { selectedProjectId = null },
                onRename = {
                    renameProjectId = selectedProject.id
                    renameTitle = selectedProject.title
                },
                onDelete = { pendingDeleteId = selectedProject.id },
            )
        } else {
            Text(
                text = "FABER STUDIO",
                color = MaterialTheme.colorScheme.secondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.6.sp,
            )
            Text(
                text = "Ruang Karya Kreatif",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "Semua proyek kreatifmu tersimpan di perangkat ini.",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodyMedium,
            )
            Button(
                onClick = {
                    createTitle = ""
                    createDescription = ""
                    errorMessage = null
                    showCreateDialog = true
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("＋  Buat Proyek Baru")
            }
            if (errorMessage != null) {
                Text(
                    text = errorMessage.orEmpty(),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            if (projects.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("Belum ada proyek", fontWeight = FontWeight.Bold)
                        Text(
                            "Mulai dengan membuat proyek pertamamu. Naskah, karakter, storyboard, dan animasi akan dikembangkan di dalam ruang proyek ini.",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            } else {
                Text(
                    text = "PROYEK TERSIMPAN  •  " + projects.size,
                    color = MaterialTheme.colorScheme.secondary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.1.sp,
                )
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    items(projects, key = { it.id }) { project ->
                        ProjectCard(
                            project = project,
                            onOpen = { selectedProjectId = project.id },
                            onRename = {
                                renameProjectId = project.id
                                renameTitle = project.title
                            },
                            onDelete = { pendingDeleteId = project.id },
                        )
                    }
                }
            }
        }
    }

    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            title = { Text("Buat proyek baru") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = createTitle,
                        onValueChange = { createTitle = it },
                        label = { Text("Nama proyek") },
                        supportingText = { Text("Maksimal 60 karakter") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = createDescription,
                        onValueChange = { createDescription = it },
                        label = { Text("Deskripsi (opsional)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        "Jenis proyek: Animasi 2D",
                        color = MaterialTheme.colorScheme.secondary,
                        style = MaterialTheme.typography.labelMedium,
                    )
                    if (errorMessage != null) {
                        Text(errorMessage.orEmpty(), color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val normalized = StudioProjectRules.normalizedTitle(createTitle)
                        if (normalized == null) {
                            errorMessage = "Nama proyek wajib diisi (maksimal 60 karakter)."
                        } else {
                            scope.launch {
                                runCatching {
                                    repository.createProject(normalized, createDescription)
                                }.onSuccess { projectId ->
                                    showCreateDialog = false
                                    selectedProjectId = projectId
                                    errorMessage = null
                                }.onFailure {
                                    errorMessage = "Proyek belum dapat disimpan. Coba lagi."
                                }
                            }
                        }
                    },
                ) { Text("Buat") }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) { Text("Batal") }
            },
        )
    }

    if (renameProject != null) {
        AlertDialog(
            onDismissRequest = { renameProjectId = null },
            title = { Text("Ganti nama proyek") },
            text = {
                OutlinedTextField(
                    value = renameTitle,
                    onValueChange = { renameTitle = it },
                    label = { Text("Nama proyek") },
                    supportingText = { Text("Maksimal 60 karakter") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val normalized = StudioProjectRules.normalizedTitle(renameTitle)
                        if (normalized == null) {
                            errorMessage = "Nama proyek wajib diisi (maksimal 60 karakter)."
                        } else {
                            scope.launch {
                                runCatching {
                                    repository.renameProject(renameProject.id, normalized)
                                }.onSuccess {
                                    renameProjectId = null
                                    errorMessage = null
                                }.onFailure {
                                    errorMessage = "Nama proyek belum dapat diperbarui."
                                }
                            }
                        }
                    },
                ) { Text("Simpan") }
            },
            dismissButton = {
                TextButton(onClick = { renameProjectId = null }) { Text("Batal") }
            },
        )
    }

    if (deleteProject != null) {
        AlertDialog(
            onDismissRequest = { pendingDeleteId = null },
            title = { Text("Hapus proyek?") },
            text = {
                Text(
                    "Proyek "" + deleteProject.title + "" dan draf yang tersimpan di dalamnya akan dihapus dari perangkat ini.",
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        scope.launch {
                            runCatching {
                                repository.deleteProject(deleteProject.id)
                            }.onSuccess {
                                if (selectedProjectId == deleteProject.id) selectedProjectId = null
                                pendingDeleteId = null
                                errorMessage = null
                            }.onFailure {
                                errorMessage = "Proyek belum dapat dihapus. Coba lagi."
                            }
                        }
                    },
                ) { Text("Hapus", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteId = null }) { Text("Batal") }
            },
        )
    }
}

@Composable
private fun ProjectCard(
    project: StudioProjectEntity,
    onOpen: () -> Unit,
    onRename: () -> Unit,
    onDelete: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Text(project.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                text = if (project.description.isBlank()) "Proyek Animasi 2D" else project.description,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodySmall,
            )
            Text(
                text = "Diperbarui " + formatProjectDate(project.updatedAtEpochMillis),
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.labelSmall,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                TextButton(onClick = onOpen) { Text("Buka") }
                TextButton(onClick = onRename) { Text("Ganti nama") }
                TextButton(onClick = onDelete) {
                    Text("Hapus", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
private fun ProjectWorkspace(
    project: StudioProjectEntity,
    onBack: () -> Unit,
    onRename: () -> Unit,
    onDelete: () -> Unit,
) {
    TextButton(onClick = onBack) { Text("←  Semua Proyek") }
    Text(
        text = "RUANG PROYEK",
        color = MaterialTheme.colorScheme.secondary,
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.3.sp,
    )
    Text(
        text = project.title,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
    )
    Text(
        text = if (project.description.isBlank()) "Belum ada deskripsi." else project.description,
        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
    )
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("ANIMASI 2D", color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
            Text("Ruang kerja proyek siap.", fontWeight = FontWeight.SemiBold)
            Text(
                "Tahap berikutnya akan menambahkan Character Library, Story & Script, dan Scene / Storyboard ke ruang proyek ini.",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
    Spacer(Modifier.height(4.dp))
    OutlinedButton(onClick = onRename, modifier = Modifier.fillMaxWidth()) {
        Text("Ganti nama proyek")
    }
    TextButton(onClick = onDelete, modifier = Modifier.fillMaxWidth()) {
        Text("Hapus proyek", color = MaterialTheme.colorScheme.error)
    }
}

private fun formatProjectDate(epochMillis: Long): String {
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale("id", "ID"))
        .withZone(ZoneId.systemDefault())
    return formatter.format(Instant.ofEpochMilli(epochMillis))
}
