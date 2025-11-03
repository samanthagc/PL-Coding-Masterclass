package com.samanthagc.plcodingmasterclass.suvinil

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.samanthagc.plcodingmasterclass.R
import kotlinx.coroutines.delay
import kotlin.math.pow

@Composable
fun SuvinilScreen() {
    var isFilled by remember { mutableStateOf(false) }

    var showFullScreenLoading by remember { mutableStateOf(false) }

    val animatedHeight by animateFloatAsState(
        targetValue = if (isFilled) 1f else 0f,
        animationSpec = tween(durationMillis = 1500, easing = LinearEasing),
        label = "FillHeightAnimation"
    )

    val fillColor = Color(0xFF3F51B5)

    if (showFullScreenLoading) {
        LaunchedEffect(Unit) {
            delay(2000) // Simula uma operação de 2 segundos
            showFullScreenLoading = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = "Fundo da tela",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(animatedHeight)
                .align(Alignment.BottomCenter)
                .zIndex(1f)
        ) {
            val wavePath = createWavyPath(size.width, size.height)
            drawPath(
                path = wavePath,
                color = fillColor
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Transparent,
                            Color.Gray.copy(alpha = 0.4f),
                            Color.Gray.copy(alpha = 0.9f)
                        ),
                        startY = 600f
                    )
                )
        )

        Scaffold(
            containerColor = Color.Transparent,
            modifier = Modifier.fillMaxSize()
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.Start
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "vouchers",
                        modifier = Modifier
                            .weight(0.6f)
                            .padding(horizontal = 8.dp),
                        style = MaterialTheme.typography.titleMedium
                    )

                    Row(modifier = Modifier.weight(0.2f), horizontalArrangement = Arrangement.End) {
                        Icon(imageVector = Icons.Default.Info, contentDescription = "Configurações")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.White,
                            shape = MaterialTheme.shapes.medium
                        )
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Create,
                        contentDescription = "Ícone Principal",
                        modifier = Modifier
                            .size(70.dp)
                            .padding(end = 16.dp)
                    )

                    Column {
                        Text(text = "Orquidea", style = MaterialTheme.typography.headlineSmall)
                        Text(text = "Suvinil", style = MaterialTheme.typography.bodySmall)
                        Text(text = "Toque suave", style = MaterialTheme.typography.bodySmall)
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Colorindo sua vida",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.fillMaxWidth(),
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(onClick = {
                        showFullScreenLoading = true
                    }, modifier = Modifier
                        .weight(1f)
                        .padding(end = 4.dp)) { Text("L1") }
                    Button(onClick = {
                        isFilled = !isFilled
                    }, modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 2.dp)) { Text("L2") }
                    Button(onClick = { /* Ação 3 */ }, modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 2.dp)) { Text("L3") }
                    Button(onClick = { /* Ação 4 */ }, modifier = Modifier
                        .weight(1f)
                        .padding(start = 4.dp)) { Text("L4") }
                }

                Spacer(modifier = Modifier.height(120.dp))

            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .align(Alignment.BottomCenter)
                .clickable {
                    isFilled = !isFilled
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val buttonWavePath = createWavyPath(size.width, size.height)
                drawPath(path = buttonWavePath, color = fillColor)
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Icon(
                    imageVector = Icons.Default.Create,
                    contentDescription = "Ícone de colorir",
                    tint = Color.White,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Text(
                    text = if (isFilled) "PREENCHIDO" else "COLORIR",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = "Seta para frente",
                    tint = Color.White,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }

        if (showFullScreenLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)) // Fundo semitransparente
                    .clickable(enabled = false, onClick = {}), // Bloqueia cliques
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}

/**
 * Cria um Path (caminho) que desenha uma forma retangular com uma borda superior em arco.
 * A borda é mais baixa no centro e mais alta nas extremidades.
 *
 * @param width A largura da área de desenho.
 * @param height A altura da área de desenho.
 */
private fun createWavyPath(width: Float, height: Float): Path {
    val curveHeight = 80f

    return Path().apply {
        moveTo(0f, height)
        lineTo(0f, 0f)

        for (x in 0..width.toInt()) {
            val normalizedX = (x / width) * 2 - 1
            val y = (1 - normalizedX.pow(10)) * curveHeight
            lineTo(x.toFloat(), y)
        }

        lineTo(width, height)
        close()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMyWireframeScreen() {
    SuvinilScreen()
}