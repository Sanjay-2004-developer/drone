package com.bytedance.sdk.component.p179d.p180a;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: ThreadPoolFactory.java */
/* renamed from: com.bytedance.sdk.component.d.a.c */
/* loaded from: classes2.dex */
public class C2352c {

    /* renamed from: a */
    private static final TimeUnit f8038a = TimeUnit.SECONDS;

    /* renamed from: a */
    public static ExecutorService m12488a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 2, 30L, f8038a, new LinkedBlockingQueue(), new ThreadFactoryC2350a("default"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
