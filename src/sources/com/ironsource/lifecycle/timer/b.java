package com.ironsource.lifecycle.timer;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    protected long f9114a;

    /* renamed from: b, reason: collision with root package name */
    protected long f9115b;

    /* renamed from: c, reason: collision with root package name */
    protected long f9116c;

    public long a() {
        return Math.max(0L, this.f9114a - System.currentTimeMillis());
    }

    public void a(long j2) {
        this.f9114a = System.currentTimeMillis() + j2;
    }

    public void b() {
        this.f9114a = 0L;
        this.f9115b = 0L;
        this.f9116c = 0L;
    }

    public void b(long j2) {
        this.f9116c = j2;
        this.f9114a += j2 - this.f9115b;
    }

    public void c(long j2) {
        this.f9115b = j2;
        this.f9116c = 0L;
    }
}
