
package com.example.aiapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import io.github.sceneview.SceneView
import io.github.sceneview.rememberModelInstance

@Composable
fun VirtualWorld3DScene() {
    SceneView(
        modifier = Modifier.fillMaxSize()
    ) {
        rememberModelInstance(
            modelLoader,
            "models/kittu_3d_prototype (1).glb"
        )?.let { instance ->
            ModelNode(
                modelInstance = instance,
                scaleToUnits = 1.0f
            )
        }
    }
}
