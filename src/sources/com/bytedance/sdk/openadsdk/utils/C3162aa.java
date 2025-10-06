package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.p211g.C2511f;
import com.bytedance.sdk.openadsdk.core.C2926l;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: ThreadUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.aa */
/* loaded from: classes2.dex */
public class C3162aa {
    /* renamed from: a */
    public static ScheduledExecutorService m18250a() {
        return C2511f.m13411f();
    }

    /* renamed from: b */
    public static ExecutorService m18254b() {
        return C2511f.m13415j();
    }

    /* renamed from: c */
    public static ExecutorService m18257c() {
        return C2511f.m13407d();
    }

    /* renamed from: d */
    public static ExecutorService m18260d() {
        return C2511f.m13399b();
    }

    /* renamed from: e */
    public static boolean m18262e() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* renamed from: f */
    public static boolean m18263f() {
        return "csj_log".equals(Thread.currentThread().getName());
    }

    /* renamed from: a */
    public static void m18253a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (m18262e()) {
            runnable.run();
        } else {
            C2926l.m15961c().post(runnable);
        }
    }

    /* renamed from: a */
    public static void m18251a(AbstractRunnableC2513h abstractRunnableC2513h) {
        C2511f.m13395a(abstractRunnableC2513h);
    }

    /* renamed from: g */
    public static ExecutorService m18264g() {
        return C2511f.m13403c();
    }

    /* renamed from: b */
    public static void m18255b(AbstractRunnableC2513h abstractRunnableC2513h) {
        C2511f.m13401b(abstractRunnableC2513h);
    }

    /* renamed from: a */
    public static void m18252a(AbstractRunnableC2513h abstractRunnableC2513h, int i2) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        C2511f.m13397a(abstractRunnableC2513h, 5, i2);
    }

    /* renamed from: c */
    public static void m18258c(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        C2511f.m13405c(abstractRunnableC2513h);
    }

    /* renamed from: b */
    public static void m18256b(AbstractRunnableC2513h abstractRunnableC2513h, int i2) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        C2511f.m13402b(abstractRunnableC2513h, i2);
    }

    /* renamed from: d */
    public static void m18261d(AbstractRunnableC2513h abstractRunnableC2513h) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        C2511f.m13410e(abstractRunnableC2513h);
    }

    /* renamed from: c */
    public static void m18259c(AbstractRunnableC2513h abstractRunnableC2513h, int i2) {
        if (abstractRunnableC2513h == null) {
            return;
        }
        C2511f.m13406c(abstractRunnableC2513h, i2);
    }
}
