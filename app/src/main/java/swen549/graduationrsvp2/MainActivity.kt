package swen549.graduationrsvp2

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import swen549.graduationrsvp2.ui.theme.GraduationRSVP2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GraduationRSVP2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GradScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GradScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Graduation Announcement!",
        fontSize = 50.sp,
        lineHeight = 55.sp,
        color = androidx.compose.ui.graphics.Color(125, 200, 125),
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GradScreenPreview() {
    GraduationRSVP2Theme {
        GradScreen()
    }
}