package com.mbridge.msdk.foundation.same.net;

/* compiled from: DefaultRetryPolicy.java */
/* loaded from: classes3.dex */
public final class b implements m {

    /* renamed from: a, reason: collision with root package name */
    private int f13791a;

    /* renamed from: b, reason: collision with root package name */
    private int f13792b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13793c;

    /* renamed from: d, reason: collision with root package name */
    private int f13794d;

    /* renamed from: e, reason: collision with root package name */
    private int f13795e;

    /* renamed from: f, reason: collision with root package name */
    private int f13796f;

    /* renamed from: g, reason: collision with root package name */
    private int f13797g;

    /* renamed from: h, reason: collision with root package name */
    private int f13798h;

    public b() {
        this(30000, 0);
    }

    public b(int i2, int i3) {
        this.f13794d = 2;
        this.f13795e = 0;
        this.f13796f = 0;
        this.f13797g = 0;
        this.f13798h = 0;
        this.f13791a = i2 <= 0 ? 30000 : i2;
        this.f13793c = i3;
    }

    public b(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f13794d = 2;
        this.f13795e = 0;
        this.f13796f = 0;
        this.f13797g = 0;
        this.f13798h = 0;
        this.f13795e = Math.max(i2, 0);
        this.f13796f = Math.max(i3, 0);
        this.f13797g = Math.max(i4, 0);
        this.f13798h = Math.max(i5, 0);
        this.f13793c = Math.max(i6, 0);
        this.f13794d = i7;
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final int a() {
        return this.f13793c;
    }

    public b(int i2, int i3, int i4, int i5, int i6) {
        this.f13794d = 2;
        this.f13795e = 0;
        this.f13796f = 0;
        this.f13797g = 0;
        this.f13798h = 0;
        this.f13795e = Math.max(i2, 0);
        this.f13796f = Math.max(i3, 0);
        this.f13797g = Math.max(i4, 0);
        this.f13798h = Math.max(i5, 0);
        this.f13793c = Math.max(i6, 0);
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final int b() {
        return this.f13791a;
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final boolean a(com.mbridge.msdk.foundation.same.net.b.a aVar) {
        int i2 = this.f13792b + 1;
        this.f13792b = i2;
        return i2 <= this.f13793c;
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final int c() {
        return this.f13795e;
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final int d() {
        return this.f13796f;
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final int e() {
        return this.f13797g;
    }

    @Override // com.mbridge.msdk.foundation.same.net.m
    public final int f() {
        return this.f13798h;
    }
}
