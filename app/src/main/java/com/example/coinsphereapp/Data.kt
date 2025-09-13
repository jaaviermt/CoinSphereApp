package com.example.coinsphereapp

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val BackgroundCol = androidx.compose.ui.graphics.Color(0xFF0B1020)
val SurfaceCol    = androidx.compose.ui.graphics.Color(0xFF151B2E)
val TextMain      = androidx.compose.ui.graphics.Color(0xFFE8ECF8)
val TextDim       = androidx.compose.ui.graphics.Color(0xFF9AA3B2)

data class Crypto(
    val name: String,
    val price: String,
    val imageRes: Int
)

val topCryptos = listOf(
    Crypto("Bitcoin", "$109,797.37", R.drawable.bitcoin),
    Crypto("Ethereum", "$4,321.21", R.drawable.ehereum),
    Crypto("Tether", "$1.0000", R.drawable.tether),
    Crypto("XRP", "$2.8100", R.drawable.xrp),
    Crypto("BNB", "$845.0000", R.drawable.bnb),
    Crypto("Solana", "$201.8500", R.drawable.solana),
    Crypto("USDC", "$0.9998", R.drawable.usdc),
    Crypto("Dogecoin", "$0.1320", R.drawable.dogecoin)
)

val Typography = Typography(
    titleLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp
    ),
    bodyLarge = androidx.compose.ui.text.TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    labelMedium = androidx.compose.ui.text.TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp
    ),
    bodySmall = androidx.compose.ui.text.TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    )
)
