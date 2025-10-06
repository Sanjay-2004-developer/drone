package com.applovin.exoplayer2.p024c;

/* renamed from: com.applovin.exoplayer2.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC0939a {

    /* renamed from: jF */
    private int f2276jF;

    public void clear() {
        this.f2276jF = 0;
    }

    /* renamed from: gX */
    public final boolean m3260gX() {
        return m3259bv(Integer.MIN_VALUE);
    }

    /* renamed from: gY */
    public final boolean m3261gY() {
        return m3259bv(4);
    }

    /* renamed from: gZ */
    public final boolean m3262gZ() {
        return m3259bv(1);
    }

    /* renamed from: ha */
    public final boolean m3263ha() {
        return m3259bv(268435456);
    }

    /* renamed from: bs */
    public final void m3256bs(int i2) {
        this.f2276jF = i2;
    }

    /* renamed from: bt */
    public final void m3257bt(int i2) {
        this.f2276jF = i2 | this.f2276jF;
    }

    /* renamed from: bu */
    public final void m3258bu(int i2) {
        this.f2276jF = (~i2) & this.f2276jF;
    }

    /* renamed from: bv */
    protected final boolean m3259bv(int i2) {
        return (this.f2276jF & i2) == i2;
    }
}
