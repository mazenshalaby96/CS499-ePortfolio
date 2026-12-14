package com.example.shalaby_mazen_modulesixsensorapp;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor proximitySensor;

    private TextView textSensorName;
    private TextView textSensorValue;
    private TextView textSensorStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textSensorName = findViewById(R.id.textSensorName);
        textSensorValue = findViewById(R.id.textSensorValue);
        textSensorStatus = findViewById(R.id.textSensorStatus);

        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);

        if (sensorManager != null) {
            proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
        }

        if (proximitySensor != null) {
            textSensorName.setText("Sensor: " + proximitySensor.getName());
        } else {
            textSensorName.setText("Sensor: Not available");
            textSensorStatus.setText("Status: Proximity sensor not supported.");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (proximitySensor != null) {
            sensorManager.registerListener(this, proximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        float value = event.values[0];

        textSensorValue.setText("Current Value: " + value);

        if (value == 0) {
            textSensorStatus.setText("Status: Object is near.");
        } else {
            textSensorStatus.setText("Status: Object is far.");
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}