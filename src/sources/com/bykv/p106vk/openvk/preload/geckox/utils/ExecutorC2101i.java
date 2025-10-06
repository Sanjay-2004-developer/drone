package com.bykv.p106vk.openvk.preload.geckox.utils;

import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: PiecemealSerialExecutor.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.utils.i */
/* loaded from: classes.dex */
public class ExecutorC2101i implements Executor {

    /* renamed from: a */
    private static volatile ExecutorC2101i f6783a;

    /* renamed from: b */
    private ExecutorService f6784b = C2031b.m10961a();

    private ExecutorC2101i() {
    }

    /* renamed from: a */
    public static ExecutorC2101i m11068a() {
        if (f6783a == null) {
            synchronized (ExecutorC2101i.class) {
                if (f6783a == null) {
                    f6783a = new ExecutorC2101i();
                }
            }
        }
        return f6783a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6784b.execute(runnable);
    }
}
