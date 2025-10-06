package com.bykv.vk.openvk.preload.geckox.utils;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: PiecemealSerialExecutor.java */
/* loaded from: classes.dex */
public class i implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private static volatile i f2260a;

    /* renamed from: b, reason: collision with root package name */
    private ExecutorService f2261b = com.bykv.vk.openvk.preload.geckox.b.a();

    private i() {
    }

    public static i a() {
        if (f2260a == null) {
            synchronized (i.class) {
                if (f2260a == null) {
                    f2260a = new i();
                }
            }
        }
        return f2260a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f2261b.execute(runnable);
    }
}
