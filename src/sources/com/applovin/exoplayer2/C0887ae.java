package com.applovin.exoplayer2;

import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.ae */
/* loaded from: classes.dex */
final class C0887ae {

    /* renamed from: de */
    public final long f1729de;

    /* renamed from: fE */
    public final InterfaceC1277p.a f1730fE;

    /* renamed from: fF */
    public final long f1731fF;

    /* renamed from: fG */
    public final long f1732fG;

    /* renamed from: fH */
    public final long f1733fH;

    /* renamed from: fI */
    public final boolean f1734fI;

    /* renamed from: fJ */
    public final boolean f1735fJ;

    /* renamed from: fK */
    public final boolean f1736fK;

    /* renamed from: fL */
    public final boolean f1737fL;

    C0887ae(InterfaceC1277p.a aVar, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = false;
        C1383a.checkArgument(!z4 || z2);
        C1383a.checkArgument(!z3 || z2);
        if (!z || (!z2 && !z3 && !z4)) {
            z5 = true;
        }
        C1383a.checkArgument(z5);
        this.f1730fE = aVar;
        this.f1731fF = j2;
        this.f1729de = j3;
        this.f1732fG = j4;
        this.f1733fH = j5;
        this.f1734fI = z;
        this.f1735fJ = z2;
        this.f1736fK = z3;
        this.f1737fL = z4;
    }

    /* renamed from: v */
    public C0887ae m2577v(long j2) {
        return j2 == this.f1731fF ? this : new C0887ae(this.f1730fE, j2, this.f1729de, this.f1732fG, this.f1733fH, this.f1734fI, this.f1735fJ, this.f1736fK, this.f1737fL);
    }

    /* renamed from: w */
    public C0887ae m2578w(long j2) {
        return j2 == this.f1729de ? this : new C0887ae(this.f1730fE, this.f1731fF, j2, this.f1732fG, this.f1733fH, this.f1734fI, this.f1735fJ, this.f1736fK, this.f1737fL);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0887ae c0887ae = (C0887ae) obj;
        return this.f1731fF == c0887ae.f1731fF && this.f1729de == c0887ae.f1729de && this.f1732fG == c0887ae.f1732fG && this.f1733fH == c0887ae.f1733fH && this.f1734fI == c0887ae.f1734fI && this.f1735fJ == c0887ae.f1735fJ && this.f1736fK == c0887ae.f1736fK && this.f1737fL == c0887ae.f1737fL && C1392ai.m5926r(this.f1730fE, c0887ae.f1730fE);
    }

    public int hashCode() {
        return ((((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f1730fE.hashCode()) * 31) + ((int) this.f1731fF)) * 31) + ((int) this.f1729de)) * 31) + ((int) this.f1732fG)) * 31) + ((int) this.f1733fH)) * 31) + (this.f1734fI ? 1 : 0)) * 31) + (this.f1735fJ ? 1 : 0)) * 31) + (this.f1736fK ? 1 : 0)) * 31) + (this.f1737fL ? 1 : 0);
    }
}
