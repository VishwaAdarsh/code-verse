package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CourseEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearnScreen(courses: List<CourseEntity>, onNavigateToCourse: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = {
                Text("All Courses", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(courses) { course ->
                RecommendedCourseCard(course = course, onClick = { onNavigateToCourse(course.id) })
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
