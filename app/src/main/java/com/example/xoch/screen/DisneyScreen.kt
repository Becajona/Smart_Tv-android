package com.example.xoch.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.Text
import com.example.xoch.R

@Composable
fun DisneyScreen() {
    val context = LocalContext.current
    val url = "https://www.disneyplus.com/es-mx?cid=DSS-Search-Google-71700000121320687-&s_kwcid=AL!8468!3!754748099895!e!!g!!58700008843283906-p81439759161&gad_source=1&gad_campaignid=22187666395&gbraid=0AAAAACzWEUFR0sIOwX_16ajvLUoPRnS8b&gclid=CjwKCAjw4efDBhATEiwAaDBpbijjO7WDUplbLMjWWShcez16apcHtaScu429ACEWj0uZH276J6M95hoC0RUQAvD_BwE&gclsrc=aw.ds"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .clickable {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                context.startActivity(intent)
            },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.ds),
                contentDescription = "Disney+",
                modifier = Modifier.size(200.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Bienvenido a Disney+",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Haz clic en cualquier parte para abrir Disney+",
                fontSize = 16.sp,
                color = Color.LightGray
            )
        }
    }
}
