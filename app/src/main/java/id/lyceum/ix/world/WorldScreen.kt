package id.lyceum.ix.world

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.drawscope.DrawScope

private data class WorldPlace(
    val title: String,
    val description: String,
    val x: Float,
    val y: Float
)

private val places = listOf(
    WorldPlace("Istana Kekaisaran", "Pusat utama kompleks LYCEUM.", 0.50f, 0.28f),
    WorldPlace("Perpustakaan", "Ruang pengetahuan dan penelitian.", 0.25f, 0.48f),
    WorldPlace("Akademi", "Ruang belajar dan pengembangan ilmu.", 0.72f, 0.49f),
    WorldPlace("Taman Kekaisaran", "Ruang terbuka dan area istirahat.", 0.31f, 0.73f),
    WorldPlace("Studio Kreatif", "Ruang untuk merancang karya bermakna.", 0.73f, 0.76f)
)

@Composable
fun WorldScreen(modifier: Modifier = Modifier) {
    var selectedPlace by remember { mutableStateOf(places.first()) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("LIVING WORLD", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.5.sp, color = MaterialTheme.colorScheme.secondary)
                Text("Kompleks Kekaisaran", style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold)
            }
            AssistChip(onClick = { selectedPlace = places.first() }, label = { Text("Overview") })
        }

        Card(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFE7F0E7))
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(
                    modifier = Modifier.fillMaxSize().pointerInput(Unit) {
                        detectTapGestures { tap ->
                            val nx = tap.x / size.width
                            val ny = tap.y / size.height
                            selectedPlace = places.minBy { place ->
                                val dx = (nx - place.x) * 1.15f
                                val dy = ny - place.y
                                dx * dx + dy * dy
                            }
                        }
                    }
                ) {
                    drawCampus()
                }
                Text(
                    "LYCEUM  •  IMPERIAL CAMPUS",
                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 12.dp),
                    color = Color(0xFF243B63), fontSize = 10.sp, fontWeight = FontWeight.Black,
                    letterSpacing = 1.2.sp
                )
                Text(
                    "Ketuk bangunan untuk memilih lokasi",
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 12.dp),
                    color = Color(0xFF243B63), fontSize = 10.sp, fontWeight = FontWeight.SemiBold
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("LOKASI TERPILIH", fontSize = 10.sp, letterSpacing = 1.2.sp,
                    color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                Text(selectedPlace.title, style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold)
                Text(selectedPlace.description, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
            }
        }
        Text(
            "Kamera Overview aktif • Kamera Follow tersedia setelah karakter hadir",
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.58f),
            fontSize = 10.sp
        )
    }
}

private fun DrawScope.drawCampus() {
    val sx = size.width
    val sy = size.height
    fun p(x: Float, y: Float) = Offset(sx * x, sy * y)

    drawRect(Color(0xFFE7F0E7))
    // Isometric campus grounds and garden plots.
    drawIsoDiamond(p(0.50f, 0.52f), sx * 0.43f, sy * 0.34f, Color(0xFFB8D1AE))
    drawIsoDiamond(p(0.50f, 0.52f), sx * 0.35f, sy * 0.27f, Color(0xFFD6E3C5))
    drawIsoDiamond(p(0.50f, 0.55f), sx * 0.08f, sy * 0.06f, Color(0xFFE9D9B5))

    // Walkways.
    drawLine(Color(0xFFC7B58D), p(0.50f, 0.31f), p(0.50f, 0.83f), strokeWidth = sx * 0.025f)
    drawLine(Color(0xFFC7B58D), p(0.24f, 0.50f), p(0.76f, 0.50f), strokeWidth = sx * 0.022f)
    drawLine(Color(0xFFC7B58D), p(0.31f, 0.72f), p(0.69f, 0.72f), strokeWidth = sx * 0.018f)

    // Fountain.
    drawCircle(Color(0xFF9DBFC3), radius = sx * 0.045f, center = p(0.50f, 0.60f))
    drawCircle(Color(0xFFE8F3F1), radius = sx * 0.027f, center = p(0.50f, 0.60f))
    drawCircle(Color(0xFFC5A66A), radius = sx * 0.009f, center = p(0.50f, 0.60f))

    // Buildings arranged around the central courtyard.
    drawBuilding(p(0.50f, 0.28f), sx * 0.16f, sy * 0.16f, Color(0xFF536D91), true)
    drawBuilding(p(0.25f, 0.48f), sx * 0.13f, sy * 0.12f, Color(0xFF8C9DB4), false)
    drawBuilding(p(0.72f, 0.49f), sx * 0.14f, sy * 0.13f, Color(0xFFB18B5C), false)
    drawBuilding(p(0.73f, 0.76f), sx * 0.13f, sy * 0.12f, Color(0xFF718C83), false)

    // Garden trees and shrubs, deliberately spaced for a calm readable scene.
    listOf(
        0.13f to 0.36f, 0.16f to 0.68f, 0.40f to 0.84f,
        0.60f to 0.84f, 0.86f to 0.66f, 0.86f to 0.34f,
        0.34f to 0.20f, 0.67f to 0.20f
    ).forEach { (x, y) -> drawTree(p(x, y), sx * 0.025f) }

    // Small ornamental flags.
    drawLine(Color(0xFF6A4936), p(0.50f, 0.12f), p(0.50f, 0.22f), strokeWidth = sx * 0.004f)
    drawIsoDiamond(p(0.50f, 0.12f), sx * 0.018f, sy * 0.012f, Color(0xFFC5A66A))
}

