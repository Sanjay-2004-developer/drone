package com.bytedance.sdk.component.e.a.d.b;

/* compiled from: PolicyConfig.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f3797a;

    /* renamed from: b, reason: collision with root package name */
    private int f3798b;

    public int a() {
        return this.f3797a;
    }

    public int b() {
        return this.f3798b;
    }

    a(int i2, int i3, long j2) {
        if (i3 < i2) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.f3797a = i2;
        this.f3798b = i3;
    }

    public static a c() {
        return new a(1, 100, 172800000L);
    }

    public static a d() {
        return new a(1, 100, -1L);
    }

    public static a e() {
        return new a(3, 100, 172800000L);
    }
}
