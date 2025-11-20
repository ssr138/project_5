package com.sumitproject.project5.ui.screens

import com.sumitproject.project5.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RegisterScreen(onLoginClick: () -> Unit) {

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E121B)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(60.dp))

        Image(
            painter = painterResource(id = R.drawable.guni_pink_logo),
            contentDescription = "Logo",
            modifier = Modifier.size(140.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = "GUNI",
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE91E63)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .background(Color(0xFF2C3141), RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            @Composable
            fun Field(
                value: String,
                label: String,
                placeholder: String,
                onChange: (String) -> Unit
            ) {
                OutlinedTextField(
                    value = value,
                    onValueChange = onChange,
                    label = { Text(label) },
                    placeholder = { Text(placeholder) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = Color.Gray,
                        focusedLabelColor = Color.White,
                        unfocusedLabelColor = Color.LightGray,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )

            Spacer(modifier = Modifier.height(20.dp))
            }

            Field(name, "Name", "Enter Name") { name = it }
            Field(phone, "Phone Number", "Enter Phone Number") { phone = it }
            Field(city, "City", "Enter City") { city = it }
            Field(email, "Email", "Enter Email") { email = it }
            Field(pass, "Password", "Enter Password") { pass = it }
            Field(confirmPass, "Confirm Password", "Enter Confirm Password") { confirmPass = it }

            Button(
                onClick = { /* TODO */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFB5C7FF)
                ),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("Register", color = Color.Black, fontSize = 18.sp)
            }
        }

        Row {
            Text("Do you have an account? ", color = Color.White)
            Text(
                "LOGIN",
                color = Color(0xFFE91E63),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onLoginClick() }
            )
        }
    }
}
