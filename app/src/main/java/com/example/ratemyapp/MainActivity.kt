package com.example.ratemyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ratemyapp.ui.theme.RateMyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RateMyAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Rating(
                        stringResource(R.string.dev_name),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AppDescription(devName: String) {
    Text(
        text = stringResource(R.string.rate_app, devName),
        fontSize = 40.sp,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun Stars(rating: Int, setRating: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row {
            repeat(5) { index ->
                val starNumber = index + 1
                IconButton(onClick = { setRating(starNumber) }) {
                    Image(
                        painter = painterResource(
                            if (starNumber <= rating) R.drawable.yellow_star else R.drawable.empty_star
                        ),
                        contentDescription = null
                    )
                }
            }
        }
    }
}

@Composable
fun RatingText(rating: Int) {
    val ratingString = when (rating) {
        1 -> stringResource(R.string.one_star)
        2 -> stringResource(R.string.two_stars)
        3 -> stringResource(R.string.three_stars)
        4 -> stringResource(R.string.four_stars)
        else -> stringResource(R.string.five_stars)
    }
    Text(
        text = ratingString,
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun Rating(devName: String, modifier: Modifier = Modifier) {
    var rating by remember { mutableIntStateOf(1) }
    Row(
        modifier = modifier.fillMaxHeight(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AppDescription(devName)
            Stars(rating = rating, setRating = { rating = it })
            RatingText(rating = rating)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RatingPreview() {
    RateMyAppTheme {
        Rating(stringResource(R.string.dev_name))
    }
}