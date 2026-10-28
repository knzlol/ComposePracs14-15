package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TextFieldDefaults.colors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainApp()
            }
        }
    }
}

val PoppinsFontFamily = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal), // Weight 400
    Font(R.font.poppins_medium, FontWeight.Medium),   // Weight 500
    Font(R.font.poppins_bold, FontWeight.Bold)       // Weight 700
)

@Composable
fun MainApp() {
    var screen by rememberSaveable { mutableStateOf(-1) }

    if (screen == -1 ){
        LaunchedEffect(Unit) {
            delay(2000)
            screen = 0
        }
        SplashScreen()
    } else {
        when (screen) {
            0 -> Onboarding1(
                onButtonClick = { screen = 1 }
            )
            1 -> Onboarding2(
                onButtonClick = { screen = 2 }
            )
            2 -> Onboarding3(
                onButtonClick = { screen = 3 }
            )
            3 -> CreateAccountScreen(
                onButtonClick = { screen = 4 },
                onSignInClick = { screen = 4 }
            )
            4 -> LoginScreen(
                onButtonClick = { screen = -1 },
                onSignUpClick = { screen = 3 }
            )
            else -> {}
        } }
}

@Composable
fun PageIndicator(selectedIndex: Int) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(3) { index ->
            val isSelected = selectedIndex == index
            Box(
                modifier = Modifier
                    .size(if (isSelected) 10.dp else 8.dp)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) colorResource(R.color.head_color)
                        else colorResource(R.color.head_color).copy(alpha = 0.3f)
                    )
            )
        }
    }
}

@Composable
fun MakeGradientButton(
    text: String,
    onClick: () -> Unit = {  }
) {
    Box (
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(Color(0xFFFF6480), Color(0xFFF22E63))
                    ),
                    shape = CircleShape)
                .width(210.dp).height(58.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            ),
            shape = CircleShape
        ) {
            Text(
                text,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
            )
        }
    }
}

@Composable
fun MakeTextField(label: String) {
    BasicTextField(
        value = "",
        onValueChange = { },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        decorationBox = { innerTextField ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding()
                ) {
                    Text(
                        text = label,
                        color = Color(0xFF030303),
                        fontFamily = PoppinsFontFamily,
                        fontSize = 12.sp
                    )
                    innerTextField()
                }

                HorizontalDivider(
                    thickness = 1.dp,
                    color = Color(0xFFFF5376)
                )
            }
        }
    )
}

@Composable
fun ConnectWith() {
    Column {
        Text(
            "Connect With:",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 12.sp,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = Color(0xFFFA5075)
        )

        Spacer(Modifier.height(7.dp))

        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Box (
                modifier = Modifier.background(
                    Color(0xFFF34A38),
                    shape = CircleShape
                ).width(35.dp).height(34.dp)
                    .clickable(onClick = { }),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.google),
                    modifier = Modifier.width(14.dp).height(9.dp),
                    contentDescription = "google",
                    tint = Color.Unspecified
                )
            }

            Spacer(Modifier.width(15.dp))

            Box (
                modifier = Modifier.background(
                    Color(0xFF2672CB),
                    shape = CircleShape
                ).width(35.dp).height(34.dp)
                    .clickable(onClick = { }),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.facebook),
                    modifier = Modifier.width(5.dp).height(10.dp),
                    contentDescription = "google",
                    tint = Color.Unspecified
                )
            }
        }
    }
}

@Composable
fun SplashScreen() {
    Column (
        modifier = Modifier.background(
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFFFF6480), Color(0xFFF22E63)))
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(274.dp))

        Icon(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "logo",
            tint = Color.Unspecified
        )

        Spacer(Modifier.height(266.dp).weight(1f))

        Icon(
            modifier = Modifier.align(Alignment.End).fillMaxWidth(),
            painter = painterResource(id = R.drawable.graphics),
            contentDescription = "logo",
            tint = Color.Unspecified
        )
    }
}

