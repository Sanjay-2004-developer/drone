package com.mbridge.msdk.foundation.same.e;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: CommonTaskLoaderThreadPool.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f13761a;

    private static int a(int i2, String str) {
        try {
            int a2 = ac.a().a(str, i2);
            return a2 <= 0 ? i2 : a2;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return i2;
            }
            aa.d("CommonTaskLoaderThreadPool", e2.getMessage());
            return i2;
        }
    }

    public static ThreadPoolExecutor a() {
        if (f13761a == null) {
            int a2 = a(10, "c_t_l_t_p_c");
            int a3 = a(50, "c_t_l_t_p_m");
            int a4 = a(5, "c_t_l_t_p_t");
            int i2 = a3 < a2 ? a2 : a3;
            try {
                if (MBridgeConstans.DEBUG) {
                    aa.a("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor for core " + a2 + " max " + i2 + " timeout " + a4);
                }
                f13761a = new ThreadPoolExecutor(a2, i2, a4, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.e.c.1
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        Thread thread = new Thread(runnable);
                        thread.setName("mb-task-loader-thread");
                        return thread;
                    }
                }, new ThreadPoolExecutor.DiscardPolicy());
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    aa.b("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor failed ", e2);
                }
            }
        }
        if (f13761a == null) {
            int availableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
            f13761a = new ThreadPoolExecutor(availableProcessors, availableProcessors, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.e.c.1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("mb-task-loader-thread");
                    return thread;
                }
            }, new ThreadPoolExecutor.DiscardPolicy());
        }
        f13761a.allowCoreThreadTimeOut(true);
        return f13761a;
    }
}
