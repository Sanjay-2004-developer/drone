package com.applovin.exoplayer2;

/* renamed from: com.applovin.exoplayer2.u */
/* loaded from: classes.dex */
public final class C1451u extends RuntimeException {

    /* renamed from: dm */
    public final int f5291dm;

    /* renamed from: A */
    private static String m6477A(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }

    public C1451u(int i2) {
        super(m6477A(i2));
        this.f5291dm = i2;
    }
}
