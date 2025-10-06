package com.bytedance.sdk.component.g.a;

import com.bytedance.sdk.component.g.a.c;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: RecyclePool.java */
/* loaded from: classes2.dex */
public class d<T extends c> {

    /* renamed from: a, reason: collision with root package name */
    private int f3968a;

    /* renamed from: b, reason: collision with root package name */
    private BlockingQueue<T> f3969b = new LinkedBlockingQueue();

    public static d a(int i2) {
        return new d(i2);
    }

    private d(int i2) {
        this.f3968a = i2;
    }

    public T a() {
        return this.f3969b.poll();
    }

    public boolean a(T t) {
        if (t == null) {
            return false;
        }
        t.a();
        if (this.f3969b.size() >= this.f3968a) {
            return false;
        }
        return this.f3969b.offer(t);
    }
}
