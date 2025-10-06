package com.cooingdv.rcufo.models;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;
import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public class GravityModel implements SensorEventListener {
    private Fragment fragment;
    private float[] gravity = new float[3];
    private boolean isGravityMode = false;
    private Sensor mSensor;
    private SensorManager mSensorManager;
    private OnOperationListener oListener;

    public interface OnOperationListener {
        void onChange(int i2, int i3);
    }

    public double getAxis(double d2) {
        return ((d2 / 10.0d) * 50.0d) + 50.0d;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    public GravityModel(Fragment fragment) {
        this.fragment = fragment;
        SensorManager sensorManager = (SensorManager) fragment.getActivity().getSystemService("sensor");
        this.mSensorManager = sensorManager;
        this.mSensor = sensorManager.getDefaultSensor(1);
    }

    public boolean registerSensorListener() {
        Sensor sensor = this.mSensor;
        if (sensor == null) {
            Log.e("error", "deveice not support Sensor.TYPE_ACCELEROMETER");
            return false;
        }
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager == null) {
            Log.e("error", "deveice not support SensorManager");
            return false;
        }
        sensorManager.registerListener(this, sensor, 1);
        this.isGravityMode = true;
        return true;
    }

    public void unRegisterListener() {
        this.isGravityMode = false;
        SensorManager sensorManager = this.mSensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    public void setOnOperationListener(OnOperationListener onOperationListener) {
        this.oListener = onOperationListener;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor != null && this.isGravityMode && sensorEvent.sensor.getType() == 1) {
            for (int i2 = 0; i2 < 3; i2++) {
                this.gravity[i2] = (sensorEvent.values[i2] * 0.8f) + (this.gravity[i2] * 0.2f);
            }
            if (this.oListener != null) {
                double axis = getAxis(getRealDistance(this.gravity[0] * 0.75f));
                this.oListener.onChange((int) getAxis(getRealDistance(this.gravity[1] * 0.75f)), (int) axis);
            }
        }
    }

    private double getRealDistance(float f2) {
        double abs = Math.abs(f2);
        if (abs >= 3.0d) {
            abs = abs <= 5.0d ? (((abs - 3.0d) / 1.5d) * 2.0d) + 3.0d : abs <= 6.700000286102295d ? (((abs - 4.5d) / 1.5d) * 5.0d) + 5.0d : 10.0d;
        }
        return abs * (f2 < 0.0f ? -1 : 1);
    }
}
