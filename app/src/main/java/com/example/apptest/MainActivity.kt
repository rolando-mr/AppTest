package com.example.apptest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apptest.ui.theme.AppTestTheme
import org.mariuszgromada.math.mxparser.*
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTestTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var expr by remember { mutableStateOf("") }
    Column() {
        Row() {Text(text=expr) }
        Row(){
            ButtonCal({expr+="1"},text="1",Color.White,Color(0xFF6200EE))
            Spacer(modifier = Modifier.width(8.dp))
            ButtonCal({expr+="2"},text="2",Color.White,Color(0xFF6200EE))
            Spacer(modifier = Modifier.width(8.dp))
            ButtonCal({expr+="+"},text="+",Color.White,Color(0xFFF44336))
            Spacer(modifier = Modifier.width(8.dp))
            ButtonCal({expr=eval(expr)},text="=",Color.White,Color(0xFF00BCD4))


        }
        Row(){
            ButtonCal({expr+="("},text="(",Color.White,Color(0xFF6200EE))
            Spacer(modifier = Modifier.width(8.dp))
            ButtonCal({expr+=")"},text=")",Color.White,Color(0xFF6200EE))
            Spacer(modifier = Modifier.width(8.dp))
            ButtonCal({expr+="sqrt("},text="sqrt",Color.White,Color(0xFFF44336))
            ButtonCal({expr+="-"},text="-",Color.White,Color(0xFFF44336))
            Spacer(modifier = Modifier.width(8.dp))
            ButtonCal({expr=eval(expr)},text="=",Color.White,Color(0xFF00BCD4))


        }
    }
}
//Color(0xFF6200EE)
@Composable
fun ButtonCal(onClick: () -> Unit,text:String,contentColor:Color,containerColor :Color) {
    Button(onClick = onClick,
        colors = ButtonDefaults.buttonColors(contentColor =contentColor, containerColor = containerColor),){
        Text(text = text)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppTestTheme {
        Greeting()
    }
}

fun eval(expresion: String): String {
    val expression = Expression(expresion)
    return expression.calculate().toString()
}