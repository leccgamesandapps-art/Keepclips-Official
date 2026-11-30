package app.keepclip.official

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = androidx.compose.ui.graphics.Color(0xFF0F0D0B),
                    secondary = androidx.compose.ui.graphics.Color(0xFFFF4D1A),
                    background = androidx.compose.ui.graphics.Color(0xFFF4EFE6),
                    surface = androidx.compose.ui.graphics.Color(0xFFFFFDF9),
                )
            ) {
                KeepclipApp()
            }
        }
    }
}

data class SavedItem(
    val id: String,
    val caption: String,
    val author: String,
    val kind: String,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KeepclipApp() {
    var tab by remember { mutableIntStateOf(0) }
    var link by remember { mutableStateOf("") }
    var saved by remember {
        mutableStateOf(
            listOf(
                SavedItem("1", "Demo save — replace with real TikTok media", "@keepclip", "video"),
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Keepclip", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = tab == 0,
                    onClick = { tab = 0 },
                    icon = { Text("⌂") },
                    label = { Text("Home") },
                )
                NavigationBarItem(
                    selected = tab == 1,
                    onClick = { tab = 1 },
                    icon = { Text("🔗") },
                    label = { Text("Link") },
                )
                NavigationBarItem(
                    selected = tab == 2,
                    onClick = { tab = 2 },
                    icon = { Text("▣") },
                    label = { Text("Saved") },
                )
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                0 -> HomePane(savedCount = saved.size)
                1 -> LinkPane(
                    link = link,
                    onLinkChange = { link = it },
                    onSave = {
                        if (link.isNotBlank()) {
                            saved = listOf(
                                SavedItem(
                                    id = System.currentTimeMillis().toString(),
                                    caption = "Saved from link",
                                    author = "@pending",
                                    kind = "video",
                                )
                            ) + saved
                            link = ""
                            tab = 2
                        }
                    },
                )
                else -> SavedPane(items = saved)
            }
        }
    }
}

@Composable
fun HomePane(savedCount: Int) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Private TikTok archive", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text(
            "Paste a TikTok link on the Link tab. Saves stay on this device in V2 demo mode until cloud is wired.",
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
        )
        ElevatedCard(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Your cloud", fontWeight = FontWeight.SemiBold)
                Text("$savedCount item(s) saved", fontSize = 22.sp)
            }
        }
    }
}

@Composable
fun LinkPane(link: String, onLinkChange: (String) -> Unit, onSave: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Save a TikTok", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = link,
            onValueChange = onLinkChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("TikTok URL") },
            singleLine = true,
            placeholder = { Text("https://vt.tiktok.com/…") },
        )
        Button(
            onClick = onSave,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            enabled = link.isNotBlank(),
        ) {
            Text("Save to library")
        }
    }
}

@Composable
fun SavedPane(items: List<SavedItem>) {
    if (items.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No saves yet")
        }
        return
    }
    LazyColumn(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        items(items, key = { it.id }) { item ->
            ElevatedCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text(item.caption, fontWeight = FontWeight.SemiBold)
                    Text("${item.author} · ${item.kind}", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
            }
        }
    }
}
