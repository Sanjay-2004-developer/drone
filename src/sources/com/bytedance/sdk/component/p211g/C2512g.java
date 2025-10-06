package com.bytedance.sdk.component.p211g;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: TTFutureTask.java */
/* renamed from: com.bytedance.sdk.component.g.g */
/* loaded from: classes2.dex */
public class C2512g<V> extends FutureTask<V> implements Comparable<C2512g<V>> {

    /* renamed from: a */
    private int f8697a;

    /* renamed from: b */
    private int f8698b;

    public C2512g(Callable<V> callable, int i2, int i3) {
        super(callable);
        this.f8697a = i2 == -1 ? 5 : i2;
        this.f8698b = i3;
    }

    public C2512g(Runnable runnable, V v, int i2, int i3) {
        super(runnable, v);
        this.f8697a = i2 == -1 ? 5 : i2;
        this.f8698b = i3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2512g c2512g) {
        if (m13416a() < c2512g.m13416a()) {
            return 1;
        }
        return m13416a() > c2512g.m13416a() ? -1 : 0;
    }

    /* renamed from: a */
    public int m13416a() {
        return this.f8697a;
    }
}
