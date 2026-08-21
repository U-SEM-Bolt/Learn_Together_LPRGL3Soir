package ci.pigier.learntogether

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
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
import ci.pigier.learntogether.ui.theme.LearnTogetherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogetherTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Learn(
                        m1 = stringResource(R.string.Title),
                        m2 = stringResource(R.string.compose_description),
                        m3 = stringResource(R.string.compose_tutorial),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
//La fonction qui contiendra les différents textes
@Composable
fun Texts(str1: String, str2: String, str3: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        Text(
            text = str1,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 16.dp)
        )
        Text(
            text = str2,
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 16.dp)

            )
        Text(
            text= str3,
            textAlign = TextAlign.Justify,
            modifier = Modifier
                .padding(top = 16.dp, bottom = 16.dp)
        )
    }
}
//La fonction qui contiendra l'image et les textes
@Composable
fun Learn(m1: String, m2: String, m3: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)

    Box(
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = image,
                contentDescription = null,
                contentScale = ContentScale.Fit
            )
            Texts(
                str1 = m1,
                str2 = m2,
                str3 = m3,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LearnPreview() {
    LearnTogetherTheme {
        Learn(stringResource(R.string.Title), stringResource(R.string.compose_description),
            stringResource(R.string.compose_tutorial))
    }
}