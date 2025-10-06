package com.bytedance.sdk.component.p189e.p190a.p195b;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;

/* compiled from: DBEventUtils.java */
/* renamed from: com.bytedance.sdk.component.e.a.b.a */
/* loaded from: classes2.dex */
public class C2444a {
    /* renamed from: a */
    public static long m12865a(int i2, Context context) {
        long m12867b = m12867b(i2, context);
        C2457c.m13041a("ad limit by memory:" + m12867b);
        return m12867b;
    }

    /* renamed from: b */
    private static long m12867b(int i2, Context context) {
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

    /* renamed from: a */
    public static boolean m12866a() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        return (m13189d == null || TextUtils.isEmpty(m13189d.mo12835a())) ? false : true;
    }

    /* renamed from: b */
    public static boolean m12868b() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        return (m13189d == null || TextUtils.isEmpty(m13189d.mo12836b())) ? false : true;
    }

    /* renamed from: c */
    public static boolean m12869c() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        return (m13189d == null || TextUtils.isEmpty(m13189d.mo12838d())) ? false : true;
    }

    /* renamed from: d */
    public static boolean m12870d() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        return (m13189d == null || TextUtils.isEmpty(m13189d.mo12839e())) ? false : true;
    }

    /* renamed from: e */
    public static boolean m12871e() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        return (m13189d == null || TextUtils.isEmpty(m13189d.mo12837c())) ? false : true;
    }

    /* renamed from: f */
    public static boolean m12872f() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        return (m13189d == null || TextUtils.isEmpty(m13189d.mo12840f())) ? false : true;
    }
}
