package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: InitHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.l */
/* loaded from: classes2.dex */
public class C2926l {

    /* renamed from: a */
    public static volatile boolean f11195a = false;

    /* renamed from: e */
    public static long f11199e;

    /* renamed from: b */
    public static AtomicBoolean f11196b = new AtomicBoolean(false);

    /* renamed from: c */
    public static long f11197c = 0;

    /* renamed from: f */
    private static volatile int f11200f = 0;

    /* renamed from: d */
    public static float f11198d = 1.0f;

    /* renamed from: h */
    private static volatile Handler f11202h = null;

    /* renamed from: g */
    private static volatile HandlerThread f11201g = new HandlerThread("csj_init_handle", 10);

    static {
        f11201g.start();
        f11199e = System.currentTimeMillis();
    }

    /* renamed from: a */
    public static void m15959a(long j2) {
        f11199e = j2;
    }

    /* renamed from: a */
    public static long m15957a() {
        return f11199e;
    }

    /* renamed from: b */
    public static Handler m15960b() {
        if (f11201g == null || !f11201g.isAlive()) {
            synchronized (C2926l.class) {
                if (f11201g == null || !f11201g.isAlive()) {
                    f11201g = new HandlerThread("csj_init_handle", -1);
                    f11201g.start();
                    f11202h = new Handler(f11201g.getLooper());
                }
            }
        } else if (f11202h == null) {
            synchronized (C2926l.class) {
                if (f11202h == null) {
                    f11202h = new Handler(f11201g.getLooper());
                }
            }
        }
        return f11202h;
    }

    /* renamed from: c */
    public static Handler m15961c() {
        return new Handler(Looper.getMainLooper());
    }

    /* renamed from: d */
    public static int m15962d() {
        return f11200f;
    }

    /* renamed from: a */
    public static void m15958a(int i2) {
        f11200f = i2;
    }

    /* renamed from: e */
    public static boolean m15963e() {
        return m15962d() == 1;
    }

    /* renamed from: f */
    public static void m15964f() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f11197c <= WorkRequest.MIN_BACKOFF_MILLIS) {
            return;
        }
        f11197c = elapsedRealtime;
        C3162aa.m18251a(new AbstractRunnableC2513h("onSharedPreferenceChanged") { // from class: com.bytedance.sdk.openadsdk.core.l.1
            @Override // java.lang.Runnable
            public void run() {
                String m16972c = C3004o.m16972c(C2985o.m16723a());
                if (TextUtils.equals(m16972c, C3004o.f11929a)) {
                    return;
                }
                C3004o.m16961aj().mo16863a(6, true);
                C3004o.f11929a = m16972c;
            }
        });
    }
}
