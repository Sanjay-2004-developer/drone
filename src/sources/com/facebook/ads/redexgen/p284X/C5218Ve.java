package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.Ve */
/* loaded from: assets/audience_network.dex */
public final class C5218Ve extends AbstractC39089z {
    public static final Object A09 = new Object();
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final Object A06;
    public final boolean A07;
    public final boolean A08;

    public C5218Ve(long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, Object obj) {
        this.A01 = j2;
        this.A05 = j3;
        this.A00 = j4;
        this.A03 = j5;
        this.A04 = j6;
        this.A02 = j7;
        this.A08 = z;
        this.A07 = z2;
        this.A06 = obj;
    }

    public C5218Ve(long j2, long j3, long j4, long j5, boolean z, boolean z2, Object obj) {
        this(C7963C.TIME_UNSET, C7963C.TIME_UNSET, j2, j3, j4, j5, z, z2, obj);
    }

    public C5218Ve(long j2, boolean z, boolean z2, Object obj) {
        this(j2, j2, 0L, 0L, z, z2, obj);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC39089z
    public final int A00() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC39089z
    public final int A01() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC39089z
    public final int A04(Object obj) {
        return A09.equals(obj) ? 0 : -1;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC39089z
    public final C39069x A0A(int i2, C39069x c39069x, boolean z) {
        C4336HI.A00(i2, 0, 1);
        Object uid = z ? A09 : null;
        return c39069x.A0B(null, uid, 0, this.A00, -this.A04);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC39089z
    public final C39079y A0D(int i2, C39079y c39079y, boolean z, long j2) {
        Object obj;
        C4336HI.A00(i2, 0, 1);
        if (z) {
            obj = this.A06;
        } else {
            obj = null;
        }
        long j3 = this.A02;
        boolean z2 = this.A07;
        if (z2 && j2 != 0) {
            long windowDefaultStartPositionUs = this.A03;
            if (windowDefaultStartPositionUs == C7963C.TIME_UNSET) {
                j3 = C7963C.TIME_UNSET;
            } else {
                j3 += j2;
                if (j3 > windowDefaultStartPositionUs) {
                    j3 = C7963C.TIME_UNSET;
                }
            }
        }
        return c39079y.A04(obj, this.A01, this.A05, this.A08, z2, j3, this.A03, 0, 0, this.A04);
    }
}
