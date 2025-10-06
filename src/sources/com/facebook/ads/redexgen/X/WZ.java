package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* loaded from: assets/audience_network.dex */
public class WZ implements CT, InterfaceC0653Bj {
    public static String[] A05 = {"RxrevBHwZunvWtoC5v6V", "BM7NoIYIDKALVkWYBFUm4mgKfD4surZT", "wT545zonAETVeqcNIpSLQKDSBA4psZtT", "O6YerNOVuBIV8g4cn8DH", "f7xxxnJira03VIlY2bxNtwSQeXyrwxct", "8kRv9b0m26r6Uh6XKMOB9WasCMU5o07v", "0W8GSaK37PxtOyOV4bIEUVoiYe2UqjRN", "TYUMHNguvpgJeUJ5Wme9D9z4"};
    public long A00 = -1;
    public long A01 = -1;
    public long[] A02;
    public long[] A03;
    public final /* synthetic */ WY A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final C0652Bi A7l(long j2) {
        int A0B = C0804Hx.A0B(this.A02, this.A04.A04(j2), true, true);
        long A03 = this.A04.A03(this.A02[A0B]);
        C0654Bk c0654Bk = new C0654Bk(A03, this.A00 + this.A03[A0B]);
        if (A03 < j2) {
            long[] jArr = this.A02;
            if (A0B != jArr.length - 1) {
                return new C0652Bi(c0654Bk, new C0654Bk(this.A04.A03(jArr[A0B + 1]), this.A00 + this.A03[A0B + 1]));
            }
        }
        return new C0652Bi(c0654Bk);
    }

    public WZ(WY wy) {
        this.A04 = wy;
    }

    public final void A00(long j2) {
        this.A00 = j2;
    }

    public final void A01(C0788Hh c0788Hh) {
        c0788Hh.A0Z(1);
        int length = c0788Hh.A0G();
        int i2 = length / 18;
        this.A02 = new long[i2];
        this.A03 = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.A02[i3] = c0788Hh.A0L();
            this.A03[i3] = c0788Hh.A0L();
            c0788Hh.A0Z(2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.CT
    public final InterfaceC0653Bj A4i() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final long A6k() {
        HU hu;
        hu = this.A04.A01;
        return hu.A01();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0653Bj
    public final boolean A95() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.CT
    public final long AEA(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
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

    @Override // com.facebook.ads.redexgen.X.CT
    public final long AFm(long j2) {
        long A04 = this.A04.A04(j2);
        long granule = this.A02[C0804Hx.A0B(this.A02, A04, true, true)];
        this.A01 = granule;
        return A04;
    }
}
