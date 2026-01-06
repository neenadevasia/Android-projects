package com.learning.composebasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.learning.composebasics.RoomPractice.NotesScreen
import com.learning.composebasics.ui.theme.ComposeBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeBasicsTheme {
                //PostScreen()
              // MyApp()
                //ProductSearchScreen()
                //GroceryListView()
                NotesScreen()
            }
        }
    }
}

@Composable
fun MyApp(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "onboarding"){
        composable("onboarding"){
            OnboardingScreen(
                onContinueClicked = {
                    navController.navigate("greetings")})
        }
        composable("greetings"){
            Greetings(onContinueClicked = {name -> navController.navigate("profilescreen/$name")})
        }
        composable("profilescreen/{username}"){backStackEntry ->
            val username = backStackEntry.arguments?.getString("username")
            ProfileScreen(userName = username, onContinueClicked = {navController.navigate("counterscreen")})
        }
        composable("counterscreen") {
            CounterScreen()
        }
    }
}

/*@Composable
fun MyApp(modifier: Modifier = Modifier){
    var shouldShowOnboarding by rememberSaveable { mutableStateOf(true) }
    Surface(modifier) {
        if (shouldShowOnboarding) {
            OnboardingScreen(onContinueClicked = { shouldShowOnboarding = false })
        } else {
            Greetings()
        }
    }
}*/
@Composable
fun Greetings(modifier: Modifier = Modifier,
              names : List<String> = List(1000) {"$it"},
              onContinueClicked: (String) -> Unit) {
    Scaffold { innerPadding ->

        Column {
            Text(
                "On Greeting Screen!",
                style = MaterialTheme.typography.titleMedium,
                //modifier = Modifier.padding(16.dp)
            )
            Button(onClick = {onContinueClicked("Neena")}) {
                Text("Click me!")
            }

            LazyColumn(modifier = modifier.padding(vertical = 4.dp)) {
                items(items = names) { name ->
                    Greeting(name = name)
                }
            }
        }
    }
    /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
    Column(modifier = Modifier.padding(vertical = 14.dp)) {
        for (name in names) {
                Greeting(
                    name = name,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }*/
}
@Preview(showBackground = true, widthDp = 320)
@Composable
fun GreetingsPreview() {
    ComposeBasicsTheme {
        Greetings(onContinueClicked = {_ ->})
    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var expanded by rememberSaveable { mutableStateOf(false) }
    val extraPadding = if (expanded) 48.dp else 0.dp
    Surface(color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)) {
        Row(modifier = Modifier.padding(24.dp)) {
            Column(modifier = Modifier.weight(1f)
                .padding(bottom = extraPadding)) {
                Text(
                    text = "Hello "
                )
                Text(
                    text = "$name",
                    //modifier = modifier
                )
            }
            ElevatedButton(onClick = {expanded = !expanded}) {
                Text(if (expanded) "Show less" else "Show more")
                //Text("Show more")

            }
        }
    }
}

@Preview(showBackground = true, widthDp = 320)
@Composable
fun GreetingPreview() {
    ComposeBasicsTheme {
        //Greeting("Android")
        MyApp()
    }
}

@Composable
fun OnboardingScreen(onContinueClicked : () -> Unit, modifier: Modifier = Modifier){
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to the basics Codelab")
        Button( onClick = onContinueClicked) {
            Text("Continue")
        }
    }
}
@Preview(showBackground = true, widthDp = 320, heightDp = 320)
@Composable
fun OnboardingPreview() {
    ComposeBasicsTheme() {
        OnboardingScreen(onContinueClicked = {})
    }
}
@Composable
fun ProfileScreen(modifier: Modifier = Modifier, userName: String?,
                  viewModel: ProfileViewModel = viewModel(),
                  onContinueClicked: () -> Unit){
    val state = viewModel.uiState
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("Hello New Screen $userName", style = MaterialTheme.typography.titleLarge )

        Spacer(Modifier.height(16.dp))

        Text("Status: ${if(state.isOnline) "Online" else "Offline"}")

        Spacer(Modifier.height(16.dp))

        Button(onClick = {viewModel.toggleStatus()}) {
            Text(if (state.isOnline) "Go Offline" else "Go Online") }

        Spacer(Modifier.height(16.dp))

        Button(onClick = onContinueClicked) {
            Text("See Counterscreen")
        }
    }
}

@Preview(showBackground = true, widthDp = 320, heightDp = 320)
@Composable
fun ProfilePreview() {
    ComposeBasicsTheme() {
        ProfileScreen(userName = "Neena", onContinueClicked = {})
    }
}