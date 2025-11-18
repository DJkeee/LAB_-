package com.example.lab_3

import androidx.core.graphics.toColorInt
import kotlin.random.Random

object ColorHelper {
    fun generateRandHexCode(): HexColor {
        val red = Random.nextInt(256)
        val green = Random.nextInt(256)
        val blue = Random.nextInt(256)
        return HexColor.create(red, green, blue)
    }

    fun generateDifferentHexColor(color: HexColor): HexColor {
        var newColor = generateRandHexCode()

        while (newColor.equals(color.colorCode)) {
            newColor = generateRandHexCode()
        }
        return newColor
    }

    fun toAndroidColorInt(color: HexColor): Int {
        return color.colorCode.toColorInt()
    }

    fun intToHex(colorInt: Int): String {
        val r = (colorInt shr 16) and 0xFF
        val g = (colorInt shr 8) and 0xFF
        val b = colorInt and 0xFF
        return String.format("#%02X%02X%02X", r, g, b)
    }
    public fun isValidHexColor(hex: String): Boolean {
        val hexPattern = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{8})\$".toRegex()
        return hex.matches(hexPattern)
    }
}
