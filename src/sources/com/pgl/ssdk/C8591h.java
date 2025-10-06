package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.pgl.ssdk.h */
/* loaded from: classes4.dex */
public final class C8591h implements SensorEventListener {

    /* renamed from: f */
    private static C8591h f24661f;

    /* renamed from: a */
    private SensorManager f24662a;

    /* renamed from: b */
    private int f24663b;

    /* renamed from: c */
    private int f24664c = 0;

    /* renamed from: d */
    private float[] f24665d = new float[3];

    /* renamed from: e */
    private List f24666e = new ArrayList();

    private C8591h(Context context) {
        this.f24662a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.f24662a = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static C8591h m29065a(Context context) {
        if (f24661f == null) {
            synchronized (C8591h.class) {
                if (f24661f == null) {
                    f24661f = new C8591h(context);
                }
            }
        }
        return f24661f;
    }

    /* renamed from: c */
    private synchronized void m29066c() {
        try {
            SensorManager sensorManager = this.f24662a;
            if (sensorManager != null) {
                int i2 = this.f24663b - 1;
                this.f24663b = i2;
                if (i2 == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m29067a() {
        String str;
        DecimalFormat decimalFormat;
        StringBuilder sb;
        double d2;
        try {
            try {
                synchronized (this) {
                    try {
                        SensorManager sensorManager = this.f24662a;
                        if (sensorManager != null) {
                            if (this.f24663b == 0) {
                                if (!this.f24662a.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                                }
                            }
                            this.f24663b++;
                        }
                    } catch (Exception unused) {
                    }
                }
                synchronized (this) {
                    int i2 = 0;
                    while (this.f24664c == 0 && i2 < 10) {
                        i2++;
                        wait(100L);
                    }
                }
                decimalFormat = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat.format(this.f24665d[0]));
                sb.append(",");
                sb.append(decimalFormat.format(this.f24665d[1]));
                sb.append(",");
                d2 = this.f24665d[2];
            } catch (Throwable unused2) {
                decimalFormat = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat.format(this.f24665d[0]));
                sb.append(",");
                sb.append(decimalFormat.format(this.f24665d[1]));
                sb.append(",");
                d2 = this.f24665d[2];
            }
            sb.append(decimalFormat.format(d2));
            str = sb.toString();
        } catch (Throwable unused3) {
            str = null;
        }
        m29066c();
        this.f24664c = 0;
        if (str == null) {
            return;
        }
        this.f24666e.add(str);
        try {
            int size = this.f24666e.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f24666e.subList(size - 10, size));
                this.f24666e.clear();
                this.f24666e = arrayList;
            }
        } catch (Throwable unused4) {
        }
    }

    /* renamed from: b */
    public synchronized String m29068b() {
        String str = "";
        int size = this.f24666e.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return (String) this.f24666e.get(0);
        }
        try {
            List list = this.f24666e;
            int i2 = size - 10;
            if (i2 <= 0) {
                i2 = 0;
            }
            List subList = list.subList(i2, size);
            for (int i3 = 0; i3 < subList.size(); i3++) {
                str = str + ((String) subList.get(i3)) + "|";
            }
            str = str.substring(0, str.length() - 1);
        } catch (Throwable unused) {
        }
        return str;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.f24665d = sensorEvent.values;
        this.f24664c = 1;
    }
}
