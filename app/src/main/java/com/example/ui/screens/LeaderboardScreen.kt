package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardScreen(onBack: () -> Unit) {
    val users = listOf(
        "Alex Dev" to 3450,
        "Maria JS" to 3200,
        "John Python" to 3000,
        "Sara C++" to 2800,
        "Adarsh" to 1250,
        "Noob Coder" to 900
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Global Leaderboard", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            itemsIndexed(users) { index, user ->
                val rank = index + 1
                val isMe = user.first == "Adarsh"
                
                ListItem(
                    modifier = Modifier.background(if (isMe) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface),
                    leadingContent = {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(40.dp).background(MaterialTheme.colorScheme.secondaryContainer, CircleShape)) {
                            Text("#$rank", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
                        }
                    },
                    headlineContent = {
                        Text(user.first, fontWeight = if (isMe) FontWeight.Bold else FontWeight.Normal)
                    },
                    trailingContent = {
                        Text("${user.second} XP", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                )
                Divider()
            }
        }
    }
}
