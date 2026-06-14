package com.example.a206720_jiazhu_izwan_project2

import com.google.firebase.firestore.FirebaseFirestore
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import kotlin.math.sqrt
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a206720_jiazhu_izwan_project2.HealthViewModel
import com.example.a206720_jiazhu_izwan_project2.ui.theme.AppAccentYellow
import com.example.a206720_jiazhu_izwan_project2.ui.theme.AppGrayText
import com.example.a206720_jiazhu_izwan_project2.ui.theme.HealthCardBlue
import com.example.a206720_jiazhu_izwan_project2.ui.theme.HealthCardRing
import com.example.a206720_jiazhu_izwan_project2.ui.theme.LightBlueCard
import com.example.a206720_jiazhu_izwan_project2.ui.theme.OrangeHighlight
import com.example.a206720_jiazhu_izwan_project2.ui.theme.WellTrackTheme

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Input : Screen("input")
    object Calculation : Screen("calculation")
    object Detail : Screen("detail")
    object Summary : Screen("summary")

    // Project 2 new screens
    object ApiData : Screen("api_data")
    object Sensor : Screen("sensor")
    object Cloud : Screen("cloud")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WellTrackTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Lab05App()
                }
            }
        }
    }
}

@Composable
fun Lab05App(healthViewModel: HealthViewModel = viewModel()) {
    val navController = rememberNavController()

    val goHome: () -> Unit = {
        navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Home.route) { inclusive = true }
        }
    }

    val goInput: () -> Unit = {
        navController.navigate(Screen.Input.route)
    }

    val goCalculation: () -> Unit = {
        navController.navigate(Screen.Calculation.route)
    }

    val goDetail: () -> Unit = {
        navController.navigate(Screen.Detail.route)
    }

    val goSummary: () -> Unit = {
        navController.navigate(Screen.Summary.route)
    }

    val goApiData: () -> Unit = {
        navController.navigate(Screen.ApiData.route)
    }

    val goSensor: () -> Unit = {
        navController.navigate(Screen.Sensor.route)
    }

    val goCloud: () -> Unit = {
        navController.navigate(Screen.Cloud.route)
    }

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onGoInput = goInput,
                onGoSummary = goSummary,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoHome = goHome,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.Input.route) {
            InputScreen(
                healthViewModel = healthViewModel,
                onGoCalculation = goCalculation,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.Calculation.route) {
            CalculationScreen(
                healthViewModel = healthViewModel,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.Detail.route) {
            DetailScreen(
                healthViewModel = healthViewModel,
                onGoSummary = goSummary,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.Summary.route) {
            SummaryScreen(
                healthViewModel = healthViewModel,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.ApiData.route) {
            ApiDataScreen(
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.Sensor.route) {
            SensorScreen(
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }

        composable(Screen.Cloud.route) {
            CloudScreen(
                healthViewModel = healthViewModel,
                onGoHome = goHome,
                onGoInput = goInput,
                onGoCalculation = goCalculation,
                onGoDetail = goDetail,
                onGoSummary = goSummary,
                onGoApiData = goApiData,
                onGoSensor = goSensor,
                onGoCloud = goCloud
            )
        }
    }
}

@Composable
fun HomeScreen(
    onGoInput: () -> Unit,
    onGoSummary: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoHome: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Project Name: A206720_JIAZHU_Izwan_Project2",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "SDG 3: Good Health and Well-Being",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Go to Input Screen",
            onClick = onGoInput
        )

        Spacer(modifier = Modifier.height(14.dp))

        Project2FeatureButtons(
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            AppCard(
                shape = RoundedCornerShape(20.dp),
                bg = LightBlueCard,
                elevation = 2.dp
            ) {
                Text(
                    text = "Home",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Health Problem",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Students often do not track water, sleep, and exercise consistently.",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    border = BorderStroke(8.dp, HealthCardRing)
                ) {
                    Box(
                        modifier = Modifier.size(110.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "8",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "screens",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Column {
                    InfoText("SDG", "3")
                    Spacer(modifier = Modifier.height(10.dp))
                    InfoText("App", "Room")
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        IndicatorDots()
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Routes",
                subtitle = "Defined",
                value = "8",
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "State",
                subtitle = "Managed",
                value = "DB",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Solution",
            subtitle = "This app keeps the original Room database feature and adds API data, accelerometer sensor input, and a cloud community screen for Project 2."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoCalculation,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Quick Go to Calculation", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoDetail,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Quick Go to Detail", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoSummary,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Quick Go to Summary", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "home",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

@Composable
fun InputScreen(
    healthViewModel: HealthViewModel,
    onGoCalculation: () -> Unit,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    var name by remember { mutableStateOf(healthViewModel.currentName) }
    var water by remember { mutableStateOf(healthViewModel.currentWater) }
    var sleep by remember { mutableStateOf(healthViewModel.currentSleep) }
    var exercise by remember { mutableStateOf(healthViewModel.currentExercise) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Form Input Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Save and Go Calculation",
            onClick = {
                healthViewModel.updateCurrentInput(name, water, sleep, exercise)
                onGoCalculation()
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = 6.dp
        ) {
            Text(
                text = "Input Health Record",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Enter your daily health information.",
                fontSize = 14.sp,
                color = AppGrayText
            )

            Spacer(modifier = Modifier.height(18.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = water,
                onValueChange = { water = it },
                label = { Text("Water Intake") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = sleep,
                onValueChange = { sleep = it },
                label = { Text("Sleep Hours") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = exercise,
                onValueChange = { exercise = it },
                label = { Text("Exercise Minutes") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = {
                    healthViewModel.updateCurrentInput(name, water, sleep, exercise)
                    onGoCalculation()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "Save and Go Calculation",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Name",
                subtitle = "Current",
                value = if (name.isBlank()) "-" else name,
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "Water",
                subtitle = "Current",
                value = if (water.isBlank()) "-" else water,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Input Tip",
            subtitle = "This screen updates temporary input using the ViewModel before saving to Room."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoHome,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Back to Home", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "input",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

@Composable
fun CalculationScreen(
    healthViewModel: HealthViewModel,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    val status = healthViewModel.calculateHealthStatus()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Calculation Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Go to Detail Screen",
            onClick = onGoDetail
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Processing Result",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Basic health evaluation",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                    border = BorderStroke(8.dp, HealthCardRing)
                ) {
                    Box(
                        modifier = Modifier.size(110.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "OK",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "status",
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        }
                    }
                }

                Column {
                    InfoText("Result", status)
                    Spacer(modifier = Modifier.height(10.dp))
                    InfoText("Data", "Processed")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Explanation",
            subtitle = "This screen processes the current input and prepares data before inserting into Room."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                healthViewModel.addRecord()
                onGoSummary()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Add Record and Go Summary", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "calculation",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

@Composable
fun DetailScreen(
    healthViewModel: HealthViewModel,
    onGoSummary: () -> Unit,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    val record = HealthRecord(
        name = healthViewModel.currentName,
        water = healthViewModel.currentWater,
        sleep = healthViewModel.currentSleep,
        exercise = healthViewModel.currentExercise
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Detail Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Go to Summary Screen",
            onClick = onGoSummary
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text(
                text = "Health Profile Detail",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text("Name: ${if (record.name.isBlank()) "-" else record.name}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Water Intake: ${if (record.water.isBlank()) "-" else record.water}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Sleep Hours: ${if (record.sleep.isBlank()) "-" else record.sleep}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Exercise Minutes: ${if (record.exercise.isBlank()) "-" else record.exercise}", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "Water",
                subtitle = "Detail",
                value = if (record.water.isBlank()) "-" else record.water,
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "Sleep",
                subtitle = "Detail",
                value = if (record.sleep.isBlank()) "-" else record.sleep,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoHome,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Back to Home", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "detail",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

@Composable
fun SummaryScreen(
    healthViewModel: HealthViewModel,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    val records by healthViewModel.records.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Summary List Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Back to Home",
            onClick = onGoHome
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Saved Record List",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Room database records",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            InfoText("Total Records", records.size.toString())
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (records.isEmpty()) {
            BottomCard(
                title = "No Record",
                subtitle = "No health record has been added yet."
            )
        } else {
            records.forEach { record ->
                AppCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Text(
                        text = "Name: ${record.name}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Water: ${record.water}", fontSize = 16.sp)
                    Text("Sleep: ${record.sleep}", fontSize = 16.sp)
                    Text("Exercise: ${record.exercise}", fontSize = 16.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoInput,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Add Another Record", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "summary",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}


@Composable
fun Project2FeatureButtons(
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        bg = LightBlueCard,
        elevation = 3.dp
    ) {
        Text(
            text = "Project 2 New Features",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Added on top of the original Lab 5 Room app: Web API, phone sensor, and cloud community screen.",
            fontSize = 14.sp,
            color = AppGrayText
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = onGoApiData,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Open API Data Screen", color = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onGoSensor,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Open Sensor Screen", color = Color.White)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onGoCloud,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Open Cloud Community Screen", color = Color.White)
        }
    }
}

@Composable
fun ApiDataScreen(
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    var apiTip by remember { mutableStateOf("Loading live health advice from the internet...") }
    var apiStatus by remember { mutableStateOf("Connecting") }
    var reloadKey by remember { mutableStateOf(0) }

    LaunchedEffect(reloadKey) {
        apiTip = fetchHealthAdviceFromApi()
        apiStatus = if (apiTip.startsWith("Unable")) "Failed" else "Loaded"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "API Data Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Reload Internet Data",
            onClick = {
                apiStatus = "Reloading"
                apiTip = "Loading live health advice from the internet..."
                reloadKey++
            }
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Live REST API",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "This page fetches dynamic data from a free public API.",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            InfoText("API Status", apiStatus)
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Internet Health Advice",
            subtitle = apiTip
        )

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Project 2 Requirement",
            subtitle = "This screen is used for the Web API pillar. For the final version, this can be replaced with Retrofit service code."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoSensor,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Next: Sensor Screen", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "api_data",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

@Composable
fun SensorScreen(
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    val context = LocalContext.current
    var xValue by remember { mutableStateOf("0.00") }
    var yValue by remember { mutableStateOf("0.00") }
    var zValue by remember { mutableStateOf("0.00") }
    var movementLevel by remember { mutableStateOf("Waiting") }
    var sensorStatus by remember { mutableStateOf("Checking") }

    DisposableEffect(Unit) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val x = event.values[0]
                val y = event.values[1]
                val z = event.values[2]
                val strength = sqrt((x * x + y * y + z * z).toDouble())

                xValue = "%.2f".format(x)
                yValue = "%.2f".format(y)
                zValue = "%.2f".format(z)

                movementLevel = when {
                    strength < 9.0 -> "Low movement"
                    strength < 12.0 -> "Normal movement"
                    else -> "High movement"
                }

                sensorStatus = "Working"
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                sensorStatus = "Accuracy changed"
            }
        }

        if (accelerometer != null) {
            sensorManager.registerListener(
                listener,
                accelerometer,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        } else {
            sensorStatus = "No accelerometer"
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Sensor Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Move Phone to Test Sensor",
            onClick = { }
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Accelerometer Sensor",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "This page reads real movement data from the phone hardware sensor.",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            InfoText("Sensor Status", sensorStatus)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallCard(
                title = "X Axis",
                subtitle = "Accelerometer",
                value = xValue,
                modifier = Modifier.weight(1f)
            )
            SmallCard(
                title = "Y Axis",
                subtitle = "Accelerometer",
                value = yValue,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        SmallCard(
            title = "Z Axis",
            subtitle = "Accelerometer",
            value = zValue,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Movement Result",
            subtitle = movementLevel
        )

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Project 2 Requirement",
            subtitle = "This screen is used for the hardware sensor pillar. It uses the device accelerometer."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoCloud,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Next: Cloud Community Screen", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))
        BottomNavBar(
            currentScreen = "sensor",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

@Composable
fun CloudScreen(
    healthViewModel: HealthViewModel,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    val records by healthViewModel.records.collectAsState()
    val latestRecord = records.firstOrNull()

    var uploadStatus by remember { mutableStateOf("Not uploaded yet") }
    val firestore = remember { FirebaseFirestore.getInstance() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        HeaderSection()
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Cloud Community Screen",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(14.dp))

        BigActionButton(
            text = "Back to Home",
            onClick = onGoHome
        )

        Spacer(modifier = Modifier.height(18.dp))

        AppCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            bg = HealthCardBlue,
            elevation = 6.dp
        ) {
            Text(
                text = "Firebase Firestore Area",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "This page uploads the latest Room health record to Firebase Firestore.",
                color = Color(0xFFEAF6FF),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            InfoText("Local Records", records.size.toString())
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (latestRecord == null) {
            BottomCard(
                title = "No Data to Sync",
                subtitle = "Add a Room record first, then this screen can send the latest record to Firebase Firestore."
            )
        } else {
            AppCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp)
            ) {
                Text(
                    text = "Latest Record Ready for Cloud",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text("Name: ${latestRecord.name}", fontSize = 16.sp)
                Text("Water: ${latestRecord.water}", fontSize = 16.sp)
                Text("Sleep: ${latestRecord.sleep}", fontSize = 16.sp)
                Text("Exercise: ${latestRecord.exercise}", fontSize = 16.sp)

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        val cloudRecord = hashMapOf(
                            "name" to latestRecord.name,
                            "water" to latestRecord.water,
                            "sleep" to latestRecord.sleep,
                            "exercise" to latestRecord.exercise,
                            "sdg" to "SDG 3: Good Health and Well-Being",
                            "appName" to "WellTrack",
                            "uploadedAt" to System.currentTimeMillis()
                        )

                        firestore.collection("community_health_records")
                            .add(cloudRecord)
                            .addOnSuccessListener { documentReference ->
                                uploadStatus = "Uploaded successfully. ID: ${documentReference.id}"
                            }
                            .addOnFailureListener { e ->
                                uploadStatus = "Upload failed: ${e.message}"
                            }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Upload Latest Record to Firebase", color = Color.White)
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = uploadStatus,
                    fontSize = 14.sp,
                    color = AppGrayText
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomCard(
            title = "Project 2 Requirement",
            subtitle = "This screen completes the Firebase Firestore cloud integration by uploading Room data to the cloud."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onGoSummary,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("View Room Summary", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        BottomNavBar(
            currentScreen = "cloud",
            onGoHome = onGoHome,
            onGoInput = onGoInput,
            onGoCalculation = onGoCalculation,
            onGoDetail = onGoDetail,
            onGoSummary = onGoSummary,
            onGoApiData = onGoApiData,
            onGoSensor = onGoSensor,
            onGoCloud = onGoCloud
        )
    }
}

suspend fun fetchHealthAdviceFromApi(): String {
    return withContext(Dispatchers.IO) {
        try {
            val response = URL("https://api.adviceslip.com/advice").readText()
            val json = JSONObject(response)
            json.getJSONObject("slip").getString("advice")
        } catch (e: Exception) {
            "Unable to load live API data. Please check INTERNET permission and network connection."
        }
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AppCard(
                shape = CircleShape,
                padding = 0.dp,
                bg = LightBlueCard
            ) {
                Box(
                    modifier = Modifier.size(56.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "AP",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = "WellTrack",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Project 2 Health App",
                    fontSize = 13.sp,
                    color = AppGrayText
                )
            }
        }

        AppCard(
            shape = CircleShape,
            padding = 0.dp
        ) {
            Box(
                modifier = Modifier.size(38.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🔔",
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun BigActionButton(
    text: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = AppAccentYellow),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
fun InfoText(label: String, value: String) {
    Text(
        text = label,
        color = Color.White,
        fontSize = 15.sp
    )
    Text(
        text = value,
        color = Color.White,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun IndicatorDots() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(4) { index ->
            Text(
                text = "●",
                color = if (index == 0) MaterialTheme.colorScheme.primary else Color.Gray,
                fontSize = 12.sp
            )
            if (index < 3) Spacer(modifier = Modifier.width(6.dp))
        }
    }
}

@Composable
fun SmallCard(
    title: String,
    subtitle: String,
    value: String,
    modifier: Modifier = Modifier
) {
    AppCard(
        modifier = modifier,
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle(title)
            Text(
                text = subtitle,
                color = AppGrayText,
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = value,
                color = OrangeHighlight,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BottomCard(
    title: String,
    subtitle: String
) {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            SectionTitle(title)
            Text(
                text = subtitle,
                fontSize = 14.sp,
                color = AppGrayText
            )
        }
    }
}

@Composable
fun BottomNavBar(
    currentScreen: String,
    onGoHome: () -> Unit,
    onGoInput: () -> Unit,
    onGoCalculation: () -> Unit,
    onGoDetail: () -> Unit,
    onGoSummary: () -> Unit,
    onGoApiData: () -> Unit,
    onGoSensor: () -> Unit,
    onGoCloud: () -> Unit
) {
    AppCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "Home",
                color = if (currentScreen == "home") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "home") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoHome() }
            )
            Text(
                text = "Input",
                color = if (currentScreen == "input") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "input") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoInput() }
            )
            Text(
                text = "Calc",
                color = if (currentScreen == "calculation") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "calculation") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoCalculation() }
            )
            Text(
                text = "Detail",
                color = if (currentScreen == "detail") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "detail") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoDetail() }
            )
            Text(
                text = "Summary",
                color = if (currentScreen == "summary") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "summary") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoSummary() }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text(
                text = "API",
                color = if (currentScreen == "api_data") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "api_data") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoApiData() }
            )
            Text(
                text = "Sensor",
                color = if (currentScreen == "sensor") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "sensor") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoSensor() }
            )
            Text(
                text = "Cloud",
                color = if (currentScreen == "cloud") MaterialTheme.colorScheme.primary else AppGrayText,
                fontWeight = if (currentScreen == "cloud") FontWeight.Bold else FontWeight.Normal,
                modifier = Modifier.clickable { onGoCloud() }
            )
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(22.dp),
    bg: Color = MaterialTheme.colorScheme.surface,
    elevation: Dp = 4.dp,
    padding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = bg),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {
        Column(
            modifier = Modifier.padding(padding),
            content = content
        )
    }
}