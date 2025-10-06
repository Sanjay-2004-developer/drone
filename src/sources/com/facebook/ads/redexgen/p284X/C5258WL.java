package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* renamed from: com.facebook.ads.redexgen.X.WL */
/* loaded from: assets/audience_network.dex */
public final class C5258WL implements InterfaceC4060Cg {
    public int A00;
    public int A01;
    public int A03;
    public long A04;
    public long A05;
    public Format A06;
    public InterfaceC4015Bm A07;
    public String A08;
    public final String A0A;
    public final C4361Hh A09 = new C4361Hh(new byte[18]);
    public int A02 = 0;

    public C5258WL(String str) {
        this.A0A = str;
    }

    private void A00() {
        byte[] bArr = this.A09.A00;
        if (this.A06 == null) {
            Format A03 = C3954Aj.A03(bArr, this.A08, this.A0A, null);
            this.A06 = A03;
            this.A07.A5j(A03);
        }
        this.A01 = C3954Aj.A01(bArr);
        this.A04 = (int) ((C3954Aj.A02(bArr) * 1000000) / this.A06.A0C);
    }

    private boolean A01(C4361Hh c4361Hh) {
        while (c4361Hh.A04() > 0) {
            int i2 = this.A03 << 8;
            this.A03 = i2;
            int A0E = i2 | c4361Hh.A0E();
            this.A03 = A0E;
            if (C3954Aj.A07(A0E)) {
                this.A09.A00[0] = (byte) ((this.A03 >> 24) & 255);
                this.A09.A00[1] = (byte) ((this.A03 >> 16) & 255);
                this.A09.A00[2] = (byte) ((this.A03 >> 8) & 255);
                this.A09.A00[3] = (byte) (this.A03 & 255);
                this.A00 = 4;
                this.A03 = 0;
                return true;
            }
        }
        return false;
    }

    private boolean A02(C4361Hh c4361Hh, byte[] bArr, int i2) {
        int min = Math.min(c4361Hh.A04(), i2 - this.A00);
        int bytesToRead = this.A00;
        c4361Hh.A0c(bArr, bytesToRead, min);
        int bytesToRead2 = this.A00;
        int bytesToRead3 = bytesToRead2 + min;
        this.A00 = bytesToRead3;
        return bytesToRead3 == i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4O(C4361Hh c4361Hh) {
        while (c4361Hh.A04() > 0) {
            switch (this.A02) {
                case 0:
                    if (!A01(c4361Hh)) {
                        break;
                    } else {
                        this.A02 = 1;
                        break;
                    }
                case 1:
                    if (!A02(c4361Hh, this.A09.A00, 18)) {
                        break;
                    } else {
                        A00();
                        this.A09.A0Y(0);
                        this.A07.AEr(this.A09, 18);
                        this.A02 = 2;
                        break;
                    }
                case 2:
                    int min = Math.min(c4361Hh.A04(), this.A01 - this.A00);
                    this.A07.AEr(c4361Hh, min);
                    int bytesToRead = this.A00 + min;
                    this.A00 = bytesToRead;
                    int i2 = this.A01;
                    if (bytesToRead != i2) {
                        break;
                    } else {
                        this.A07.AEs(this.A05, 1, i2, 0, null);
                        this.A05 += this.A04;
                        this.A02 = 0;
                        break;
                    }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void A4l(InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        c4073Cu.A05();
        this.A08 = c4073Cu.A04();
        this.A07 = interfaceC4005Bc.AFx(c4073Cu.A03(), 1);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADi() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void ADj(long j2, boolean z) {
        this.A05 = j2;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4060Cg
    public final void AEv() {
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }
}
