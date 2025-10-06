package com.mbridge.msdk.foundation.same.net;

import android.net.TrafficStats;
import android.os.SystemClock;

/* compiled from: BandWideUtil.java */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static long f13774a;

    /* renamed from: b, reason: collision with root package name */
    private static long f13775b;

    /* renamed from: c, reason: collision with root package name */
    private static long f13776c;

    private a() {
    }

    /* compiled from: BandWideUtil.java */
    /* renamed from: com.mbridge.msdk.foundation.same.net.a$a, reason: collision with other inner class name */
    private static class C0266a {

        /* renamed from: a, reason: collision with root package name */
        private static a f13777a = new a();
    }

    public static a a() {
        return C0266a.f13777a;
    }

    public final synchronized void b() {
        if (f13774a == 0) {
            f13774a = SystemClock.elapsedRealtime();
            f13776c = TrafficStats.getTotalRxBytes();
        }
    }

    public final synchronized void c() {
        if (f13774a != 0 && f13776c != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - f13774a;
            if (elapsedRealtime != 0) {
                try {
                    if (TrafficStats.getTotalRxBytes() != -1) {
                        long totalRxBytes = ((TrafficStats.getTotalRxBytes() - f13776c) * 1000) / elapsedRealtime;
                        if (totalRxBytes == 0) {
                            f13775b = 1L;
                        } else {
                            f13775b = totalRxBytes;
                        }
                    } else {
                        f13775b = 0L;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            d();
        }
    }

    public final synchronized void d() {
        f13776c = 0L;
        f13774a = 0L;
    }

    public final long e() {
        return f13775b;
    }
}
