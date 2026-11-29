package com.astechfly.studentregistration

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.astechfly.studentregistration.ui.theme.StudentRegistrationTheme
import androidx.compose.runtime.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentRegistrationTheme {
                StudentRegistrationScreen()
            }
        }
    }
}

@Composable
fun StudentRegistrationScreen() {

    val context = LocalContext.current

    var name by remember {
        mutableStateOf("")
    }
    var email by remember {
        mutableStateOf("")
    }
    var phone by remember {
        mutableStateOf("")
    }

    var gender by remember {
        mutableStateOf("")
    }

    var expanded by remember {
        mutableStateOf(false)
    }
    var selectedCourse by remember {
        mutableStateOf("Select Course")
    }

    var kotlinChecked by remember {
        mutableStateOf(false)
    }
    var javaChecked by remember {
        mutableStateOf(false)
    }
    var androidChecked by remember {
        mutableStateOf(false)
    }

    var notificationsEnabled by remember {
        mutableStateOf(false)
    }

    var termsAccepted by remember {
        mutableStateOf(false)
    }

    var result by remember {
        mutableStateOf("")
    }

    val courses = listOf(
        "Select Course",
        "Android Development",
        "Web Development",
        "Digital Marketing",
        "Data Structures"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        Text(
            text = "Student Registration",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Enter Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = {
                phone = it
            },
            label = {
                Text("Enter Phone Number")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Text(
            "Select Gender",
            fontWeight = FontWeight.Bold
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            RadioButton(
                selected = gender == "Male",
                onClick = { gender = "Male" }
            )
            Text("Male")

            RadioButton(
                selected = gender == "Female",
                onClick = { gender = "Female" }
            )
            Text("Female")

            RadioButton(
                selected = gender == "Other",
                onClick = { gender = "Other" }
            )
            Text("Other")
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "Select Course",
            fontWeight = FontWeight.Bold
        )

        Box {

            Button(
                onClick = {
                    expanded = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(selectedCourse)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                courses.forEach { course ->

                    DropdownMenuItem(
                        text = {
                            Text(course)
                        },
                        onClick = {
                            selectedCourse = course
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "Select Skills",
            fontWeight = FontWeight.Bold
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = kotlinChecked,
                onCheckedChange = {
                    kotlinChecked = it
                }
            )

            Text("Kotlin")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = javaChecked,
                onCheckedChange = {
                    javaChecked = it
                }
            )

            Text("Java")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = androidChecked,
                onCheckedChange = {
                    androidChecked = it
                }
            )

            Text("Android")
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                "Enable Notifications",
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = notificationsEnabled,
                onCheckedChange = {
                    notificationsEnabled = it
                }
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = termsAccepted,
                onCheckedChange = {
                    termsAccepted = it
                }
            )

            Text("I accept Terms & Conditions")
        }

        Button(
            onClick = {

                if (!termsAccepted) {

                    Toast.makeText(
                        context,
                        "Please accept Terms & Conditions",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    val skills = mutableListOf<String>()

                    if (kotlinChecked) {
                        skills.add("Kotlin")
                    }

                    if (javaChecked) {
                        skills.add("Java")
                    }

                    if (androidChecked) {
                        skills.add("Android")
                    }

                    result = """
                        Name: $name
                        Email: $email
                        Phone: $phone
                        Gender: $gender
                        Course: $selectedCourse
                        Skills: ${skills.joinToString(", ")}
                        Notifications: ${
                        if (notificationsEnabled)
                            "Enabled"
                        else
                            "Disabled"
                    }
                    """.trimIndent()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Submit")
        }

        Spacer(Modifier.height(20.dp))

        Text(text = result)
    }
}

@Preview(showBackground = true)
@Composable
fun StudentRegistrationScreenPreview() {
    StudentRegistrationScreen()
}


