package com.bytedance.sdk.component.b.a.a.a;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NetDispatcher.java */
/* loaded from: classes2.dex */
public class d extends com.bytedance.sdk.component.b.a.d {

    /* renamed from: a, reason: collision with root package name */
    private ExecutorService f3281a;

    /* renamed from: b, reason: collision with root package name */
    private List<com.bytedance.sdk.component.b.a.b> f3282b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private List<com.bytedance.sdk.component.b.a.b> f3283c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    private AtomicInteger f3284d = new AtomicInteger(64);

    public d() {
        if (this.f3281a == null) {
            this.f3281a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.b.a.a.a.d.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.b.a.d
    public ExecutorService b() {
        return this.f3281a;
    }

    @Override // com.bytedance.sdk.component.b.a.d
    public void a(int i2) {
        this.f3284d.set(i2);
    }

    @Override // com.bytedance.sdk.component.b.a.d
    public List<com.bytedance.sdk.component.b.a.b> c() {
        return this.f3282b;
    }

    @Override // com.bytedance.sdk.component.b.a.d
    public List<com.bytedance.sdk.component.b.a.b> d() {
        return this.f3283c;
    }

    @Override // com.bytedance.sdk.component.b.a.d
    public int a() {
        return this.f3284d.get();
    }
}
