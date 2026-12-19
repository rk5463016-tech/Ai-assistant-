package com. example. aiassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
                    super.onCreate(savedInstanceState)
                            setContent {
                                            Scaffold { innerPadding ->
                                                            Text(text = "Hello AI Assistant", modifier = Modifier.padding(innerPadding))
                                                                        }
                            }
        }
}

                            }
        }
}