package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BusinessCardLayout()
                }
            }
        }
    }
}

@Composable
fun BusinessCardLayout() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(colorResource(R.color.main_yellow))
    ) {
        BusinessCardContent(
            stringResource(R.string.name),
            stringResource(R.string.title),
            Modifier.weight(1f))
        BusinessCardBottom(
            stringResource(R.string.phone),
            stringResource(R.string.share),
            stringResource(R.string.email),
            Modifier.weight(0.2f))
    }
}


@Composable
fun BusinessCardContent(name: String, title: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.iz1etrsjgi0),
            contentDescription = null
        )
        Text(
            text = name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(4.dp)
        )
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(4.dp)
        )
    }
}

@Composable
fun BusinessCardBottom(phone: String, share: String, email: String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = modifier.padding()
    ) {
        Row {
            Icon(
                painter = painterResource(R.drawable.ic_phone_24dp),
                contentDescription = null,
                modifier = Modifier.padding(4.dp),
                tint = colorResource(R.color.black)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = phone,
                modifier = Modifier.padding(4.dp)
            )
        }
        Row {
            Icon(
                painter = painterResource(R.drawable.ic_share_24dp),
                contentDescription = null,
                modifier = Modifier.padding(4.dp),
                tint = colorResource(R.color.black)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = share,
                modifier = Modifier.padding(4.dp)
            )
        }
        Row {
            Icon(
                painter = painterResource(R.drawable.ic_mail_24dp),
                contentDescription = null,
                modifier = Modifier.padding(4.dp),
                tint = colorResource(R.color.black)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = email,
                modifier = Modifier.padding(4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCardLayout()
    }
}