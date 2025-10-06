package com.bytedance.sdk.openadsdk.l;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;

/* compiled from: SensorHub.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static a f7521a;

    /* renamed from: b, reason: collision with root package name */
    protected static final float[] f7522b = new float[3];

    /* renamed from: c, reason: collision with root package name */
    protected static final float[] f7523c = new float[3];

    /* renamed from: d, reason: collision with root package name */
    protected static final float[] f7524d = new float[9];

    /* renamed from: e, reason: collision with root package name */
    protected static final float[] f7525e = new float[3];

    /* renamed from: f, reason: collision with root package name */
    private static SensorManager f7526f;

    private static int a(int i2) {
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) {
            return i2;
        }
        return 2;
    }

    public static void a(a aVar) {
        f7521a = aVar;
    }

    private static SensorManager a(Context context) {
        if (f7526f == null) {
            synchronized (j.class) {
                if (f7526f == null) {
                    f7526f = (SensorManager) context.getSystemService("sensor");
                }
            }
        }
        return f7526f;
    }

    public static void a(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            a aVar = f7521a;
            if (aVar == null || !aVar.h()) {
                return;
            }
            f7521a.a(context, sensorEventListener, 1, a(i2));
        } catch (Throwable th) {
            g.a("SensorHub", "startListenAccelerometer error", th);
        }
    }

    public static void b(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            a aVar = f7521a;
            if (aVar == null || !aVar.h()) {
                return;
            }
            f7521a.a(context, sensorEventListener, 4, a(i2));
        } catch (Throwable th) {
            g.a("SensorHub", "startListenGyroscope error", th);
        }
    }

    public static void c(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            a aVar = f7521a;
            if (aVar == null || !aVar.h()) {
                return;
            }
            f7521a.a(context, sensorEventListener, 10, a(i2));
        } catch (Throwable th) {
            g.a("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    public static void d(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            a aVar = f7521a;
            if (aVar == null || !aVar.h()) {
                return;
            }
            f7521a.a(context, sensorEventListener, 1, a(i2));
            f7521a.a(context, sensorEventListener, 2, a(i2));
        } catch (Throwable th) {
            g.a("SensorHub", "startListenRotationVector err", th);
        }
    }

    public static void a(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            a(context).unregisterListener(sensorEventListener);
        } catch (Throwable th) {
            g.a("SensorHub", "stopListen error", th);
        }
    }

    public static void a(Context context, long j2) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j2);
    }
}
