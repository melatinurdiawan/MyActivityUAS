package com.learn.myactivity.presentation.activity

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.learn.myactivity.data.model.MyActivity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditActivityScreen(
    activity: MyActivity? = null,
    onBack: () -> Unit,
    viewModel: ActivityViewModel
) {
    var title by remember { mutableStateOf(activity?.title ?: "") }
    var description by remember { mutableStateOf(activity?.description ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    TextButton(
                        onClick = {
                            // 💾 AUTO SAVE SAAT BACK
                            if (title.isNotBlank() || description.isNotBlank()) {
                                val updatedActivity = MyActivity(
                                    id = activity?.id ?: "",
                                    title = title,
                                    description = description,
                                    date = activity?.date ?: System.currentTimeMillis()
                                )

                                if (activity == null) {
                                    viewModel.addActivity(updatedActivity)
                                } else {
                                    viewModel.updateActivity(updatedActivity)
                                }
                            }

                            onBack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Kembali"
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Kembali")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // 📝 TITLE (Notes-style)
            TextField(
                value = title,
                onValueChange = { title = it },
                placeholder = {
                    Text(
                        "Judul",
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                textStyle = MaterialTheme.typography.headlineMedium,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.background,
                    unfocusedContainerColor = MaterialTheme.colorScheme.background,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 📝 DESCRIPTION
            TextField(
                value = description,
                onValueChange = { description = it },
                placeholder = { Text("Deskripsi") },
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.background,
                    unfocusedContainerColor = MaterialTheme.colorScheme.background,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxSize(),
                maxLines = Int.MAX_VALUE
            )
        }
    }
}
