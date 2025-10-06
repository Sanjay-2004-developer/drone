package com.applovin.exoplayer2.p024c;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.applovin.exoplayer2.c.h */
/* loaded from: classes.dex */
public final class C0946h {

    /* renamed from: pZ */
    public final int f2309pZ;

    /* renamed from: rO */
    public final String f2310rO;

    /* renamed from: rP */
    public final C1468v f2311rP;

    /* renamed from: rQ */
    public final C1468v f2312rQ;

    /* renamed from: rR */
    public final int f2313rR;

    public C0946h(String str, C1468v c1468v, C1468v c1468v2, int i2, int i3) {
        C1383a.checkArgument(i2 == 0 || i3 == 0);
        this.f2310rO = C1383a.m5793aR(str);
        this.f2311rP = (C1468v) C1383a.checkNotNull(c1468v);
        this.f2312rQ = (C1468v) C1383a.checkNotNull(c1468v2);
        this.f2309pZ = i2;
        this.f2313rR = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0946h c0946h = (C0946h) obj;
        return this.f2309pZ == c0946h.f2309pZ && this.f2313rR == c0946h.f2313rR && this.f2310rO.equals(c0946h.f2310rO) && this.f2311rP.equals(c0946h.f2311rP) && this.f2312rQ.equals(c0946h.f2312rQ);
    }

    public int hashCode() {
        return ((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f2309pZ) * 31) + this.f2313rR) * 31) + this.f2310rO.hashCode()) * 31) + this.f2311rP.hashCode()) * 31) + this.f2312rQ.hashCode();
    }
}
