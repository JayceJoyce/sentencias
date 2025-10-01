package com.example.buscadorsentencias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign.Companion.Justify
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.buscadorsentencias.ui.theme.BuscadorSentenciasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BuscadorSentenciasTheme {
                ComposeTutorial(
                    modifier = Modifier
                )
            }
        }
    }
}

@Composable
fun ComposeTutorial(modifier: Modifier = Modifier) {//Cada elemento componible debe tener un parámetro opcional del tipo Modifier
    val banner = painterResource(id = R.drawable.bg_compose)
    Column(modifier = modifier.fillMaxWidth()) {
        Image(banner, contentDescription = null,contentScale = ContentScale.FillWidth)
        Icon(Icons.Filled.Call, contentDescription = null,tint = Color(red = 255, green = 165, blue = 0))
        Column (modifier= modifier.padding(16.dp)){
            Text(
                text = stringResource(R.string.jetpack_compose_tutorial),
                fontSize = 24.sp,
                modifier = modifier.padding(16.dp)
            )
            Text(
                stringResource(R.string.compose_subtext),
                fontSize = 16.sp,
                textAlign = Justify
            )
            Spacer(modifier = modifier.padding(16.dp))
            Text(
                stringResource(R.string.tutorial_resume),
                fontSize = 16.sp,
                textAlign = Justify,
                modifier = modifier.padding(top = 16.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BuscadorSentenciasTheme {
        ComposeTutorial(
            modifier = Modifier
        )
    }
}