package com.futurions.portfolio.components

import androidx.compose.runtime.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.css.*
import kotlin.math.*
import kotlinx.browser.window
import kotlinx.browser.document


import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.ui.Modifier
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.dom.Canvas
import org.w3c.dom.CanvasRenderingContext2D
import org.w3c.dom.HTMLCanvasElement
import kotlin.random.Random
import kotlin.time.Clock

@Composable
fun BinaryRainBackground() {
    Canvas(
        attrs = {
            id("binaryRainCanvas")
            style {
                property("position", "fixed")
                property("top", "0")
                property("left", "0")
                property("z-index", "-1")
                property("width", "100vw")
                property("height", "100vh")
                property("background", "black")
            }
        }
    )

    LaunchedEffect(Unit) {
        val canvas = document.getElementById("binaryRainCanvas") as HTMLCanvasElement
        val ctx = canvas.getContext("2d") as CanvasRenderingContext2D

        fun resizeCanvas() {
            canvas.width = window.innerWidth
            canvas.height = window.innerHeight
        }

        resizeCanvas()
        window.onresize = { resizeCanvas() }

        val fontSize = 14
        val columns = (canvas.width / fontSize)
        val drops = IntArray(columns) { Random.nextInt(canvas.height / fontSize) }

        window.setInterval({
            ctx.fillStyle = "rgba(0, 0, 0, 0.08)"
            ctx.fillRect(0.0, 0.0, canvas.width.toDouble(), canvas.height.toDouble())

            ctx.fillStyle = "#00FF00"
            ctx.font = "${fontSize}px monospace"

            for (i in drops.indices) {
                val text = if (Random.nextBoolean()) "0" else "1"
                val x = i * fontSize
                val y = drops[i] * fontSize
                ctx.fillText(text, x.toDouble(), y.toDouble())

                if (y > canvas.height && Random.nextDouble() > 0.975) {
                    drops[i] = 0
                } else {
                    drops[i]++
                }
            }
        }, 50)
    }
}


@Composable
fun AnimatedNetworkBackground1() {
    var canvasElement by remember { mutableStateOf<HTMLCanvasElement?>(null) }

    Canvas(
        attrs = {
            ref { element ->
                canvasElement = element
                onDispose { canvasElement = null }
            }
            style {
                property("position", "fixed")
                property("top", "0")
                property("left", "0")
                property("z-index", "-1")
                property("width", "100vw")
                property("height", "100vh")
            }
        }
    )

    LaunchedEffect(canvasElement) {
        val canvas = canvasElement ?: return@LaunchedEffect
        val ctx = canvas.getContext("2d") as CanvasRenderingContext2D

        fun resizeCanvas() {
            canvas.width = window.innerWidth
            canvas.height = window.innerHeight
        }

        resizeCanvas()
        window.onresize = { resizeCanvas() }

        val width = canvas.width.toDouble()
        val height = canvas.height.toDouble()

        val dots = MutableList(40) { randomDot(width, height) }
        val connectionDistance = 180.0

        fun animate() {
            ctx.clearRect(0.0, 0.0, width, height)

            dots.forEach { dot ->
                dot.x += dot.vx
                dot.y += dot.vy
                if (dot.x <= 0 || dot.x >= width) dot.vx *= -1
                if (dot.y <= 0 || dot.y >= height) dot.vy *= -1

                ctx.beginPath()
                ctx.arc(dot.x, dot.y, 2.5, 0.0, 2 * PI)
                ctx.fillStyle = "#00BFFF"
                ctx.fill()
            }

            for (i in dots.indices) {
                for (j in i + 1 until dots.size) {
                    val dx = dots[i].x - dots[j].x
                    val dy = dots[i].y - dots[j].y
                    val dist = sqrt(dx * dx + dy * dy)
                    if (dist < connectionDistance) {
                        val alpha = 1 - (dist / connectionDistance)
                        ctx.beginPath()
                        ctx.moveTo(dots[i].x, dots[i].y)
                        ctx.lineTo(dots[j].x, dots[j].y)
                        ctx.strokeStyle = "rgba(0,191,255,$alpha)"
                        ctx.lineWidth = 1.0
                        ctx.stroke()
                    }
                }
            }

            window.requestAnimationFrame { animate() }
        }

        animate()
    }
}

data class Dot(var x: Double, var y: Double, var vx: Double, var vy: Double)

fun randomDot(width: Double, height: Double): Dot {
    val random = Random.Default

    return Dot(
        x = random.nextDouble() * width,
        y = random.nextDouble() * height,
        vx = (random.nextDouble() - 0.5) * 1.5,
        vy = (random.nextDouble() - 0.5) * 1.5
    )
}







