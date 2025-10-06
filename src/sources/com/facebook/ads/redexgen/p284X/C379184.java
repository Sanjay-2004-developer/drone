package com.facebook.ads.redexgen.p284X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* renamed from: com.facebook.ads.redexgen.X.84 */
/* loaded from: assets/audience_network.dex */
public class C379184 implements SensorEventListener {
    public C379184() {
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] unused = C379386.A0A = sensorEvent.values;
        C379386.A06();
    }
}
