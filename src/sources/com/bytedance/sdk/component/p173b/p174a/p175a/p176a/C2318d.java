package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import com.bytedance.sdk.component.p173b.p174a.AbstractC2333d;
import com.bytedance.sdk.component.p173b.p174a.InterfaceC2322b;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: NetDispatcher.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.d */
/* loaded from: classes2.dex */
public class C2318d extends AbstractC2333d {

    /* renamed from: a */
    private ExecutorService f7923a;

    /* renamed from: b */
    private List<InterfaceC2322b> f7924b = new CopyOnWriteArrayList();

    /* renamed from: c */
    private List<InterfaceC2322b> f7925c = new CopyOnWriteArrayList();

    /* renamed from: d */
    private AtomicInteger f7926d = new AtomicInteger(64);

    public C2318d() {
        if (this.f7923a == null) {
            this.f7923a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.b.a.a.a.d.1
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

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2333d
    /* renamed from: b */
    public ExecutorService mo12320b() {
        return this.f7923a;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2333d
    /* renamed from: a */
    public void mo12319a(int i2) {
        this.f7926d.set(i2);
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2333d
    /* renamed from: c */
    public List<InterfaceC2322b> mo12321c() {
        return this.f7924b;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2333d
    /* renamed from: d */
    public List<InterfaceC2322b> mo12322d() {
        return this.f7925c;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.AbstractC2333d
    /* renamed from: a */
    public int mo12318a() {
        return this.f7926d.get();
    }
}
