package com.bytedance.sdk.openadsdk.p270l;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Vibrator;

/* compiled from: SensorHub.java */
/* renamed from: com.bytedance.sdk.openadsdk.l.j */
/* loaded from: classes2.dex */
public class C3115j {

    /* renamed from: a */
    public static AbstractC3106a f12889a;

    /* renamed from: b */
    protected static final float[] f12890b = new float[3];

    /* renamed from: c */
    protected static final float[] f12891c = new float[3];

    /* renamed from: d */
    protected static final float[] f12892d = new float[9];

    /* renamed from: e */
    protected static final float[] f12893e = new float[3];

    /* renamed from: f */
    private static SensorManager f12894f;

    /* renamed from: a */
    private static int m18005a(int i2) {
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) {
            return i2;
        }
        return 2;
    }

    /* renamed from: a */
    public static void m18010a(AbstractC3106a abstractC3106a) {
        f12889a = abstractC3106a;
    }

    /* renamed from: a */
    private static SensorManager m18006a(Context context) {
        if (f12894f == null) {
            synchronized (C3115j.class) {
                if (f12894f == null) {
                    f12894f = (SensorManager) context.getSystemService("sensor");
                }
            }
        }
        return f12894f;
    }

    /* renamed from: a */
    public static void m18009a(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            AbstractC3106a abstractC3106a = f12889a;
            if (abstractC3106a == null || !abstractC3106a.m17843h()) {
                return;
            }
            f12889a.m17828a(context, sensorEventListener, 1, m18005a(i2));
        } catch (Throwable th) {
            C3112g.m17887a("SensorHub", "startListenAccelerometer error", th);
        }
    }

    /* renamed from: b */
    public static void m18011b(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            AbstractC3106a abstractC3106a = f12889a;
            if (abstractC3106a == null || !abstractC3106a.m17843h()) {
                return;
            }
            f12889a.m17828a(context, sensorEventListener, 4, m18005a(i2));
        } catch (Throwable th) {
            C3112g.m17887a("SensorHub", "startListenGyroscope error", th);
        }
    }

    /* renamed from: c */
    public static void m18012c(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            AbstractC3106a abstractC3106a = f12889a;
            if (abstractC3106a == null || !abstractC3106a.m17843h()) {
                return;
            }
            f12889a.m17828a(context, sensorEventListener, 10, m18005a(i2));
        } catch (Throwable th) {
            C3112g.m17887a("SensorHub", "startListenLinearAcceleration error", th);
        }
    }

    /* renamed from: d */
    public static void m18013d(Context context, SensorEventListener sensorEventListener, int i2) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            AbstractC3106a abstractC3106a = f12889a;
            if (abstractC3106a == null || !abstractC3106a.m17843h()) {
                return;
            }
            f12889a.m17828a(context, sensorEventListener, 1, m18005a(i2));
            f12889a.m17828a(context, sensorEventListener, 2, m18005a(i2));
        } catch (Throwable th) {
            C3112g.m17887a("SensorHub", "startListenRotationVector err", th);
        }
    }

    /* renamed from: a */
    public static void m18008a(Context context, SensorEventListener sensorEventListener) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            m18006a(context).unregisterListener(sensorEventListener);
        } catch (Throwable th) {
            C3112g.m17887a("SensorHub", "stopListen error", th);
        }
    }

    /* renamed from: a */
    public static void m18007a(Context context, long j2) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j2);
    }
}
