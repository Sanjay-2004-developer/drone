package com.bytedance.sdk.component.e.a.b;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.i;

/* compiled from: DBEventUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static long a(int i2, Context context) {
        long b2 = b(i2, context);
        com.bytedance.sdk.component.e.a.c.c.a("ad limit by memory:" + b2);
        return b2;
    }

    private static long b(int i2, Context context) {
        if (context == null) {
            return i2;
        }
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        long maxMemory = (runtime.maxMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) - (runtime.totalMemory() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        if (maxMemory <= 0) {
            if (freeMemory <= 2) {
                return 1L;
            }
            if (freeMemory <= 10) {
                return Math.min(i2, 10);
            }
            return Math.min((freeMemory / 2) * 10, i2);
        }
        long j2 = ((freeMemory + maxMemory) - 10) / 2;
        if (j2 <= 2) {
            return 1L;
        }
        if (j2 <= 10) {
            return Math.min(i2, 10);
        }
        return Math.min(j2 * 10, i2);
    }

    public static boolean a() {
        e d2 = i.g().d();
        return (d2 == null || TextUtils.isEmpty(d2.a())) ? false : true;
    }

    public static boolean b() {
        e d2 = i.g().d();
        return (d2 == null || TextUtils.isEmpty(d2.b())) ? false : true;
    }

    public static boolean c() {
        e d2 = i.g().d();
        return (d2 == null || TextUtils.isEmpty(d2.d())) ? false : true;
    }

    public static boolean d() {
        e d2 = i.g().d();
        return (d2 == null || TextUtils.isEmpty(d2.e())) ? false : true;
    }

    public static boolean e() {
        e d2 = i.g().d();
        return (d2 == null || TextUtils.isEmpty(d2.c())) ? false : true;
    }

    public static boolean f() {
        e d2 = i.g().d();
        return (d2 == null || TextUtils.isEmpty(d2.f())) ? false : true;
    }
}
