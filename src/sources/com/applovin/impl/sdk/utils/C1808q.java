package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.p103c.C1709b;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.utils.q */
/* loaded from: classes.dex */
public class C1808q implements SensorEventListener, AppLovinBroadcastManager.Receiver {
    private final int aVY;
    private final float aVZ;
    private final Sensor aWa;
    private final Sensor aWb;
    private float[] aWc;
    private float aWd;
    private final SensorManager afT;
    private final C1760n sdk;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    public C1808q(C1760n c1760n) {
        this.sdk = c1760n;
        SensorManager sensorManager = (SensorManager) C1760n.getApplicationContext().getSystemService("sensor");
        this.afT = sensorManager;
        this.aWa = sensorManager.getDefaultSensor(9);
        this.aWb = sensorManager.getDefaultSensor(4);
        this.aVY = ((Integer) c1760n.m9165a(C1709b.aOX)).intValue();
        this.aVZ = ((Float) c1760n.m9165a(C1709b.aOW)).floatValue();
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: Lq */
    public void m9845Lq() {
        this.afT.unregisterListener(this);
        if (((Boolean) this.sdk.m9107BP().m8715a(C1709b.aOT)).booleanValue()) {
            m9844a(this.aWa);
        }
        if (((Boolean) this.sdk.m9107BP().m8715a(C1709b.aOU)).booleanValue()) {
            m9844a(this.aWb);
        }
    }

    /* renamed from: a */
    private void m9844a(Sensor sensor) {
        try {
            this.afT.registerListener(this, sensor, (int) TimeUnit.MILLISECONDS.toMicros(this.aVY));
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("SensorDataManager", "Unable to register sensor listener", th);
            }
        }
    }

    /* renamed from: Lr */
    public float m9846Lr() {
        return this.aWd;
    }

    /* renamed from: Ls */
    public float m9847Ls() {
        if (this.aWc == null) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.acos(r0[2] / 9.81f));
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.aWc = sensorEvent.values;
        } else if (sensorEvent.sensor.getType() == 4) {
            float f2 = this.aWd * this.aVZ;
            this.aWd = f2;
            this.aWd = f2 + Math.abs(sensorEvent.values[0]) + Math.abs(sensorEvent.values[1]) + Math.abs(sensorEvent.values[2]);
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.afT.unregisterListener(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m9845Lq();
        }
    }
}
