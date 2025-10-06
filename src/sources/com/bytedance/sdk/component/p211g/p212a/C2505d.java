package com.bytedance.sdk.component.p211g.p212a;

import com.bytedance.sdk.component.p211g.p212a.InterfaceC2504c;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: RecyclePool.java */
/* renamed from: com.bytedance.sdk.component.g.a.d */
/* loaded from: classes2.dex */
public class C2505d<T extends InterfaceC2504c> {

    /* renamed from: a */
    private int f8666a;

    /* renamed from: b */
    private BlockingQueue<T> f8667b = new LinkedBlockingQueue();

    /* renamed from: a */
    public static C2505d m13379a(int i2) {
        return new C2505d(i2);
    }

    private C2505d(int i2) {
        this.f8666a = i2;
    }

    /* renamed from: a */
    public T m13380a() {
        return this.f8667b.poll();
    }

    /* renamed from: a */
    public boolean m13381a(T t) {
        if (t == null) {
            return false;
        }
        t.mo13376a();
        if (this.f8667b.size() >= this.f8666a) {
            return false;
        }
        return this.f8667b.offer(t);
    }
}
