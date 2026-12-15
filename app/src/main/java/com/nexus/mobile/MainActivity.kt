package com.nexus.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF080A12)
private val Panel = Color(0xFF121626)
private val Purple = Color(0xFF9B6CFF)
private val Cyan = Color(0xFF42D9F5)
private val Muted = Color(0xFF8992AA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("nexus_settings", MODE_PRIVATE)
        setContent {
            var tab by remember { mutableStateOf("ESP") }
            var esp by remember { mutableStateOf(prefs.getBoolean("esp", true)) }
            var boxes by remember { mutableStateOf(prefs.getBoolean("boxes", true)) }
            var lines by remember { mutableStateOf(prefs.getBoolean("lines", false)) }
            var aim by remember { mutableStateOf(prefs.getBoolean("aim", true)) }
            var smooth by remember { mutableFloatStateOf(prefs.getFloat("smooth", 35f)) }

            MaterialTheme(colorScheme = darkColorScheme(
                background = Bg, surface = Panel, primary = Purple,
                secondary = Cyan, onBackground = Color.White, onSurface = Color.White
            )) {
                Column(
                    Modifier.fillMaxSize().background(Bg)
                        .verticalScroll(rememberScrollState()).padding(20.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("NEXUS", fontSize = 29.sp, fontWeight = FontWeight.Black,
                                color = Color.White, letterSpacing = 3.sp)
                            Text("MOBILE  •  ANDROID", color = Cyan, fontSize = 10.sp, letterSpacing = 2.sp)
                        }
                        Box(Modifier.background(Color(0xFF19233A), RoundedCornerShape(20.dp)).padding(horizontal = 12.dp, vertical = 7.dp)) {
                            Text("DEMO BUILD", color = Cyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(22.dp))
                    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(5.dp)) {
                        listOf("ESP", "AIM", "SETTINGS").forEach { item ->
                            Box(Modifier.weight(1f).background(if (tab == item) Purple.copy(alpha = .22f) else Color.Transparent, RoundedCornerShape(12.dp))
                                .padding(vertical = 12.dp), contentAlignment = Alignment.Center) {
                                TextButton(onClick = { tab = item }, contentPadding = PaddingValues(0.dp)) {
                                    Text(item, color = if (tab == item) Color.White else Muted, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    when (tab) {
                        "ESP" -> {
                            SectionTitle("VISUAL OVERLAY", "Тестовая сцена — не подключается к игре")
                            DemoScene(esp, boxes, lines)
                            Spacer(Modifier.height(14.dp))
                            ToggleRow("ESP Preview", "Показать тестовую визуализацию", esp) {
                                esp = it; prefs.edit().putBoolean("esp", it).apply()
                            }
                            ToggleRow("Box Overlay", "Рамки вокруг учебных объектов", boxes) {
                                boxes = it; prefs.edit().putBoolean("boxes", it).apply()
                            }
                            ToggleRow("Direction Lines", "Линии внутри демонстрационной сцены", lines) {
                                lines = it; prefs.edit().putBoolean("lines", it).apply()
                            }
                        }
                        "AIM" -> {
                            SectionTitle("AIM LAB", "Визуальная настройка плавности")
                            ToggleRow("Aim Assist Demo", "Только учебная анимация интерфейса", aim) {
                                aim = it; prefs.edit().putBoolean("aim", it).apply()
                            }
                            Spacer(Modifier.height(12.dp))
                            CardPanel {
                                Text("SMOOTHNESS", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                                Spacer(Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("${smooth.toInt()}%", color = Cyan, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.weight(1f))
                                    Text("DEMO VALUE", color = Muted, fontSize = 10.sp)
                                }
                                Slider(value = smooth, onValueChange = {
                                    smooth = it; prefs.edit().putFloat("smooth", it).apply()
                                }, valueRange = 0f..100f, colors = SliderDefaults.colors(thumbColor = Cyan, activeTrackColor = Purple))
                                Text("Значение влияет только на отображение в этом приложении.", color = Muted, fontSize = 11.sp)
                            }
                            Spacer(Modifier.height(14.dp))
                            CardPanel {
                                Text("PREVIEW", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(12.dp))
                                Box(Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) {
                                    Box(Modifier.size((26 + smooth * .35f).dp).border(2.dp, Cyan, RoundedCornerShape(50)))
                                    Text(if (aim) "DEMO ACTIVE" else "DEMO PAUSED", color = if (aim) Cyan else Muted, fontSize = 10.sp)
                                }
                            }
                        }
                        else -> {
                            SectionTitle("SETTINGS", "Локальные параметры приложения")
                            CardPanel {
                                Text("NEXUS MOBILE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Spacer(Modifier.height(6.dp))
                                Text("Версия 1.0 • Android 8.0+", color = Muted, fontSize = 12.sp)
                                Spacer(Modifier.height(14.dp))
                                Text("Настройки сохраняются на устройстве автоматически.", color = Muted, fontSize = 12.sp)
                            }
                            Spacer(Modifier.height(12.dp))
                            CardPanel {
                                Text("ВАЖНО", color = Cyan, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(6.dp))
                                Text("Это самостоятельное демо-приложение. Оно не читает экран или память Standoff 2, не управляет прицелом и не обходит античит.", color = Muted, fontSize = 12.sp)
                            }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("NEXUS MOBILE  /  SAFE DEMO", color = Color(0xFF58627A), fontSize = 10.sp, letterSpacing = 1.5.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally))
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Text(title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
    Spacer(Modifier.height(4.dp))
    Text(subtitle, color = Muted, fontSize = 11.sp)
    Spacer(Modifier.height(12.dp))
}

@Composable
private fun CardPanel(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(16.dp), content = content)
}

@Composable
private fun ToggleRow(title: String, subtitle: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    CardPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Spacer(Modifier.height(3.dp))
                Text(subtitle, color = Muted, fontSize = 10.sp)
            }
            Switch(checked = checked, onCheckedChange = onChecked,
                colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Purple))
        }
    }
    Spacer(Modifier.height(9.dp))
}

@Composable
private fun DemoScene(enabled: Boolean, boxes: Boolean, lines: Boolean) {
    CardPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("LIVE PREVIEW", color = Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
            Spacer(Modifier.weight(1f))
            Text(if (enabled) "● ACTIVE" else "○ DISABLED", color = if (enabled) Cyan else Muted, fontSize = 10.sp)
        }
        Spacer(Modifier.height(10.dp))
        Canvas(Modifier.fillMaxWidth().height(190.dp).background(Color(0xFF0A1020), RoundedCornerShape(12.dp))) {
            // Decorative grid for an isolated, fictional training scene.
            for (i in 1..5) {
                val x = size.width * i / 6f
                drawLine(Color(0xFF1A2940), Offset(x, 0f), Offset(x, size.height), 1f)
            }
            for (i in 1..4) {
                val y = size.height * i / 5f
                drawLine(Color(0xFF1A2940), Offset(0f, y), Offset(size.width, y), 1f)
            }
            if (enabled && boxes) {
                val rects = listOf(
                    androidx.compose.ui.geometry.Offset(size.width*.18f, size.height*.25f),
                    androidx.compose.ui.geometry.Offset(size.width*.59f, size.height*.38f)
                )
                rects.forEachIndexed { index, p ->
                    val w = size.width * .18f
                    val h = size.height * .42f
                    drawRect(Cyan, p, androidx.compose.ui.geometry.Size(w, h), style = androidx.compose.ui.graphics.drawscope.Stroke(2.dp.toPx()))
                    drawCircle(Purple, 4.dp.toPx(), Offset(p.x+w/2, p.y-9.dp.toPx()))
                    if (lines) drawLine(Purple, Offset(size.width/2, size.height), Offset(p.x+w/2, p.y+h), 1.5.dp.toPx())
                }
            }
            if (!enabled) {
                drawRect(Color(0x99080A12), size = size)
            }
        }
        Spacer(Modifier.height(7.dp))
        Text("FICTIONAL TRAINING TARGETS • NO GAME CONNECTION", color = Color(0xFF68758F), fontSize = 9.sp)
    }
}
