package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CourseEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseDetailScreen(course: CourseEntity?, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Course Detail") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (course == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Course not found")
            }
            return@Scaffold
        }
        
        Column(modifier = Modifier.padding(padding).padding(24.dp).fillMaxSize()) {
            Text(course.language, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(course.title, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(modifier = Modifier.height(16.dp))
            Text(course.description, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(32.dp))
            
            if (course.isEnrolled) {
                Text("Progress: ${(course.progress * 100).toInt()}%", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(progress = { course.progress }, modifier = Modifier.fillMaxWidth().height(12.dp))
            } else {
                Button(onClick = { /* TODO: Enroll */ }, modifier = Modifier.fillMaxWidth()) {
                    Text("Enroll Now")
                }
            }
        }
    }
}
