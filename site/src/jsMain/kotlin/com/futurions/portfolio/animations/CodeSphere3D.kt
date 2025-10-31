package com.futurions.portfolio.animations

import androidx.compose.runtime.Composable
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.color
import com.varabyte.kobweb.compose.ui.modifiers.fontSize
import com.varabyte.kobweb.silk.components.text.SpanText
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Text
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.PI

@Composable
fun CodeSphere3D() {
    Box(CodeSphere3DStyle.toModifier()) {
        // You can replace these with tech icons (SVG / Images)
        SpanText(
            "Kotlin • Firebase • Jetpack • Compose • Dagger • Room • KMP",
            Modifier.color(Colors.White).fontSize(1.cssRem)
        )
    }
}
