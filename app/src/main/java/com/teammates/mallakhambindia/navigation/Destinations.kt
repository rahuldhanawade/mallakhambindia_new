package com.teammates.mallakhambindia.navigation

sealed class Destinations(val route: String) {
    object SplashScreen : Destinations("splashscreen")
    object LoginScreen : Destinations("loginscreen")
    object HomeScreen : Destinations("homescreen")
    object TeamListScreen : Destinations("teamlist")
    object TeamDetailsScreen : Destinations(
        "teamdetails?teamId={teamId}&teamName={teamName}&gender={gender}&ageGroup={ageGroup}"
    )
}
