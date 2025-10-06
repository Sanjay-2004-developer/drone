package com.applovin.impl.sdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.SessionTracker;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.sdk.utils.k */
/* loaded from: classes.dex */
public class C1802k implements SensorEventListener, AppLovinBroadcastManager.Receiver {
    private final Sensor aVL;
    private final a aVM;
    private float aVN;
    private final SensorManager afT;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.sdk.utils.k$a */
    public interface a {
        /* renamed from: tA */
        void mo6736tA();

        /* renamed from: tz */
        void mo6739tz();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    public C1802k(C1760n c1760n, a aVar) {
        this.sdk = c1760n;
        SensorManager sensorManager = (SensorManager) C1760n.getApplicationContext().getSystemService("sensor");
        this.afT = sensorManager;
        this.aVL = sensorManager.getDefaultSensor(1);
        this.aVM = aVar;
    }

    /* renamed from: Lm */
    public void m9698Lm() {
        this.afT.unregisterListener(this);
        this.afT.registerListener(this, this.aVL, (int) TimeUnit.MILLISECONDS.toMicros(50L));
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    /* renamed from: Ln */
    public void m9699Ln() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.afT.unregisterListener(this);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float max = Math.max(Math.min(sensorEvent.values[2] / 9.81f, 1.0f), -1.0f);
            float f2 = this.aVN;
            float f3 = (f2 * 0.5f) + (max * 0.5f);
            this.aVN = f3;
            if (f2 < 0.8f && f3 > 0.8f) {
                this.aVM.mo6736tA();
            } else {
                if (f2 <= -0.8f || f3 >= -0.8f) {
                    return;
                }
                this.aVM.mo6739tz();
            }
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.afT.unregisterListener(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            m9698Lm();
        }
    }
}
