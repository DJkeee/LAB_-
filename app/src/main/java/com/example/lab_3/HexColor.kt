package com.example.lab_3

data class HexColor(val colorCode: String) {

    companion object {
        fun create(r: Int, g: Int, b: Int): HexColor {
            return HexColor(String.format("#%02X%02X%02X", r, g, b))
        }
    }
}