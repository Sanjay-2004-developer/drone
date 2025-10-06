package com.bytedance.sdk.component.e.a.e;

import java.util.UUID;

/* compiled from: TTRunnable.java */
/* loaded from: classes2.dex */
public abstract class e implements Comparable<e>, Runnable {

    /* renamed from: a, reason: collision with root package name */
    private int f3799a = 5;

    /* renamed from: b, reason: collision with root package name */
    private String f3800b = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());

    /* renamed from: c, reason: collision with root package name */
    private String f3801c;

    public e(String str) {
        this.f3801c = str;
    }

    public void a(int i2) {
        this.f3799a = i2;
    }

    public int a() {
        return this.f3799a;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        if (a() < eVar.a()) {
            return 1;
        }
        return a() >= eVar.a() ? -1 : 0;
    }
}
