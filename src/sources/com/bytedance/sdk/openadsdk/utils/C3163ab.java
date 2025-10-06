package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* compiled from: TimeStamp.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.ab */
/* loaded from: classes2.dex */
public class C3163ab {

    /* renamed from: a */
    public long f13032a;

    /* renamed from: b */
    private long f13033b;

    private C3163ab(boolean z) {
        if (z) {
            m18269d();
        }
    }

    /* renamed from: a */
    public static C3163ab m18265a() {
        return new C3163ab(true);
    }

    /* renamed from: b */
    public static C3163ab m18266b() {
        return new C3163ab(false);
    }

    /* renamed from: c */
    public long m18268c() {
        return SystemClock.elapsedRealtime() - this.f13033b;
    }

    /* renamed from: a */
    public long m18267a(C3163ab c3163ab) {
        return Math.abs(c3163ab.f13033b - this.f13033b);
    }

    /* renamed from: d */
    public void m18269d() {
        this.f13032a = System.currentTimeMillis();
        this.f13033b = SystemClock.elapsedRealtime();
    }

    /* renamed from: e */
    public boolean m18270e() {
        return this.f13033b > 0;
    }

    public String toString() {
        return String.valueOf(this.f13032a);
    }
}
