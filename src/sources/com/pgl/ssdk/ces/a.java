package com.pgl.ssdk.ces;

import android.content.Context;

/* loaded from: classes4.dex */
public final class a {
    public static native Object meta(int i2, Context context, Object obj);

    public static Object njss(int i2, Object obj) {
        try {
            e c2 = e.c();
            if (c2 != null) {
                return c2.a(i2, obj);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