@Composable
fun Onboarding1(onButtonClick: () -> Unit) {

    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(164.dp))

        Box (
            modifier = Modifier
                .fillMaxWidth()
                .height(232.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Icon(
                painter = painterResource(id = R.drawable.onboarding_1),
                modifier = Modifier
                    .width(327.dp)
                    .height(232.dp),
                contentDescription = "play xbox image",
                tint = Color.Unspecified
            )
        }

        Spacer(Modifier.height(35.dp))

        Text(
            "Get Paid! Playing Video Game",
            modifier = Modifier.padding(start = 76.dp, end = 75.dp),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.head_color)
        )

        Spacer(Modifier.height(36.dp))

        Text(
            "Earn points and real cash when \nyou win a battle with no delay in cashing out",
            modifier = Modifier.padding(start = 76.dp, end = 75.dp),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.body_color)
        )

        Spacer(Modifier.weight(1f))

        Text(
            "Skip",
            modifier = Modifier.clickable(onClick = { onButtonClick() }),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = colorResource(R.color.head_color),
            textDecoration = TextDecoration.Underline,
        )

        Spacer(Modifier.height(71.dp))

        PageIndicator(selectedIndex = 0)

        Spacer(Modifier.height(45.dp))
    }
}

@Composable
fun Onboarding2(onButtonClick: () -> Unit) {

    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(163.dp))

        Box (
            modifier = Modifier
                .fillMaxWidth()
                .height(233.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Icon(
                painter = painterResource(id = R.drawable.onboarding_2),
                modifier = Modifier
                    .width(348.dp)
                    .height(233.dp),
                contentDescription = "play xbox image 2",
                tint = Color.Unspecified
            )
        }

        Spacer(Modifier.height(35.dp))

        Text(
            "Schedule Games With Friends",
            modifier = Modifier.padding(start = 76.dp, end = 75.dp),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.head_color)
        )

        Spacer(Modifier.height(36.dp))

        Text(
            "Easily create an upcoming \nevent and get ready for battle. Yeah! real combat fella.",
            modifier = Modifier.padding(start = 76.dp, end = 75.dp),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.body_color)
        )

        Spacer(Modifier.weight(1f))

        Text(
            "Skip",
            modifier = Modifier.clickable(onClick = { onButtonClick() }),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = colorResource(R.color.head_color),
            textDecoration = TextDecoration.Underline,
        )

        Spacer(Modifier.height(71.dp))

        PageIndicator(selectedIndex = 1)

        Spacer(Modifier.height(45.dp))
    }
}

@Composable
fun Onboarding3(onButtonClick: () -> Unit) {

    Column (
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(144.dp))

        Box (contentAlignment = Alignment.TopCenter) {
            Icon(
                painter = painterResource(id = R.drawable.onboarding_3),
                modifier = Modifier
                    .width(316.dp)
                    .height(294.dp)
                    .padding(end = 29.dp),
                contentDescription = "xbox chatting friends",
                tint = Color.Unspecified
            )

            Column {
                Spacer(Modifier.height(276.dp))

                Text(
                    "Text, Audio and Video Chat",
                    modifier = Modifier.padding(start = 76.dp, end = 75.dp),
                    fontFamily = PoppinsFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                    color = colorResource(R.color.head_color)
                )
            }
        }

        Spacer(Modifier.height(36.dp))

        Text(
            "Earn points and real cash when \nyou win a battle with no delay in cashing out",
            modifier = Modifier.padding(start = 76.dp, end = 75.dp),
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.body_color)
        )

        Spacer(Modifier.weight(1f))

        MakeGradientButton("Let's Combat!", { onButtonClick() })

        Spacer(Modifier.height(38.dp))

        PageIndicator(selectedIndex = 2)

        Spacer(Modifier.height(45.dp))
    }
}

