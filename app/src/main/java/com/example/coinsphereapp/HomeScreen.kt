package com.example.coinsphereapp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundCol)
            .padding(16.dp)
    ) {
        Header()
        Spacer(modifier = Modifier.height(16.dp))
        InfoCards()
        Spacer(modifier = Modifier.height(24.dp))
        CryptoList()
    }
}

@Composable
fun Header() {
    Text(
        text = "CoinSphere",
        style = MaterialTheme.typography.titleLarge,
        color = TextMain,
        fontSize = 17.sp
    )
}

@Composable
fun InfoCards() {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        InfoCard(title = "Global Market Cap", value = "$2.18T")
        InfoCard(title = "Fear & Greed", value = "Neutral (54)")
        InfoCard(title = "Altcoin Season", value = "No")
    }
}

@Composable
fun InfoCard(title: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCol),
        elevation = CardDefaults.cardElevation(0.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, color = TextDim, fontSize = 11.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, color = TextMain, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun CryptoList() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "#     Name", color = TextDim, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Text(text = "Price", color = TextDim, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            itemsIndexed(topCryptos) { index, crypto ->
                CryptoItem(index + 1, crypto)
            }
        }
    }
}


@Composable
fun CryptoItem(index: Int, crypto: Crypto) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(SurfaceCol, RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = index.toString(),
                color = TextDim,
                fontSize = 14.sp,
                modifier = Modifier.width(24.dp)
            )
            Image(
                painter = painterResource(id = crypto.imageRes),
                contentDescription = crypto.name,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = crypto.name, color = TextMain, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        Text(text = crypto.price, color = TextMain, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    CoinSphereTheme {
        HomeScreen()
    }
}
