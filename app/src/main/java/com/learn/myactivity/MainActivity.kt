package com.learn.myactivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.google.firebase.firestore.FirebaseFirestore
import com.learn.myactivity.data.auth.GoogleAuthUiClient
import com.learn.myactivity.data.repository.ActivityRepository
import com.learn.myactivity.data.repository.AuthRepository
import com.learn.myactivity.presentation.activity.*
import com.learn.myactivity.presentation.sign_in.*
import com.learn.myactivity.ui.theme.MyActivityTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val googleAuthUiClient = GoogleAuthUiClient(this)

        setContent {
            MyActivityTheme {
                val navController = rememberNavController()

                val signInViewModel: SignInViewModel = viewModel(
                    factory = SignInViewModelFactory(
                        AuthRepository(googleAuthUiClient)
                    )
                )

                val signInState by signInViewModel.state.collectAsState()

                NavHost(navController, startDestination = "sign_in") {

                    // ================= SIGN IN =================
                    composable("sign_in") {
                        SignInScreen(
                            state = signInState,
                            onSignInClick = {
                                signInViewModel.signIn(this@MainActivity)
                            }
                        )

                        if (signInState.isSignInSuccessful) {
                            navController.navigate("activity") {
                                popUpTo("sign_in") { inclusive = true }
                            }
                            signInViewModel.resetState()
                        }
                    }

                    // ================= ACTIVITY LIST =================
                    composable("activity") {

                        val user = googleAuthUiClient.getSignedInUser()
                            ?: run {
                                navController.navigate("sign_in")
                                return@composable
                            }

                        val activityViewModel: ActivityViewModel = viewModel(
                            factory = ActivityViewModelFactory(
                                ActivityRepository(
                                    FirebaseFirestore.getInstance(),
                                    user.userId
                                )
                            )
                        )

                        val activities by activityViewModel.activities.collectAsState()

                        ActivityScreen(
                            activities = activities,
                            onAdd = { navController.navigate("add") },
                            onEdit = { navController.navigate("edit/${it.id}") },
                            onDelete = { activityViewModel.deleteActivity(it) },
                            onSignOut = {
                                signInViewModel.signOut()
                                navController.navigate("sign_in") {
                                    popUpTo("activity") { inclusive = true }
                                }
                            }
                        )
                    }

                    // ================= ADD =================
                    composable("add") {

                        val user = googleAuthUiClient.getSignedInUser() ?: return@composable

                        val activityViewModel: ActivityViewModel = viewModel(
                            factory = ActivityViewModelFactory(
                                ActivityRepository(
                                    FirebaseFirestore.getInstance(),
                                    user.userId
                                )
                            )
                        )

                        AddEditActivityScreen(
                            viewModel = activityViewModel,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }

                    // ================= EDIT =================
                    composable("edit/{id}") { backStackEntry ->

                        val user = googleAuthUiClient.getSignedInUser() ?: return@composable

                        val activityViewModel: ActivityViewModel = viewModel(
                            factory = ActivityViewModelFactory(
                                ActivityRepository(
                                    FirebaseFirestore.getInstance(),
                                    user.userId
                                )
                            )
                        )

                        val activities by activityViewModel.activities.collectAsState()
                        val id = backStackEntry.arguments?.getString("id") ?: return@composable

                        val activity = activities.find { it.id == id }

                        AddEditActivityScreen(
                            viewModel = activityViewModel,
                            activity = activity,
                            onBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
        }   }
    }
}
