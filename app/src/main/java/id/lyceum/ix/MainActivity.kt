package id.lyceum.ix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import id.lyceum.ix.platform.api.PlatformResult
import id.lyceum.ix.platform.storage.DataStoreKeyValueStore
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme

private val ImperialBlue = Color(0xFF243B63)
private val PaleBlue = Color(0xFFF3F6FC)
private val Gold = Color(0xFFC5A66A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LiaApp() }
    }
}

private enum class LiaSection(val label: String) {
    Dashboard("Beranda"),
    Akademi("Akademi"),
    Studio("Studio"),
    Pengaturan("Setelan")
}

@Composable
private fun LiaApp() {
    val context = LocalContext.current
    val storage = remember(context) { DataStoreKeyValueStore(context) }
    var darkMode by remember { mutableStateOf(false) }
    var themeLoaded by remember { mutableStateOf(false) }
    var selectedSection by remember { mutableIntStateOf(0) }

    LaunchedEffect(storage) {
        when (val result = storage.read("ui", "dark_mode")) {
            is PlatformResult.Success -> darkMode = result.value == "true"
            is PlatformResult.Failure -> Unit
        }
        themeLoaded = true
    }

    LaunchedEffect(storage, darkMode, themeLoaded) {
        if (themeLoaded) {
            storage.write("ui", "dark_mode", darkMode.toString())
        }
    }

    val colors = if (darkMode) {
        darkColorScheme(
            primary = Color(0xFF9DB9E8),
            secondary = Gold,
            background = Color(0xFF101827),
            surface = Color(0xFF19263A),
            onPrimary = Color(0xFF10213B),
            onBackground = Color(0xFFEAF0FA),
            onSurface = Color(0xFFEAF0FA)
        )
    } else {
        lightColorScheme(
            primary = ImperialBlue,
            secondary = Gold,
            background = PaleBlue,
            surface = Color.White,
            onPrimary = Color.White,
            onBackground = Color(0xFF1C2A40),
            onSurface = Color(0xFF1C2A40)
        )
    }

    MaterialTheme(colorScheme = colors) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                topBar = {
                    LiaTopBar(
                        darkMode = darkMode,
                        onToggleTheme = { darkMode = !darkMode }
                    )
                },
                bottomBar = {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        LiaSection.entries.forEachIndexed { index, section ->
                            val icon = when (section) {
                                LiaSection.Dashboard -> Icons.Default.Dashboard
                                LiaSection.Akademi -> Icons.Default.AccountBalance
                                LiaSection.Studio -> Icons.Default.AutoAwesome
                                LiaSection.Pengaturan -> Icons.Default.Settings
                            }
                            NavigationBarItem(
                                selected = selectedSection == index,
                                onClick = { selectedSection = index },
                                icon = { Icon(icon, contentDescription = section.label) },
                                label = { Text(section.label, fontSize = 10.sp) }
                            )
                        }
                    }
                }
            ) { padding ->
                when (LiaSection.entries[selectedSection]) {
                    LiaSection.Dashboard -> DashboardContent(padding)
                    LiaSection.Akademi -> SectionPlaceholder(
                        padding, "Akademi", "Ruang belajar dan pengembangan pengetahuan."
                    )
                    LiaSection.Studio -> SectionPlaceholder(
                        padding, "Studio Kreatif", "Ruang untuk merancang karya yang bermakna."
                    )
                    LiaSection.Pengaturan -> SettingsContent(
                        padding, darkMode, onToggleTheme = { darkMode = !darkMode }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LiaTopBar(darkMode: Boolean, onToggleTheme: () -> Unit) {
    TopAppBar(
        title = {
            Column {
                Text(
                    "LYCEUM | IX",
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.4.sp
                )
                Text(
                    "FABER LUDENS RENAISSANCE",
                    fontSize = 9.sp,
                    letterSpacing = 1.8.sp,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        },
        actions = {
            IconButton(onClick = onToggleTheme) {
                Text(if (darkMode) "☀️" else "🌙", fontSize = 18.sp)
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}

@Composable
private fun DashboardContent(padding: PaddingValues) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(
                    "Salam, selamat datang.",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Pusat kendali dan ruang berkarya LYCEUM.",
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.68f)
                )
            }
        }
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = ImperialBlue)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(Color.White.copy(alpha = 0.14f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("IX", color = Color.White, fontWeight = FontWeight.Black)
                        }
                        Spacer(Modifier.size(12.dp))
                        Column {
                            Text("AINUN CORE", color = Color.White, fontWeight = FontWeight.Bold)
                            Text("Pusat kecerdasan LYCEUM", color = Color.White.copy(alpha = 0.72f), fontSize = 12.sp)
                        }
                    }
                    Text(
                        "Kami tidak sekadar menciptakan.\nKami merancang karya yang bermakna.",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Fondasi aplikasi LIA • Versi 0.1.0",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 11.sp
                    )
                }
            }
        }
        item {
            Text("Ruang utama", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FeatureCard(
                    modifier = Modifier.weight(1f),
                    symbol = "🏛️",
                    title = "Akademi",
                    subtitle = "Belajar & pengetahuan"
                )
                FeatureCard(
                    modifier = Modifier.weight(1f),
                    symbol = "🎨",
                    title = "Studio",
                    subtitle = "Karya & kreativitas"
                )
            }
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Status fondasi", fontWeight = FontWeight.Bold)
                    Text(
                        "Antarmuka awal telah disiapkan. Fitur akun, sinkronisasi, dan simulasi dunia akan dirancang pada tahap berikutnya.",
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(
    modifier: Modifier = Modifier,
    symbol: String,
    title: String,
    subtitle: String
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(symbol, fontSize = 26.sp)
            Text(title, fontWeight = FontWeight.Bold)
            Text(
                subtitle,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
            )
        }
    }
}

@Composable
private fun SectionPlaceholder(padding: PaddingValues, title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("✦", color = MaterialTheme.colorScheme.secondary, fontSize = 34.sp)
        Spacer(Modifier.height(12.dp))
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            description,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
        Spacer(Modifier.height(8.dp))
        Text("Fondasi modul — pengembangan berikutnya", fontSize = 12.sp)
    }
}

@Composable
private fun SettingsContent(
    padding: PaddingValues,
    darkMode: Boolean,
    onToggleTheme: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Pengaturan", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(18.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Tema tampilan", fontWeight = FontWeight.Bold)
                    Text(if (darkMode) "Mode gelap" else "Mode terang", fontSize = 12.sp)
                }
                androidx.compose.material3.Switch(
                    checked = darkMode,
                    onCheckedChange = { onToggleTheme() }
                )
            }
        }
        Text(
            "LYCEUM | IX FABER LUDENS Renaissance\nVersi fondasi 0.1.0",
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f)
        )
    }
}
