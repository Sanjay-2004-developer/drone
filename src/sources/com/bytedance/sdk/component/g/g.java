package com.bytedance.sdk.component.g;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: TTFutureTask.java */
/* loaded from: classes2.dex */
public class g<V> extends FutureTask<V> implements Comparable<g<V>> {

    /* renamed from: a, reason: collision with root package name */
    private int f3999a;

    /* renamed from: b, reason: collision with root package name */
    private int f4000b;

    public g(Callable<V> callable, int i2, int i3) {
        super(callable);
        this.f3999a = i2 == -1 ? 5 : i2;
        this.f4000b = i3;
    }

    public g(Runnable runnable, V v, int i2, int i3) {
        super(runnable, v);
        this.f3999a = i2 == -1 ? 5 : i2;
        this.f4000b = i3;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        if (a() < gVar.a()) {
            return 1;
        }
        return a() > gVar.a() ? -1 : 0;
    }

    public int a() {
        return this.f3999a;
    }
}
