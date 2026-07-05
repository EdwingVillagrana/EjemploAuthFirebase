package villagrana.edwing.ejemploauthfirebase

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import villagrana.edwing.ejemploauthfirebase.presentation.home.HomeScreen
import villagrana.edwing.ejemploauthfirebase.presentation.initial.InitialScreen
import villagrana.edwing.ejemploauthfirebase.presentation.login.LoginScreen
import villagrana.edwing.ejemploauthfirebase.presentation.signup.SignUpScreen

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth
) {

    NavHost(navController = navHostController, startDestination = "initial") {
        composable("initial") {
            InitialScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") }
            )
        }
        composable("logIn") {
            LoginScreen(auth) {
                navHostController.navigate("home")
            }
        }
        composable("signUp") {
            SignUpScreen(auth)
        }

        composable("home"){
            HomeScreen()
        }
    }
}