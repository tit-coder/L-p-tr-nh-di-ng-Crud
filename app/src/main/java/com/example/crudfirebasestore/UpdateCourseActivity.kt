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

class UpdateCourseActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val id = intent.getStringExtra("id")
        val name = intent.getStringExtra("name")
        val duration = intent.getStringExtra("duration")
        val description = intent.getStringExtra("description")

        setContent {
            UpdateScreen(id!!, name!!, duration!!, description!!)
        }
    }
}

@Composable
fun UpdateScreen(id: String, name: String, duration: String, description: String) {

    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    var newName by remember { mutableStateOf(name) }
    var newDuration by remember { mutableStateOf(duration) }
    var newDescription by remember { mutableStateOf(description) }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(value = newName, onValueChange = { newName = it })
        TextField(value = newDuration, onValueChange = { newDuration = it })
        TextField(value = newDescription, onValueChange = { newDescription = it })

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val updated = Course(id, newName, newDuration, newDescription)
            db.collection("courses").document(id).set(updated)
            Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show()
        }) {
            Text("Update")
        }

        Button(onClick = {
            db.collection("courses").document(id).delete()
            Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show()
            context.startActivity(Intent(context, CourseListActivity::class.java))
        }) {
            Text("Delete")
        }
    }
}