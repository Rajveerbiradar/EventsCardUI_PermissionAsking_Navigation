package com.boltic.myapplication

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController

@Composable
fun TheApp(){
    val theNavController = rememberNavController();

    NavHost(navController = theNavController, startDestination = "Home"){
        composable(route = "Home"){
            TheHomeScreen(navController = theNavController)
        }
        composable(route = "Second"){
            TheSecondScreen(navController = theNavController)
        }

        composable(route = "Third"){
            ThirdScreen(navController = theNavController)
        }
    }
}



@Composable
fun TheHomeScreen(navController : NavController){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Home Screen")
        Button(onClick ={
            navController.navigate(route = "Second")
            printStack(navController)
        }){
            Text("Second")
        }
        Button(onClick ={
            navController.navigate(route = "Third")
            printStack(navController)
        }){
            Text("Third")
        }
    }
}

@Composable
fun TheSecondScreen(navController : NavController){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Second Screen")
        Button(onClick ={
            navController.navigate(route = "Home")
            printStack(navController)
        }){
            Text("Home")
        }
        Button(onClick ={
            navController.navigate(route = "Third")
            printStack(navController)
        }){
            Text("Third")
        }
    }
}

@Composable
fun ThirdScreen(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Third Screen")
        Button(onClick ={
            navController.navigate(route = "Home")
            printStack(navController)
        }){
            Text("Home")
        }
        Button(onClick ={
            navController.navigate(route = "Second")
            printStack(navController)
        }){
            Text("Second")
        }
    }
}
@SuppressLint("RestrictedApi")
fun printStack(navController: NavController){
    val stack = navController.currentBackStack.value
    Log.d( "Stack Debug", "--- Start of Back Stack ---")
    stack.forEachIndexed { index, entry ->

        // 3. Extract the route name
        // We use "?:" to print "Unknown" if the route is null
        val routeName = entry.destination.route ?: "Unknown Route"

        // 4. Print the position and name
        Log.d("STACK_DEBUG", "Position $index: $routeName")
    }
    Log.d( "Stack Debug", "--- End of Back Stack ---")
}