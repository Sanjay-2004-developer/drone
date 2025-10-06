package com.ironsource.lifecycle.timer;

/* renamed from: com.ironsource.lifecycle.timer.b */
/* loaded from: classes3.dex */
public class C6938b {

    /* renamed from: a */
    protected long f15007a;

    /* renamed from: b */
    protected long f15008b;

    /* renamed from: c */
    protected long f15009c;

    /* renamed from: a */
    public long m20757a() {
        return Math.max(0L, this.f15007a - System.currentTimeMillis());
    }

    /* renamed from: a */
    public void m20758a(long j2) {
        this.f15007a = System.currentTimeMillis() + j2;
    }

    /* renamed from: b */
    public void m20759b() {
        this.f15007a = 0L;
        this.f15008b = 0L;
        this.f15009c = 0L;
    }

    /* renamed from: b */
    public void m20760b(long j2) {
        this.f15009c = j2;
        this.f15007a += j2 - this.f15008b;
    }

    /* renamed from: c */
    public void m20761c(long j2) {
        this.f15008b = j2;
        this.f15009c = 0L;
    }
}
