package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: FastKVConfig.java */
/* renamed from: com.mbridge.msdk.foundation.tools.n */
/* loaded from: classes3.dex */
public final class C7739n {

    /* renamed from: a */
    static FastKV.InterfaceC7709b f21186a = new FastKV.InterfaceC7709b() { // from class: com.mbridge.msdk.foundation.tools.n.1
        @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC7709b
        /* renamed from: a */
        public final void mo26187a(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26195b("FastKVConfig", str + " " + str2);
            }
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC7709b
        /* renamed from: a */
        public final void mo26186a(String str, Exception exc) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26193a("FastKVConfig", str, exc);
            }
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.InterfaceC7709b
        /* renamed from: b */
        public final void mo26188b(String str, Exception exc) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("FastKVConfig", str, exc);
            }
        }
    };

    /* renamed from: b */
    static volatile Executor f21187b;

    private C7739n() {
    }

    /* renamed from: a */
    static Executor m26385a() {
        if (f21187b == null) {
            synchronized (C7739n.class) {
                if (f21187b == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(4, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.mbridge.msdk.foundation.tools.n.2
                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable) {
                            return new Thread(runnable, "mb-sp-handler");
                        }
                    }, new ThreadPoolExecutor.DiscardPolicy());
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    f21187b = threadPoolExecutor;
                }
            }
        }
        return f21187b;
    }
}
