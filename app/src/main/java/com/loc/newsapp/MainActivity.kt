package com.loc.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.loc.newsapp.data.local.NewsDao
import com.loc.newsapp.domain.model.Article
import com.loc.newsapp.domain.model.Source
import com.loc.newsapp.presentation.navgraph.NavGraph
import com.loc.newsapp.ui.theme.NewsAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    val viewModel  by viewModels<MainViewModel> ()

//    @Inject
//    lateinit var dao: NewsDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)  //by this app display extends the system bars

        /*
        //to test database
        lifecycleScope.launch {
            dao.upsert(
                Article(
                    author = "Diwanshu",
                    title = "India beat England by 5 wickets",
                    description = "Simula is considered the first object-oriented programming language. The programming paradigm where everything is represented as an object is known as a pure object-oriented programming language.\n" +
                            "\n" +
                            "Smalltalk is considered the first truly object-oriented programming language",
                    content = "Simula is considered the first object-oriented programming language. The programming paradigm where everything is represented as an object is known as a pure object-oriented programming language.\n" +
                            "\n" +
                            "Smalltalk is considered the first truly object-oriented programming languag",
                    publishedAt = "2023-04-13T22:24:33Z",
                    source = Source(
                        id = "", name = "bbc"
                    ),
                    url = "https://www.google.com/search?q=cricket+score+icc&ie=UTF-8#sie=m;/g/11w839ps5s;5;/m/021q23;cms;fp;1;;;",
                    urlToImage = "https://www.google.com/search?q=cricket+score+icc&ie=UTF-8#sie=m;/g/11w839ps5s;5;/m/021q23;cms;fp;1;;;"

                )
            )
        }
        */


        installSplashScreen().apply {
            setKeepOnScreenCondition{
                viewModel.splashCondition
            }
        }

        setContent {
            NewsAppTheme {
                val isSystemInDarkMode = isSystemInDarkTheme()
                val systemController = rememberSystemUiController()

                SideEffect {
                    systemController.setSystemBarsColor(
                        color = Color.Transparent,  //this is color of system Bars
                        darkIcons = !isSystemInDarkMode
                    )
                }

                Box(modifier = Modifier.background(color= MaterialTheme.colorScheme.background)) {
                    val startDestination = viewModel.startDestination
                    NavGraph(startDestination = startDestination)
                }
                
            }
        }
    }
}
