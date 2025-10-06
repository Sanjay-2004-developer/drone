package com.applovin.exoplayer2.p023b;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.b.k */
/* loaded from: classes.dex */
public final class C0920k {

    /* renamed from: kM */
    public final int f2044kM;

    /* renamed from: kN */
    public final float f2045kN;

    public C0920k(int i2, float f2) {
        this.f2044kM = i2;
        this.f2045kN = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0920k c0920k = (C0920k) obj;
        return this.f2044kM == c0920k.f2044kM && Float.compare(c0920k.f2045kN, this.f2045kN) == 0;
    }

    public int hashCode() {
        return ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f2044kM) * 31) + Float.floatToIntBits(this.f2045kN);
    }
}
