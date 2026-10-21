package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Card(
    Icone: @Composable () -> Unit,
    Label: String,
    Title: String,
    Message: String,
    modifier: Modifier = Modifier
){
    Column(
        modifier = Modifier
    ) {
        Row(
            modifier = Modifier
        ) {
            Icone()
            Text("$Label")
        }
        Text("$Title")
        Text("$Message")
    }
}