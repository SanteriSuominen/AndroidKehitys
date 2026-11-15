
package com.example.mylaiterajapinnat

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                SensorScreen()
            }
        }
    }
}

@Composable
fun SensorScreen() {
    val context = LocalContext.current

    val sensorManager = remember(context) {
        context.getSystemService(Context.SENSOR_SERVICE)
                as SensorManager
    }

    val accelerometer = remember(sensorManager) {
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    }

    var x by remember { mutableFloatStateOf(0f) }
    var y by remember { mutableFloatStateOf(0f) }
    var z by remember { mutableFloatStateOf(0f) }

    DisposableEffect(sensorManager, accelerometer) {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                x = event.values[0]
                y = event.values[1]
                z = event.values[2]
            }

            override fun onAccuracyChanged(
                sensor: Sensor?,
                accuracy: Int
            ) {
            }
        }

        if (accelerometer != null) {
            sensorManager.registerListener(
                listener,
                accelerometer,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    val tilt = when {
        x > 2f -> "Kallistettu vasemmalle"
        x < -2f -> "Kallistettu oikealle"
        else -> "Suunnilleen suorassa"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Kiihtyvyysanturi",
            style = MaterialTheme.typography.headlineMedium
        )

        if (accelerometer == null) {
            Text("Laitteessa ei ole kiihtyvyysanturia.")
        } else {
            Text("Sensorin arvot:")

            Text("X: ${String.format(Locale.US, "%.2f", x)} m/s²")
            Text("Y: ${String.format(Locale.US, "%.2f", y)} m/s²")
            Text("Z: ${String.format(Locale.US, "%.2f", z)} m/s²")

            HorizontalDivider()

            Text(
                text = "Laitteen asento:",
                style = MaterialTheme.typography.titleMedium
            )
            Text(tilt)
        }

        HorizontalDivider()

        Button(
            onClick = {
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.tamk.fi")
                )

                try {
                    context.startActivity(intent)
                } catch (e: ActivityNotFoundException) {
                    Toast.makeText(
                        context,
                        "Selainta ei löytynyt",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {
            Text("Avaa TAMK-verkkosivu")
        }
    }
}
