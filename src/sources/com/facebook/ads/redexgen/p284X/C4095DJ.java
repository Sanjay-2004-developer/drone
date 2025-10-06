package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.DJ */
/* loaded from: assets/audience_network.dex */
public final class C4095DJ implements InterfaceC5285Wm {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public C4095DJ(long j2, long j3, C4009Bg c4009Bg) {
        this.A04 = j3;
        this.A01 = c4009Bg.A02;
        this.A00 = c4009Bg.A00;
        if (j2 == -1) {
            this.A02 = -1L;
            this.A03 = C7963C.TIME_UNSET;
        } else {
            this.A02 = j2 - j3;
            this.A03 = A7z(j2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long j2) {
        long j3 = this.A02;
        if (j3 == -1) {
            return new C4011Bi(new C4013Bk(0L, this.A04));
        }
        int i2 = this.A01;
        long A0E = C4377Hx.A0E((((this.A00 * j2) / 8000000) / i2) * i2, 0L, j3 - i2);
        long j4 = this.A04 + A0E;
        long A7z = A7z(j4);
        C4013Bk seekPoint = new C4013Bk(A7z, j4);
        if (A7z < j2) {
            long j5 = this.A02;
            int i3 = this.A01;
            if (A0E != j5 - i3) {
                long j6 = i3 + j4;
                return new C4011Bi(seekPoint, new C4013Bk(A7z(j6), j6));
            }
        }
        return new C4011Bi(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5285Wm
    public final long A7z(long j2) {
        return ((Math.max(0L, j2 - this.A04) * 1000000) * 8) / this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return this.A02 != -1;
    }
}
