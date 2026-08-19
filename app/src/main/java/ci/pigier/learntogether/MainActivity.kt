package ci.pigier.learntogether

import android.os.Bundle
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
            ImageScrean(
                title = stringResource(R.string.titre),
                parag1 = stringResource(R.string.paragraphe1),
                        parag2 = stringResource (R.string.paragraphe2)
            )
            }
        }
    }
@Composable
fun ImageScrean(title: String, parag1: String, parag2: String){
    Column (
        modifier = Modifier
            .statusBarsPadding()

    ) {
        Image(
            painter = painterResource(R.drawable.bg_compose_background),
            contentDescription = null
        )
        ArticleScrean(title = title, parag1 = parag1, parag2 =parag2)
    }
}
@Composable
fun ArticleScrean(title: String, parag1: String, parag2: String){
    Column {
        Text(
            text = title,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = parag1,
            Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            text = parag2,
            Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
    }
}
@Preview(showBackground = true,showSystemUi = true)
@Composable
fun GreetingPreview() {
    LearnTogetherTheme {
        ImageScrean(
            title = stringResource(R.string.titre),
            parag1 = stringResource(R.string.paragraphe1),
            parag2 = stringResource (R.string.paragraphe2)
        )
    }
}