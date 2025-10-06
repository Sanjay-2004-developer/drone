package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: InitHelper.java */
/* loaded from: classes2.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f6236a = false;

    /* renamed from: e, reason: collision with root package name */
    public static long f6240e;

    /* renamed from: b, reason: collision with root package name */
    public static AtomicBoolean f6237b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static long f6238c = 0;

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f6241f = 0;

    /* renamed from: d, reason: collision with root package name */
    public static float f6239d = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    private static volatile Handler f6243h = null;

    /* renamed from: g, reason: collision with root package name */
    private static volatile HandlerThread f6242g = new HandlerThread("csj_init_handle", 10);

    static {
        f6242g.start();
        f6240e = System.currentTimeMillis();
    }

    public static void a(long j2) {
        f6240e = j2;
    }

    public static long a() {
        return f6240e;
    }

    public static Handler b() {
        if (f6242g == null || !f6242g.isAlive()) {
            synchronized (l.class) {
                if (f6242g == null || !f6242g.isAlive()) {
                    f6242g = new HandlerThread("csj_init_handle", -1);
                    f6242g.start();
                    f6243h = new Handler(f6242g.getLooper());
                }
            }
        } else if (f6243h == null) {
            synchronized (l.class) {
                if (f6243h == null) {
                    f6243h = new Handler(f6242g.getLooper());
                }
            }
        }
        return f6243h;
    }

    public static Handler c() {
        return new Handler(Looper.getMainLooper());
    }

    public static int d() {
        return f6241f;
    }

    public static void a(int i2) {
        f6241f = i2;
    }

    public static boolean e() {
        return d() == 1;
    }

    public static void f() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f6238c <= WorkRequest.MIN_BACKOFF_MILLIS) {
            return;
        }
        f6238c = elapsedRealtime;
        com.bytedance.sdk.openadsdk.utils.aa.a(new com.bytedance.sdk.component.g.h("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.l.1
            @Override // java.lang.Runnable
            public void run() {
                String c2 = com.bytedance.sdk.openadsdk.core.settings.o.c(o.a());
                if (TextUtils.equals(c2, com.bytedance.sdk.openadsdk.core.settings.o.f6799a)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.settings.o.aj().a(6, true);
                com.bytedance.sdk.openadsdk.core.settings.o.f6799a = c2;
            }
        });
    }
}