private fun DrawScope.drawIsoDiamond(center: Offset, halfWidth: Float, halfHeight: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - halfHeight)
        lineTo(center.x + halfWidth, center.y)
        lineTo(center.x, center.y + halfHeight)
        lineTo(center.x - halfWidth, center.y)
        close()
    }
    drawPath(path, color)
}

private fun DrawScope.drawBuilding(
    ground: Offset,
    width: Float,
    height: Float,
    wall: Color,
    grand: Boolean
) {
    val depth = height * 0.46f
    // Side walls and roof form a compact isometric silhouette.
    val front = Path().apply {
        moveTo(ground.x - width, ground.y - depth)
        lineTo(ground.x, ground.y)
        lineTo(ground.x, ground.y - height)
        lineTo(ground.x - width, ground.y - height - depth)
        close()
    }
    val side = Path().apply {
        moveTo(ground.x, ground.y)
        lineTo(ground.x + width, ground.y - depth)
        lineTo(ground.x + width, ground.y - height - depth)
        lineTo(ground.x, ground.y - height)
        close()
    }
    val roof = Path().apply {
        moveTo(ground.x - width, ground.y - height - depth)
        lineTo(ground.x, ground.y - height)
        lineTo(ground.x + width, ground.y - height - depth)
        lineTo(ground.x, ground.y - height - depth * 2f)
        close()
    }
    drawPath(front, wall)
    drawPath(side, wall.copy(red = (wall.red * 0.78f).coerceIn(0f, 1f), green = (wall.green * 0.78f).coerceIn(0f, 1f), blue = (wall.blue * 0.78f).coerceIn(0f, 1f)))
    drawPath(roof, if (grand) Color(0xFF344B70) else Color(0xFF9A7651))
    drawLine(Color(0xFFE6D4AC), Offset(ground.x, ground.y - height), Offset(ground.x, ground.y - height * 0.28f), strokeWidth = width * 0.12f)
    if (grand) {
        drawRect(Color(0xFFE8D7B4), topLeft = Offset(ground.x - width * 0.12f, ground.y - height * 0.66f), size = Size(width * 0.24f, height * 0.36f))
        drawLine(Color(0xFFC5A66A), Offset(ground.x - width * 0.7f, ground.y - height * 0.8f), Offset(ground.x - width * 0.7f, ground.y - height * 0.2f), strokeWidth = width * 0.045f)
        drawLine(Color(0xFFC5A66A), Offset(ground.x + width * 0.7f, ground.y - height * 0.8f), Offset(ground.x + width * 0.7f, ground.y - height * 0.2f), strokeWidth = width * 0.045f)
    }
}

private fun DrawScope.drawTree(center: Offset, radius: Float) {
    drawOval(Color(0x553D513D), topLeft = Offset(center.x - radius, center.y + radius * 0.5f),
        size = Size(radius * 2.1f, radius * 0.65f))
    drawRect(Color(0xFF806447), topLeft = Offset(center.x - radius * 0.13f, center.y - radius * 0.1f),
        size = Size(radius * 0.26f, radius * 0.9f))
    drawCircle(Color(0xFF527B55), radius, Offset(center.x, center.y - radius * 0.35f))
    drawCircle(Color(0xFF73966A), radius * 0.68f, Offset(center.x - radius * 0.38f, center.y - radius * 0.55f))
}
