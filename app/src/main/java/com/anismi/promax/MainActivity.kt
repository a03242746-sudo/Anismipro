package com.anismi.promax

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0B0910)
private val SurfaceDark = Color(0xFF191321)
private val Purple = Color(0xFFAD75FF)
private val White = Color(0xFFF7F2FF)
private val Muted = Color(0xFFAAA0B8)

data class Module(
    val name: String,
    val description: String,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AniSmiApp() }
    }
}

@Composable
fun AniSmiApp() {
    var selected by remember { mutableStateOf("Главная") }

    val modules = listOf(
        Module("Антиудаление", "Архив уведомлений", Icons.Default.Shield),
        Module("ИИ-помощник", "Умный помощник", Icons.Default.Psychology),
        Module("Автоответчик", "Автоматические ответы", Icons.Default.Chat),
        Module("Безопасность", "Защита приложения", Icons.Default.Lock),
        Module("Статистика", "Обзор активности", Icons.Default.BarChart),
        Module("Сохранение медиа", "Фото и файлы", Icons.Default.Image),
        Module("Профиль", "Управление профилем", Icons.Default.Person),
        Module("Менеджер файлов", "Твои документы", Icons.Default.Folder),
        Module("Плагины", "Дополнительные функции", Icons.Default.Extension),
        Module("Темы", "Настройка оформления", Icons.Default.Palette)
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Background,
            surface = SurfaceDark
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    listOf("Главная", "Модули", "Настройки").forEach { item ->
                        NavigationBarItem(
                            selected = selected == item,
                            onClick = { selected = item },
                            icon = {
                                Icon(
                                    when (item) {
                                        "Главная" -> Icons.Default.Home
                                        "Модули" -> Icons.Default.Apps
                                        else -> Icons.Default.Settings
                                    },
                                    contentDescription = item
                                )
                            },
                            label = { Text(item) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Purple,
                                selectedTextColor = Purple,
                                indicatorColor = Color(0xFF352449),
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Background)
                    .padding(padding)
                    .padding(18.dp)
            ) {
                Text(
                    "AniSmi",
                    color = White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "PRO MAX  •  VERSION 0.1",
                    color = Purple,
                    fontSize = 11.sp
                )

                Spacer(Modifier.height(24.dp))

                when (selected) {
                    "Главная" -> {
                        Text("Добро пожаловать!", color = White, fontSize = 23.sp)
                        Text("Твой личный центр управления", color = Muted)
                        Spacer(Modifier.height(20.dp))
                        ModuleCard(
                            Module(
                                "Антиудаление",
                                "Первый приоритет разработки",
                                Icons.Default.Shield
                            )
                        )
                        Spacer(Modifier.height(18.dp))
                        Text("Все возможности", color = White, fontSize = 19.sp)
                        Spacer(Modifier.height(12.dp))
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(modules) { ModuleCard(it) }
                        }
                    }
                    "Модули" -> {
                        Text("Модули приложения", color = White, fontSize = 23.sp)
                        Spacer(Modifier.height(16.dp))
                        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                            items(modules) { ModuleCard(it) }
                        }
                    }
                    else -> {
                        Text("Настройки", color = White, fontSize = 23.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("AniSmi PRO MAX v0.1", color = Muted)
                        Text("Оформление: чёрно-фиолетовое", color = Muted)
                    }
                }
            }
        }
    }
}

@Composable
fun ModuleCard(module: Module) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Column(Modifier.padding(14.dp)) {
            Icon(
                module.icon,
                contentDescription = null,
                tint = Purple,
                modifier = Modifier.size(27.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                module.name,
                color = White,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(module.description, color = Muted, fontSize = 11.sp)
        }
    }
}
