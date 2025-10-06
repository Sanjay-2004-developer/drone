package com.mbridge.msdk.foundation.same.net;

import android.net.TrafficStats;
import android.os.SystemClock;

/* compiled from: BandWideUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.a */
/* loaded from: classes3.dex */
public final class C7632a {

    /* renamed from: a */
    private static long f20637a;

    /* renamed from: b */
    private static long f20638b;

    /* renamed from: c */
    private static long f20639c;

    private C7632a() {
    }

    /* compiled from: BandWideUtil.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.a$a */
    private static class a {

        /* renamed from: a */
        private static C7632a f20640a = new C7632a();
    }

    /* renamed from: a */
    public static C7632a m25764a() {
        return a.f20640a;
    }

    /* renamed from: b */
    public final synchronized void m25765b() {
        if (f20637a == 0) {
            f20637a = SystemClock.elapsedRealtime();
            f20639c = TrafficStats.getTotalRxBytes();
        }
    }

    /* renamed from: c */
    public final synchronized void m25766c() {
        if (f20637a != 0 && f20639c != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - f20637a;
            if (elapsedRealtime != 0) {
                try {
                    if (TrafficStats.getTotalRxBytes() != -1) {
                        long totalRxBytes = ((TrafficStats.getTotalRxBytes() - f20639c) * 1000) / elapsedRealtime;
                        if (totalRxBytes == 0) {
                            f20638b = 1L;
                        } else {
                            f20638b = totalRxBytes;
                        }
                    } else {
                        f20638b = 0L;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            m25767d();
        }
    }

    /* renamed from: d */
    public final synchronized void m25767d() {
        f20639c = 0L;
        f20637a = 0L;
    }

    /* renamed from: e */
    public final long m25768e() {
        return f20638b;
    }
}
