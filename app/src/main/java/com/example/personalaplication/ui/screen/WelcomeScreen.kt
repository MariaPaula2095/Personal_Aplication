package com.example.personalaplication.ui.screen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import com.example.personalaplication.R
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.ui.draw.alpha
@Composable
fun WelcomeScreen(
    ///redirige al home
    onNavigateToHome: () -> Unit
    ) {
    //una variable para iniciar la animación del ícono
    var startAnimation by remember {
        mutableStateOf(false)
    }
    //una variable para mostrar el texto
    var showText by remember {
        mutableStateOf(false)
    }

    // animación de movimiento vertical del icono
    val logoOffsetY by animateDpAsState(
        targetValue = if (startAnimation) (-100).dp else 0.dp,
        animationSpec = tween(durationMillis = 900),
        label = "logoOffsetY"
    )

    // animación de escala (el icono se hace más pequeño)
    val logoScale by animateFloatAsState(
        targetValue = if (startAnimation) 0.6f else 1f,
        animationSpec = tween(durationMillis = 900),
        label = "logoScale"
    )

    // animación de entrada del texto (sube ligeramente)
    val textOffsetY by animateDpAsState(
        targetValue = if (showText) 0.dp else 40.dp,
        animationSpec = tween(durationMillis = 800),
        label = "textOffsetY"
    )

    // animación de opacidad del texto (fade in)
    val textAlpha by animateFloatAsState(
        targetValue = if (showText) 1f else 0f,
        animationSpec = tween(durationMillis = 800),
        label = "textAlpha"
    )

    // controla el tiempo de la animación y la navegación
    LaunchedEffect(Unit) {
        // espera 1 segundo con el icono centrado
        delay(1000)

        // activa la animación para mover y reducir el icono
        startAnimation = true

        // espera un poco antes de mostrar el texto
        delay(500)

        // muestra el texto con animación
        showText = true

        // espera antes de navegar a la pantalla principal
        delay(2000)

        // ejecuta la navegación hacia home
        onNavigateToHome()
    }

    // contenedor principal de toda la pantalla splash
    Box(
        modifier = Modifier
            // hace que el contenedor ocupe toda la pantalla
            .fillMaxSize()
            // aplica el color de fondo general
            .background(MaterialTheme.colorScheme.background),
        // centra el contenido dentro del Box
        contentAlignment = Alignment.Center
    ) {

        // icono principal del splash (maleta / portafolio)
        Image(
            painter = painterResource(id = R.drawable.portfolio_icon), // icono
            contentDescription = "Icono Portafolio",

            modifier = Modifier
                // tamaño del icono
                .size(180.dp)
                // aplica animaciones de escala y movimiento
                .graphicsLayer {
                    // reduce el tamaño cuando inicia la animación
                    scaleX = logoScale
                    scaleY = logoScale
                    // mueve el icono hacia arriba
                    translationY = logoOffsetY.toPx()
                }
        )

        // columna que contiene los textos del splash
        Column(
            modifier = Modifier
                // separa el texto del icono (queda debajo cuando sube)
                .padding(top = 140.dp)
                // animación de entrada (sube)
                .offset(y = textOffsetY)
                // animación de aparición (fade)
                .alpha(textAlpha),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // título principal
            Text(
                text = "Portafolio",
                style = MaterialTheme.typography.headlineMedium
            )

            // espacio entre textos
            Spacer(modifier = Modifier.height(8.dp))

            // nombre
            Text(
                text = "María Paula",
                style = MaterialTheme.typography.titleLarge
            )

            // espacio pequeño
            Spacer(modifier = Modifier.height(4.dp))

            // subtítulo
            Text(
                text = "Ingenieria de Software I",
                style = MaterialTheme.typography.bodyMedium
            )
        }

    }




}