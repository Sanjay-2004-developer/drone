package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Bx */
/* loaded from: assets/audience_network.dex */
public final class C4022Bx {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public boolean A04;
    public final byte[] A05 = new byte[10];

    public final void A00() {
        this.A04 = false;
    }

    public final void A01(InterfaceC4004Bb interfaceC4004Bb, int i2, int i3) throws IOException, InterruptedException {
        if (!this.A04) {
            interfaceC4004Bb.ADl(this.A05, 0, 10);
            interfaceC4004Bb.AEm();
            if (C3917A8.A06(this.A05) == -1) {
                return;
            }
            this.A04 = true;
            this.A02 = 0;
        }
        if (this.A02 == 0) {
            this.A00 = i2;
            this.A01 = 0;
        }
        this.A01 += i3;
    }

    public final void A02(C4021Bw c4021Bw) {
        if (this.A04 && this.A02 > 0) {
            c4021Bw.A0W.AEs(this.A03, this.A00, this.A01, 0, c4021Bw.A0V);
            this.A02 = 0;
        }
    }

    public final void A03(C4021Bw c4021Bw, long j2) {
        if (!this.A04) {
            return;
        }
        int i2 = this.A02;
        int i3 = i2 + 1;
        this.A02 = i3;
        if (i2 == 0) {
            this.A03 = j2;
        }
        if (i3 < 16) {
            return;
        }
        c4021Bw.A0W.AEs(this.A03, this.A00, this.A01, 0, c4021Bw.A0V);
        this.A02 = 0;
    }
}
