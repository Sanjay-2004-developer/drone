package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class h implements SensorEventListener {

    /* renamed from: f, reason: collision with root package name */
    private static h f17091f;

    /* renamed from: a, reason: collision with root package name */
    private SensorManager f17092a;

    /* renamed from: b, reason: collision with root package name */
    private int f17093b;

    /* renamed from: c, reason: collision with root package name */
    private int f17094c = 0;

    /* renamed from: d, reason: collision with root package name */
    private float[] f17095d = new float[3];

    /* renamed from: e, reason: collision with root package name */
    private List f17096e = new ArrayList();

    private h(Context context) {
        this.f17092a = null;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            try {
                this.f17092a = (SensorManager) applicationContext.getSystemService("sensor");
            } catch (Throwable unused) {
            }
        }
    }

    public static h a(Context context) {
        if (f17091f == null) {
            synchronized (h.class) {
                if (f17091f == null) {
                    f17091f = new h(context);
                }
            }
        }
        return f17091f;
    }

    private synchronized void c() {
        try {
            SensorManager sensorManager = this.f17092a;
            if (sensorManager != null) {
                int i2 = this.f17093b - 1;
                this.f17093b = i2;
                if (i2 == 0) {
                    sensorManager.unregisterListener(this);
                }
            }
        } catch (Exception unused) {
        }
    }

    public void a() {
        String str;
        DecimalFormat decimalFormat;
        StringBuilder sb;
        double d2;
        try {
            try {
                synchronized (this) {
                    try {
                        SensorManager sensorManager = this.f17092a;
                        if (sensorManager != null) {
                            if (this.f17093b == 0) {
                                if (!this.f17092a.registerListener(this, sensorManager.getDefaultSensor(1), 3)) {
                                }
                            }
                            this.f17093b++;
                        }
                    } catch (Exception unused) {
                    }
                }
                synchronized (this) {
                    int i2 = 0;
                    while (this.f17094c == 0 && i2 < 10) {
                        i2++;
                        wait(100L);
                    }
                }
                decimalFormat = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat.format(this.f17095d[0]));
                sb.append(",");
                sb.append(decimalFormat.format(this.f17095d[1]));
                sb.append(",");
                d2 = this.f17095d[2];
            } catch (Throwable unused2) {
                decimalFormat = new DecimalFormat("0.0");
                sb = new StringBuilder();
                sb.append(decimalFormat.format(this.f17095d[0]));
                sb.append(",");
                sb.append(decimalFormat.format(this.f17095d[1]));
                sb.append(",");
                d2 = this.f17095d[2];
            }
            sb.append(decimalFormat.format(d2));
            str = sb.toString();
        } catch (Throwable unused3) {
            str = null;
        }
        c();
        this.f17094c = 0;
        if (str == null) {
            return;
        }
        this.f17096e.add(str);
        try {
            int size = this.f17096e.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f17096e.subList(size - 10, size));
                this.f17096e.clear();
                this.f17096e = arrayList;
            }
        } catch (Throwable unused4) {
        }
    }

    public synchronized String b() {
        String str = "";
        int size = this.f17096e.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return (String) this.f17096e.get(0);
        }
        try {
            List list = this.f17096e;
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
        this.f17095d = sensorEvent.values;
        this.f17094c = 1;
    }
}
