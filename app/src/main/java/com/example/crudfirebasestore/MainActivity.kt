package com.example.crudfirebasestore

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {

    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(value = name, onValueChange = { name = it }, label = { Text("Course Name") })
        Spacer(modifier = Modifier.height(10.dp))

        TextField(value = duration, onValueChange = { duration = it }, label = { Text("Duration") })
        Spacer(modifier = Modifier.height(10.dp))

        TextField(value = description, onValueChange = { description = it }, label = { Text("Description") })
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val id = db.collection("courses").document().id
            val course = Course(id, name, duration, description)

            db.collection("courses").document(id).set(course)
                .addOnSuccessListener {
                    Toast.makeText(context, "Added", Toast.LENGTH_SHORT).show()
                }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Add Data")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {
            context.startActivity(Intent(context, CourseListActivity::class.java))
        }) {
            Text("View Courses")
        }
    }
}