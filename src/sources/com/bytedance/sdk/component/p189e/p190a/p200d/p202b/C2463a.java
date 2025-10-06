package com.bytedance.sdk.component.p189e.p190a.p200d.p202b;

/* compiled from: PolicyConfig.java */
/* renamed from: com.bytedance.sdk.component.e.a.d.b.a */
/* loaded from: classes2.dex */
public class C2463a {

    /* renamed from: a */
    private int f8495a;

    /* renamed from: b */
    private int f8496b;

    /* renamed from: a */
    public int m13102a() {
        return this.f8495a;
    }

    /* renamed from: b */
    public int m13103b() {
        return this.f8496b;
    }

    C2463a(int i2, int i3, long j2) {
        if (i3 < i2) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.f8495a = i2;
        this.f8496b = i3;
    }

    /* renamed from: c */
    public static C2463a m13099c() {
        return new C2463a(1, 100, 172800000L);
    }

    /* renamed from: d */
    public static C2463a m13100d() {
        return new C2463a(1, 100, -1L);
    }

    /* renamed from: e */
    public static C2463a m13101e() {
        return new C2463a(3, 100, 172800000L);
    }
}
