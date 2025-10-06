package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* compiled from: TimeStamp.java */
/* loaded from: classes2.dex */
public class ab {

    /* renamed from: a, reason: collision with root package name */
    public long f7664a;

    /* renamed from: b, reason: collision with root package name */
    private long f7665b;

    private ab(boolean z) {
        if (z) {
            d();
        }
    }

    public static ab a() {
        return new ab(true);
    }

    public static ab b() {
        return new ab(false);
    }

    public long c() {
        return SystemClock.elapsedRealtime() - this.f7665b;
    }

    public long a(ab abVar) {
        return Math.abs(abVar.f7665b - this.f7665b);
    }

    public void d() {
        this.f7664a = System.currentTimeMillis();
        this.f7665b = SystemClock.elapsedRealtime();
    }

    public boolean e() {
        return this.f7665b > 0;
    }

    public String toString() {
        return String.valueOf(this.f7664a);
    }
}
