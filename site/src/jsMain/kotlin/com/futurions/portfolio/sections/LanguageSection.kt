package com.futurions.portfolio.sections

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.foundation.layout.*
import com.varabyte.kobweb.compose.ui.*
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.components.forms.CheckedState.Companion.from
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.text.SpanText
import com.varabyte.kobweb.silk.style.animation.Keyframes
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Style

@Composable
fun LanguagesSection() {
    // --- Animation Keyframes ---
//    Style {
//
//        Keyframes("fadeRise") {
//            from {
//                property("opacity", "0")
//                property("transform", "translateY(30px)")
//            }
//            to {
//                property("opacity", "1")
//                property("transform", "translateY(0)")
//            }
//        }
//    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(topBottom = 80.px),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // --- Title ---
        SpanText(
            text = "🧠 Programming Languages",
            modifier = Modifier
                .fontSize(32.px)
                .fontWeight(com.varabyte.kobweb.compose.css.FontWeight.Bold)
                .color(Color.white)
                .padding(bottom = 40.px)
        )

        // --- Pyramid Layout ---
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.px)
        ) {

            // Row 1
            Row(modifier = Modifier.gap(24.px), horizontalArrangement = Arrangement.Center) {
                LanguageCardAnimated("Kotlin", "/tools/Kotlin.png", delay = 0)
                LanguageCardAnimated("Java", "/tools/java.png", delay = 200)
            }

            // Row 2
            Row(modifier = Modifier.gap(24.px), horizontalArrangement = Arrangement.Center) {
                LanguageCardAnimated("Python", "/tools/python.png", delay = 400)
            }

            // Row 3
            Row(modifier = Modifier.gap(24.px), horizontalArrangement = Arrangement.Center) {
                LanguageCardAnimated("Blueprint", "/tools/unreal_engine.png", delay = 600)
                LanguageCardAnimated("GDScript", "/tools/gd_script.png", delay = 800)
            }
        }
    }
}

@Composable
private fun LanguageCardAnimated(name: String, iconPath: String, delay: Int) {
    var hovered by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .width(160.px)
            .height(160.px)
            .borderRadius(16.px)
            .padding(20.px)
            .styleModifier {
                property(
                    "background",
                    "linear-gradient(145deg, rgba(255,255,255,0.05), rgba(0,0,0,0.3))"
                )
                property("border", "1px solid rgba(0,255,255,0.2)")
                property("backdrop-filter", "blur(6px)")
                property("transition", "all 0.3s ease")
                property("animation", "fadeRise 0.8s ease forwards")
                property("animation-delay", "${delay}ms")

                if (hovered) {
                    property("transform", "translateY(-8px) scale(1.05)")
                    property("border", "1.5px solid rgba(0,255,255,0.7)")
                    property("box-shadow", "0 0 30px rgba(0,255,255,0.5)")
                }
            }
            .onMouseEnter { hovered = true }
            .onMouseLeave { hovered = false },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(src = iconPath, description = name, modifier = Modifier.size(60.px))
        SpanText(
            text = name,
            modifier = Modifier
                .padding(top = 12.px)
                .fontSize(16.px)
                .color(Color.white)
                .fontWeight(com.varabyte.kobweb.compose.css.FontWeight.Medium)
        )
    }
}
