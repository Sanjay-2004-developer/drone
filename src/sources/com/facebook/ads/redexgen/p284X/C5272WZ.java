package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.WZ */
/* loaded from: assets/audience_network.dex */
public class C5272WZ implements InterfaceC4049CT, InterfaceC4012Bj {
    public static String[] A05 = {"RxrevBHwZunvWtoC5v6V", "BM7NoIYIDKALVkWYBFUm4mgKfD4surZT", "wT545zonAETVeqcNIpSLQKDSBA4psZtT", "O6YerNOVuBIV8g4cn8DH", "f7xxxnJira03VIlY2bxNtwSQeXyrwxct", "8kRv9b0m26r6Uh6XKMOB9WasCMU5o07v", "0W8GSaK37PxtOyOV4bIEUVoiYe2UqjRN", "TYUMHNguvpgJeUJ5Wme9D9z4"};
    public long A00 = -1;
    public long A01 = -1;
    public long[] A02;
    public long[] A03;
    public final /* synthetic */ C5271WY A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final C4011Bi A7l(long j2) {
        int A0B = C4377Hx.A0B(this.A02, this.A04.A04(j2), true, true);
        long A03 = this.A04.A03(this.A02[A0B]);
        C4013Bk c4013Bk = new C4013Bk(A03, this.A00 + this.A03[A0B]);
        if (A03 < j2) {
            long[] jArr = this.A02;
            if (A0B != jArr.length - 1) {
                return new C4011Bi(c4013Bk, new C4013Bk(this.A04.A03(jArr[A0B + 1]), this.A00 + this.A03[A0B + 1]));
            }
        }
        return new C4011Bi(c4013Bk);
    }

    public C5272WZ(C5271WY c5271wy) {
        this.A04 = c5271wy;
    }

    public final void A00(long j2) {
        this.A00 = j2;
    }

    public final void A01(C4361Hh c4361Hh) {
        c4361Hh.A0Z(1);
        int length = c4361Hh.A0G();
        int i2 = length / 18;
        this.A02 = new long[i2];
        this.A03 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.A02[i3] = c4361Hh.A0L();
            this.A03[i3] = c4361Hh.A0L();
            c4361Hh.A0Z(2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4049CT
    public final InterfaceC4012Bj A4i() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final long A6k() {
        C4348HU c4348hu;
        c4348hu = this.A04.A01;
        return c4348hu.A01();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4012Bj
    public final boolean A95() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4049CT
    public final long AEA(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        long j2 = this.A01;
        if (j2 < 0) {
            return -1L;
        }
        long j3 = -(j2 + 2);
        this.A01 = -1L;
        if (A05[5].charAt(9) != '6') {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[0] = "MeEp95NFLxRX8bxkfA2m";
        strArr[3] = "RwTpOb1Sie1PnKrI5U9E";
        return j3;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4049CT
    public final long AFm(long j2) {
        long A04 = this.A04.A04(j2);
        long granule = this.A02[C4377Hx.A0B(this.A02, A04, true, true)];
        this.A01 = granule;
        return A04;
    }
}
