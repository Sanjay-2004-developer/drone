package com.pgl.ssdk.ces;

import android.content.Context;

/* renamed from: com.pgl.ssdk.ces.a */
/* loaded from: classes4.dex */
public final class C8581a {
    public static native Object meta(int i2, Context context, Object obj);

    public static Object njss(int i2, Object obj) {
        try {
            C8585e m29044c = C8585e.m29044c();
            if (m29044c != null) {
                return m29044c.m29045a(i2, obj);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
