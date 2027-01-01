package com.teammates.mallakhambindia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.teammates.mallakhambindia.navigation.NavGraph
import com.teammates.mallakhambindia.ui.theme.MallakhambIndiaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MallakhambIndiaTheme {
                NavGraph()
            }
        }
    }
}