@Composable
fun CreateAccountScreen(
    onButtonClick: () -> Unit,
    onSignInClick: () -> Unit
) {

    val scrollState = rememberScrollState()

    Column (
        modifier = Modifier.fillMaxWidth().verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(65.dp))

        Icon(
            painter = painterResource(id = R.drawable.create_account),
            modifier = Modifier
                .width(321.dp)
                .height(247.dp),
            contentDescription = "xbox chatting friends",
            tint = Color.Unspecified
        )

        Spacer(Modifier.height(26.dp))

        Text(
            "Create Account",
            modifier = Modifier.fillMaxWidth().padding(start = 52.dp),
            fontSize = 22.sp,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start,
            color = Color(0xFFFA5075)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "Hi, kindly fill in the form to proceed \n" +
                    "combat",
            modifier = Modifier.fillMaxWidth().padding(start = 52.dp),
            fontSize = 12.sp,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Start,
            color = Color(0xFF030303)
        )

        Spacer(Modifier.height(37.dp))

        Column(Modifier.padding(start = 52.dp, end = 60.dp)) {
            MakeTextField("Full name")

            Spacer(Modifier.height(24.dp))

            MakeTextField("User name")

            Spacer(Modifier.height(24.dp))

            Row {
                Box (modifier = Modifier.width(35.dp)) {
                    MakeTextField("+234")
                }

                Spacer(Modifier.width(18.dp))

                MakeTextField("Your Phone")
            }

            Spacer(Modifier.height(24.dp))

            MakeTextField("Email")

            Spacer(Modifier.height(24.dp))

            Box (contentAlignment = Alignment.CenterStart) {
                MakeTextField("Password")


                Row () {
                    Spacer(Modifier.weight(1f))

                    Icon(
                    painter = painterResource(R.drawable.visible),
                    modifier = Modifier.width(12.dp).height(8.dp),
                    contentDescription = "xbox chatting friends",
                    tint = Color.Unspecified
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Box {
                MakeTextField("Confirm Password")

                Row () {
                    Spacer(Modifier.weight(1f))

                    Icon(
                        painter = painterResource(R.drawable.visible),
                        modifier = Modifier.width(12.dp).height(8.dp),
                        contentDescription = "xbox chatting friends",
                        tint = Color.Unspecified
                    )
                }
            }

            Spacer(Modifier.height(44.dp))

            MakeGradientButton("Create Account", { onButtonClick() })

            Spacer(Modifier.height(23.dp))

            ConnectWith()

            Spacer(Modifier.height(24.dp))

            Text(
                "Already have an account?",
                modifier = Modifier.fillMaxWidth(),
                fontFamily = PoppinsFontFamily,
                textAlign = TextAlign.Center,
                color = Color(0xFF030303)
            )

            Text(
                "Login",
                modifier = Modifier.fillMaxWidth().clickable(onClick = { onSignInClick() }),
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color(0xFFFA5075)
            )

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
fun LoginScreen(
    onButtonClick: () -> Unit,
    onSignUpClick: () -> Unit
) {
    Column (
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(95.dp))

        Box (
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            Icon(
                painter = painterResource(R.drawable.login_screen),
                modifier = Modifier.width(323.dp).height(205.dp),
                contentDescription = "login screen image",
                tint = Color.Unspecified
            )
        }

        Spacer(Modifier.height(41.dp))

        Column(
            modifier = Modifier
                .padding(start = 52.dp, end = 60.dp)
        ) {
            Text(
                "Welcome Back!",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 22.sp,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start,
                color = Color(0xFFFA5075)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                "Hi, Kindly login to continue battle",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 12.sp,
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Start,
                color = Color(0xFF030303)
            )

            Spacer(Modifier.height(40.dp))
            
            MakeTextField("Email")

            Spacer(Modifier.height(24.dp))

            Box {
                MakeTextField("Password")

                Row {
                    Spacer(Modifier.weight(1f))

                    Icon(
                        painter = painterResource(R.drawable.visible),
                        modifier = Modifier.width(12.dp).height(8.dp),
                        contentDescription = "visible",
                        tint = Color.Unspecified
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                "Forgot Password?",
                modifier = Modifier.fillMaxWidth().clickable(onClick = { }),
                fontSize = 12.sp,
                fontFamily = PoppinsFontFamily,
                textAlign = TextAlign.End,
                color = Color(0xFF030303)
            )

            Spacer(Modifier.height(27.dp))

            MakeGradientButton("Let's Combat!", { onButtonClick() })

            Spacer(Modifier.height(23.dp))

            ConnectWith()

            Spacer(Modifier.height(24.dp))

            Text(
                "Don’t have an account?",
                modifier = Modifier.fillMaxWidth(),
                fontFamily = PoppinsFontFamily,
                textAlign = TextAlign.Center,
                color = Color(0xFF030303)
            )

            Text(
                "Create Account",
                modifier = Modifier.fillMaxWidth().clickable(onClick = { onSignUpClick() }),
                fontFamily = PoppinsFontFamily,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color(0xFFFA5075)
            )

            Spacer(Modifier.height(40.dp))
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
    }
}
