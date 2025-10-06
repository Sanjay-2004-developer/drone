package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: IOSerialExecutor.java */
/* loaded from: classes.dex */
public class e implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f2256a;

    /* renamed from: b, reason: collision with root package name */
    private ExecutorService f2257b = com.bykv.vk.openvk.preload.geckox.b.a();

    private e() {
    }

    public static e a() {
        if (f2256a == null) {
            synchronized (e.class) {
                if (f2256a == null) {
                    f2256a = new e();
                }
            }
        }
        return f2256a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f2257b.execute(runnable);
    }
}
