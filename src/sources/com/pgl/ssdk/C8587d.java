package com.pgl.ssdk;

import android.content.Context;
import java.lang.reflect.Method;

/* renamed from: com.pgl.ssdk.d */
/* loaded from: classes4.dex */
public class C8587d {

    /* renamed from: a */
    private static double f24654a = -1.0d;

    /* renamed from: a */
    public static String m29052a(Context context) {
        int i2;
        double d2 = f24654a;
        double d3 = 0.0d;
        if (d2 >= 0.0d) {
            i2 = (int) d2;
        } else {
            try {
                Class<?> cls = Class.forName("com.android.internal.os.PowerProfile");
                Object newInstance = cls.getConstructor(Context.class).newInstance(context);
                Method declaredMethod = cls.getDeclaredMethod("getAveragePower", String.class);
                declaredMethod.setAccessible(true);
                d3 = ((Double) declaredMethod.invoke(newInstance, "battery.capacity")).doubleValue();
            } catch (Throwable unused) {
            }
            f24654a = d3;
            i2 = (int) d3;
        }
        return Integer.toString(i2);
    }
}
