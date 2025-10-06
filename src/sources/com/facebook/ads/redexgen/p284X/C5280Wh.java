package com.facebook.ads.redexgen.p284X;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;

/* renamed from: com.facebook.ads.redexgen.X.Wh */
/* loaded from: assets/audience_network.dex */
public final class C5280Wh implements InterfaceC4027C3 {
    public static String[] A05 = {"YO3Mv", "DxVAQWWu8j9i6k1h5ZfxybzoYJdsy2xl", "vXk7alCMSJGdJNe2n8WQkC5NRefPTIq", "ZV", "S8Uid7BWM3mGwyARzsRqwPOCPslD34Eg", "BP", "k4eI01zMPbHAOvERg49f6jW6RoPQTjCj", "LVriLWZDKqqvbv6paz1EHGa9qDGzRuUD"};
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final C4361Hh A04;

    public C5280Wh(C5282Wj c5282Wj) {
        C4361Hh c4361Hh = c5282Wj.A00;
        this.A04 = c4361Hh;
        c4361Hh.A0Y(12);
        this.A02 = c4361Hh.A0H() & 255;
        this.A03 = c4361Hh.A0H();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4027C3
    public final int A7g() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4027C3
    public final boolean A8s() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4027C3
    public final int AEF() {
        int i2 = this.A02;
        if (i2 == 8) {
            return this.A04.A0E();
        }
        if (i2 == 16) {
            C4361Hh c4361Hh = this.A04;
            if (A05[4].charAt(8) == 'Z') {
                throw new RuntimeException();
            }
            A05[2] = "dItPwdgOkLJrEcAMKiFMJfVFB7ycDui";
            return c4361Hh.A0I();
        }
        int i3 = this.A01;
        this.A01 = i3 + 1;
        if (i3 % 2 == 0) {
            int A0E = this.A04.A0E();
            this.A00 = A0E;
            return (A0E & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
        return this.A00 & 15;
    }
}
