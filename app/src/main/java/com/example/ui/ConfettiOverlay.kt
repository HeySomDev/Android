package com.example.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.ui.theme.ConfettiCoral
import com.example.ui.theme.ConfettiGold
import com.example.ui.theme.ConfettiMint
import com.example.ui.theme.ConfettiRose
import com.example.ui.theme.ConfettiSky
import com.example.ui.theme.ConfettiViolet
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private enum class ConfettiShape {
    RECTANGLE,
    CIRCLE,
    RIBBON,
}

private data class ConfettiParticle(
    val angleRad: Float,
    val speedFactor: Float,
    val sizeDp: Float,
    val color: Color,
    val shape: ConfettiShape,
    val initialRotation: Float,
    val rotationSpeed: Float,
    val driftAmplitude: Float,
)

private val ConfettiColors = listOf(
    ConfettiCoral,
    ConfettiGold,
    ConfettiMint,
    ConfettiSky,
    ConfettiViolet,
    ConfettiRose,
)

@Composable
fun ConfettiOverlay(
    burstId: Int,
    modifier: Modifier = Modifier,
) {
    if (burstId <= 0) return

    val progress = remember(burstId) { Animatable(0f) }
    val particles = remember(burstId) {
        val random = Random(burstId * 7919)
        List(72) {
            val angleDeg = random.nextFloat() * 140f - 160f // Upward fan (-160 to -20 deg)
            ConfettiParticle(
                angleRad = (angleDeg * PI / 180.0).toFloat(),
                speedFactor = 0.45f + random.nextFloat() * 0.85f,
                sizeDp = 7f + random.nextFloat() * 8f,
                color = ConfettiColors[random.nextInt(ConfettiColors.size)],
                shape = ConfettiShape.entries[random.nextInt(ConfettiShape.entries.size)],
                initialRotation = random.nextFloat() * 360f,
                rotationSpeed = (random.nextFloat() - 0.5f) * 720f,
                driftAmplitude = (random.nextFloat() - 0.5f) * 90f,
            )
        }
    }

    LaunchedEffect(burstId) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2400, easing = LinearEasing),
        )
    }

    val t = progress.value
    if (t >= 1f) return

    Canvas(modifier = modifier.fillMaxSize()) {
        val originX = size.width * 0.5f
        val originY = size.height * 0.62f
        val maxDistance = minOf(size.width, size.height) * 0.95f
        val gravity = size.height * 0.85f
        val alpha = (1f - (t - 0.65f).coerceAtLeast(0f) / 0.35f).coerceIn(0f, 1f)

        particles.forEach { p ->
            val vx = cos(p.angleRad) * maxDistance * p.speedFactor
            val vy = sin(p.angleRad) * maxDistance * p.speedFactor
            val x = originX + vx * t + sin(t * 9f) * p.driftAmplitude * t
            val y = originY + vy * t + 0.5f * gravity * t * t
            val pxSize = p.sizeDp * density
            val rotation = p.initialRotation + p.rotationSpeed * t
            val particleColor = p.color.copy(alpha = alpha)

            when (p.shape) {
                ConfettiShape.CIRCLE -> {
                    drawCircle(
                        color = particleColor,
                        radius = pxSize * 0.45f,
                        center = Offset(x, y),
                    )
                }
                ConfettiShape.RECTANGLE -> {
                    rotate(degrees = rotation, pivot = Offset(x, y)) {
                        drawRect(
                            color = particleColor,
                            topLeft = Offset(x - pxSize * 0.5f, y - pxSize * 0.35f),
                            size = Size(pxSize, pxSize * 0.7f),
                        )
                    }
                }
                ConfettiShape.RIBBON -> {
                    rotate(degrees = rotation, pivot = Offset(x, y)) {
                        drawRect(
                            color = particleColor,
                            topLeft = Offset(x - pxSize * 0.25f, y - pxSize * 0.7f),
                            size = Size(pxSize * 0.5f, pxSize * 1.4f),
                        )
                    }
                }
            }
        }
    }
}
