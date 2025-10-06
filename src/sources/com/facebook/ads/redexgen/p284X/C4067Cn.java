package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Cn */
/* loaded from: assets/audience_network.dex */
public final class C4067Cn {
    public int A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final InterfaceC4060Cg A05;
    public final C4360Hg A06 = new C4360Hg(new byte[64]);
    public final C4373Ht A07;

    public C4067Cn(InterfaceC4060Cg interfaceC4060Cg, C4373Ht c4373Ht) {
        this.A05 = interfaceC4060Cg;
        this.A07 = c4373Ht;
    }

    private void A00() {
        this.A06.A08(8);
        this.A03 = this.A06.A0F();
        this.A02 = this.A06.A0F();
        this.A06.A08(6);
        this.A00 = this.A06.A04(8);
    }

    private void A01() {
        this.A01 = 0L;
        if (this.A03) {
            this.A06.A08(4);
            this.A06.A08(1);
            long pts = this.A06.A04(15) << 15;
            long A04 = (this.A06.A04(3) << 30) | pts;
            this.A06.A08(1);
            long pts2 = this.A06.A04(15);
            long j2 = A04 | pts2;
            this.A06.A08(1);
            if (!this.A04 && this.A02) {
                this.A06.A08(4);
                long pts3 = this.A06.A04(3);
                this.A06.A08(1);
                this.A06.A08(1);
                this.A06.A08(1);
                this.A07.A07((pts3 << 30) | (this.A06.A04(15) << 15) | this.A06.A04(15));
                this.A04 = true;
            }
            this.A01 = this.A07.A07(j2);
        }
    }

    public final void A02() {
        this.A04 = false;
        this.A05.AEv();
    }

    public final void A03(C4361Hh c4361Hh) throws C38869d {
        c4361Hh.A0c(this.A06.A00, 0, 3);
        this.A06.A07(0);
        A00();
        c4361Hh.A0c(this.A06.A00, 0, this.A00);
        this.A06.A07(0);
        A01();
        this.A05.ADj(this.A01, true);
        this.A05.A4O(c4361Hh);
        this.A05.ADi();
    }
}
