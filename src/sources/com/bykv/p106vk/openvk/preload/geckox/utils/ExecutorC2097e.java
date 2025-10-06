package com.bykv.p106vk.openvk.preload.geckox.utils;

import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: IOSerialExecutor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.utils.e */
/* loaded from: classes.dex */
public class ExecutorC2097e implements Executor {

    /* renamed from: a */
    private static volatile ExecutorC2097e f6779a;

    /* renamed from: b */
    private ExecutorService f6780b = C2031b.m10961a();

    private ExecutorC2097e() {
    }

    /* renamed from: a */
    public static ExecutorC2097e m11064a() {
        if (f6779a == null) {
            synchronized (ExecutorC2097e.class) {
                if (f6779a == null) {
                    f6779a = new ExecutorC2097e();
                }
            }
        }
        return f6779a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6780b.execute(runnable);
    }
}
