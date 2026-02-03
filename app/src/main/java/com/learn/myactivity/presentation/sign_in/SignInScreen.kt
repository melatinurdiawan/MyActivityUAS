package com.learn.myactivity.presentation.sign_in

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import com.learn.myactivity.R




@Composable
fun SignInScreen(
    state: SignInState,
    onSignInClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(48.dp))

        Image(
            painter = painterResource(id = R.drawable.login),
            contentDescription = "Login",
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = Color(0xFFE0E0E0),
                    shape = CircleShape
                ),
            contentScale = ContentScale.Crop
        )



        Spacer(modifier = Modifier.height(32.dp))

        // 🔹 JUDUL
        Text(
            text = "MyActivity",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E2E2E)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 🔹 SUBTITLE
        Text(
            text = "Catat Aktivitasmu Dengan Rapi",

            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Melati Nurdiawan",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.weight(1f))

        // 🟡 BUTTON GOOGLE
        Button(
            onClick = onSignInClick,
            modifier = Modifier.height(48.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFC107),
                contentColor = Color.Black
            ),
            contentPadding = PaddingValues(
                horizontal = 24.dp,
                vertical = 12.dp
            )
        ) {
            Text(
                text = "Sign in with Google",
                fontWeight = FontWeight.Medium
            )
        }


        Spacer(modifier = Modifier.height(24.dp))

        state.signInError?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )
        }
    }
}
