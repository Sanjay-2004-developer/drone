package com.mbridge.msdk.foundation.same.p343e;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: CommonTaskLoaderThreadPool.java */
/* renamed from: com.mbridge.msdk.foundation.same.e.c */
/* loaded from: classes3.dex */
public final class C7627c {

    /* renamed from: a */
    private static volatile ThreadPoolExecutor f20624a;

    /* renamed from: a */
    private static int m25748a(int i2, String str) {
        try {
            int m26213a = C7714ac.m26204a().m26213a(str, i2);
            return m26213a <= 0 ? i2 : m26213a;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return i2;
            }
            C7712aa.m26198d("CommonTaskLoaderThreadPool", e2.getMessage());
            return i2;
        }
    }

    /* renamed from: a */
    public static ThreadPoolExecutor m25749a() {
        if (f20624a == null) {
            int m25748a = m25748a(10, "c_t_l_t_p_c");
            int m25748a2 = m25748a(50, "c_t_l_t_p_m");
            int m25748a3 = m25748a(5, "c_t_l_t_p_t");
            int i2 = m25748a2 < m25748a ? m25748a : m25748a2;
            try {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26192a("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor for core " + m25748a + " max " + i2 + " timeout " + m25748a3);
                }
                f20624a = new ThreadPoolExecutor(m25748a, i2, m25748a3, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.e.c.1
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        Thread thread = new Thread(runnable);
                        thread.setName("mb-task-loader-thread");
                        return thread;
                    }
                }, new ThreadPoolExecutor.DiscardPolicy());
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor failed ", e2);
                }
            }
        }
        if (f20624a == null) {
            int availableProcessors = (Runtime.getRuntime().availableProcessors() * 2) + 1;
            f20624a = new ThreadPoolExecutor(availableProcessors, availableProcessors, 5L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.same.e.c.1
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable);
                    thread.setName("mb-task-loader-thread");
                    return thread;
                }
            }, new ThreadPoolExecutor.DiscardPolicy());
        }
        f20624a.allowCoreThreadTimeOut(true);
        return f20624a;
    }
}
