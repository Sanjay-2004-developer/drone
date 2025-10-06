package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: assets/audience_network.dex */
public final class DJ implements InterfaceC1174Wm {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;

    public DJ(long j2, long j3, Bg bg) {
        this.A04 = j3;
        this.A01 = bg.A02;
        this.A00 = bg.A00;
        if (j2 == -1) {
            this.A02 = -1L;
            this.A03 = C.TIME_UNSET;
        } else {
            this.A02 = j2 - j3;
            this.A03 = A7z(j2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final long A6k() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final C0652Bi A7l(long j2) {
        long j3 = this.A02;
        if (j3 == -1) {
            return new C0652Bi(new C0654Bk(0L, this.A04));
        }
        int i2 = this.A01;
        long A0E = C0804Hx.A0E((((this.A00 * j2) / 8000000) / i2) * i2, 0L, j3 - i2);
        long j4 = this.A04 + A0E;
        long A7z = A7z(j4);
        C0654Bk seekPoint = new C0654Bk(A7z, j4);
        if (A7z < j2) {
            long j5 = this.A02;
            int i3 = this.A01;
            if (A0E != j5 - i3) {
                long j6 = i3 + j4;
                return new C0652Bi(seekPoint, new C0654Bk(A7z(j6), j6));
            }
        }
        return new C0652Bi(seekPoint);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1174Wm
    public final long A7z(long j2) {
        return ((Math.max(0L, j2 - this.A04) * 1000000) * 8) / this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final boolean A95() {
        return this.A02 != -1;
    }
}
