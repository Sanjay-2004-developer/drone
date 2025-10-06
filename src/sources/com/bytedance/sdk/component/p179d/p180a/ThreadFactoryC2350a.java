package com.bytedance.sdk.component.p179d.p180a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DefaultThreadFactory.java */
/* renamed from: com.bytedance.sdk.component.d.a.a */
/* loaded from: classes2.dex */
public class ThreadFactoryC2350a implements ThreadFactory {

    /* renamed from: a */
    private final ThreadGroup f8035a;

    /* renamed from: b */
    private final AtomicInteger f8036b = new AtomicInteger(1);

    public ThreadFactoryC2350a(String str) {
        this.f8035a = new ThreadGroup("tt_img_" + str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f8035a, runnable, "tt_img_" + this.f8036b.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
