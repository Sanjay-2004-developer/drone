package com.applovin.exoplayer2.p064m.p065a;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* renamed from: com.applovin.exoplayer2.m.a.d */
/* loaded from: classes.dex */
final class C1424d implements SensorEventListener {
    private boolean afq;
    private final float[] afr;
    private final float[] afs;
    private final float[] aft;
    private final float[] afu;
    private final Display afv;
    private final a[] afw;

    /* renamed from: com.applovin.exoplayer2.m.a.d$a */
    public interface a {
        /* renamed from: b */
        void m6143b(float[] fArr, float f2);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.afr, sensorEvent.values);
        m6139a(this.afr, this.afv.getRotation());
        float m6141c = m6141c(this.afr);
        m6142d(this.afr);
        m6140b(this.afr);
        m6138a(this.afr, m6141c);
    }

    /* renamed from: a */
    private void m6138a(float[] fArr, float f2) {
        for (a aVar : this.afw) {
            aVar.m6143b(fArr, f2);
        }
    }

    /* renamed from: b */
    private void m6140b(float[] fArr) {
        if (!this.afq) {
            C1423c.m6135a(this.aft, fArr);
            this.afq = true;
        }
        float[] fArr2 = this.afs;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.afs, 0, this.aft, 0);
    }

    /* renamed from: c */
    private float m6141c(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.afs);
        SensorManager.getOrientation(this.afs, this.afu);
        return this.afu[2];
    }

    /* renamed from: a */
    private void m6139a(float[] fArr, int i2) {
        if (i2 != 0) {
            int i3 = 129;
            int i4 = 1;
            if (i2 == 1) {
                i3 = 2;
                i4 = 129;
            } else if (i2 == 2) {
                i4 = 130;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException();
                }
                i3 = 130;
            }
            float[] fArr2 = this.afs;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.afs, i3, i4, fArr);
        }
    }

    /* renamed from: d */
    private static void m6142d(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }
}
