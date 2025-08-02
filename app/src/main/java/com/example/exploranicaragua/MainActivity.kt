package com.example.exploranicaragua

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.example.exploranicaragua.ui.navigation.MainScreenContainer
import com.example.exploranicaragua.ui.theme.ExploraNicaraguaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExploraNicaraguaTheme {
                Surface {
                    MainScreenContainer()
                }
            }
        }
    }
}
