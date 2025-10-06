package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.BC */
/* loaded from: assets/audience_network.dex */
public final class C3983BC extends AbstractC5202VO {
    public float A00;
    public int A01;
    public int A02;
    public long A03;
    public final float A04;
    public final float A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final InterfaceC4289GX A0A;
    public final InterfaceC4339HL A0B;

    public C3983BC(TrackGroup trackGroup, int[] iArr, InterfaceC4289GX interfaceC4289GX, long j2, long j3, long j4, float f2, float f3, long j5, InterfaceC4339HL interfaceC4339HL) {
        super(trackGroup, iArr);
        this.A0A = interfaceC4289GX;
        this.A07 = j2 * 1000;
        this.A06 = j3 * 1000;
        this.A08 = 1000 * j4;
        this.A04 = f2;
        this.A05 = f3;
        this.A09 = j5;
        this.A0B = interfaceC4339HL;
        this.A00 = 1.0f;
        this.A01 = 1;
        this.A03 = C7963C.TIME_UNSET;
        this.A02 = A00(Long.MIN_VALUE);
    }

    private int A00(long j2) {
        long A62 = (long) (this.A0A.A62() * this.A04);
        int i2 = 0;
        for (int i3 = 0; i3 < super.A03; i3++) {
            if (j2 == Long.MIN_VALUE || !A00(i3, j2)) {
                if (Math.round(A6z(i3).A04 * this.A00) <= A62) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5202VO, com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final void A5P() {
        this.A03 = C7963C.TIME_UNSET;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final int A7n() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5202VO, com.facebook.ads.redexgen.p284X.InterfaceC4280GO
    public final void ACP(float f2) {
        this.A00 = f2;
    }
}
