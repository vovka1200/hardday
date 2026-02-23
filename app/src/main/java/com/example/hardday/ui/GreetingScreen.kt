package com.example.hardday.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hardday.AppInfo
import com.example.hardday.R
import com.example.hardday.ui.theme.HardDayTheme

@Preview
@Composable
fun GreetingScreen(onNavigateToLogin: () -> Unit = {}) {
    HardDayTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(contentAlignment = Alignment.Center) {
                Column(
                    modifier = Modifier.padding(1.dp, 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(25.dp)
                ) {
                    Logo()
                    Title(
                        text = stringResource(R.string.app_name)
                    )
                    LoginButton(onNavigateToLogin)
                }
            }
        }
    }
}

@Composable
fun Title(
    text: String,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = text,
            style = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
            )
        )
        val appInfo = AppInfo(versionName = "0.1.0")
        Text(text = appInfo.versionName)
    }

}

@Composable
fun LoginButton(
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Button(
            modifier = Modifier
                .width(200.dp)
                .height(50.dp),
            onClick = { onClick() },
        ) {
            Text(
                text = stringResource(R.string.log_in_button),
                fontSize = 20.sp,
            )
        }
    }
}

@Composable
fun Logo() {
    Box(
        modifier = Modifier
            .size(100.dp)
            .background(
                colorResource(id = R.color.ic_logo_background),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_logo_foreground),
            contentDescription = "Company Logo",
        )
    }
}