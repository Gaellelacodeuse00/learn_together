package com.example.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogether.ui.theme.LearnTogetherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = androidx.compose.ui.graphics.Color.White
            ) {
                LearnTogetherImage(
                    message1 = stringResource(R.string.title_text),
                    message2 = stringResource(R.string.paragraph1_text),
                    message3 = stringResource(R.string.paragraph2_text)
                )
            }
        }
    }
}


@Composable
fun LearnTogether( message1: String, message2 : String, message3 : String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ){
        Text(
            text = message1,
            fontSize = 24.sp,
            modifier = modifier.padding(16.dp)
        )
        Text(
            text = message2,
            modifier = modifier
                .padding(start = 16.dp, end = 16.dp)

        )
        Text(
            text = message3,
            modifier = modifier
                .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 16.dp)
        )
    }

}

@Composable
fun LearnTogetherImage(message1: String, message2: String, message3: String, modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.bg_compose_background)
    Column {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
        LearnTogether(
            message1 = message1,
            message2 = message2,
            message3 = message3
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LearnTogetherPreview() {
    LearnTogetherTheme {
        LearnTogetherImage(
            message1 = stringResource(R.string.title_text),
            message2 = stringResource(R.string.paragraph1_text),
            message3 = stringResource(R.string.paragraph2_text)
        )
    }
}

