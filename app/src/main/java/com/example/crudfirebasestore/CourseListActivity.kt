package com.example.crudfirebasestore

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

class CourseListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CourseListScreen()
        }
    }
}

@Composable
fun CourseListScreen() {

    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    val courseList = remember { mutableStateListOf<Course>() }

    LaunchedEffect(Unit) {
        db.collection("courses").get().addOnSuccessListener {
            courseList.clear()
            for (doc in it.documents) {
                val course = doc.toObject(Course::class.java)
                course?.id = doc.id
                courseList.add(course!!)
            }
        }
    }

    LazyColumn {
        items(courseList) { course ->
            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .fillMaxWidth()
                    .clickable {
                        val intent = Intent(context, UpdateCourseActivity::class.java)
                        intent.putExtra("id", course.id)
                        intent.putExtra("name", course.name)
                        intent.putExtra("duration", course.duration)
                        intent.putExtra("description", course.description)
                        context.startActivity(intent)
                    }
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(course.name ?: "")
                    Text(course.duration ?: "")
                    Text(course.description ?: "")
                }
            }
        }
    }
}