package com.mbridge.msdk.foundation.same.p341c;

import com.mbridge.msdk.foundation.tools.C7714ac;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ImageLoaderController.java */
/* renamed from: com.mbridge.msdk.foundation.same.c.g */
/* loaded from: classes3.dex */
public final class C7622g {

    /* renamed from: a */
    private static AtomicBoolean f20603a;

    /* renamed from: b */
    private static AtomicBoolean f20604b;

    /* renamed from: c */
    private static ThreadPoolExecutor f20605c;

    /* renamed from: a */
    public static boolean m25735a() {
        if (f20603a == null) {
            f20603a = new AtomicBoolean(C7714ac.m26204a().m26215a("u_i_l_l_n", true));
        }
        AtomicBoolean atomicBoolean = f20603a;
        return atomicBoolean != null && atomicBoolean.get();
    }

    /* renamed from: b */
    public static boolean m25736b() {
        if (f20604b == null) {
            f20604b = new AtomicBoolean(C7714ac.m26204a().m26215a("u_i_l_l_b_d", false));
        }
        AtomicBoolean atomicBoolean = f20604b;
        return atomicBoolean != null && atomicBoolean.get();
    }

    /* renamed from: c */
    public static ThreadPoolExecutor m25737c() {
        if (f20605c == null) {
            int availableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
            f20605c = new ThreadPoolExecutor(availableProcessors, availableProcessors, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.c.g.1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("mb-image-loader-thread");
                    return thread;
                }
            }, new ThreadPoolExecutor.DiscardPolicy());
        }
        f20605c.allowCoreThreadTimeOut(true);
        return f20605c;
    }
}
