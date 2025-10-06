package com.facebook.ads.redexgen.p284X;

import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.WW */
/* loaded from: assets/audience_network.dex */
public final class C5269WW implements InterfaceC4003Ba {
    public static byte[] A03;
    public static final InterfaceC4006Bd A04;
    public InterfaceC4005Bc A00;
    public AbstractC4052CW A01;
    public boolean A02;

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 37);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{108, -121, -113, -110, -117, -118, 70, -102, -107, 70, -118, -117, -102, -117, -104, -109, -113, -108, -117, 70, -120, -113, -102, -103, -102, -104, -117, -121, -109, 70, -102, -97, -106, -117};
    }

    static {
        A02();
        A04 = new C5270WX();
    }

    public static C4361Hh A00(C4361Hh c4361Hh) {
        c4361Hh.A0Y(0);
        return c4361Hh;
    }

    private boolean A03(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        C4048CS c4048cs = new C4048CS();
        if (!c4048cs.A03(interfaceC4004Bb, true) || (c4048cs.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(c4048cs.A00, 8);
        C4361Hh c4361Hh = new C4361Hh(length);
        interfaceC4004Bb.ADl(c4361Hh.A00, 0, length);
        if (C5271WY.A04(A00(c4361Hh))) {
            this.A01 = new C5271WY();
        } else if (C5266WT.A06(A00(c4361Hh))) {
            this.A01 = new C5266WT();
        } else {
            if (!C5268WV.A04(A00(c4361Hh))) {
                return false;
            }
            this.A01 = new C5268WV();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void A8e(InterfaceC4005Bc interfaceC4005Bc) {
        this.A00 = interfaceC4005Bc;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final int AE9(InterfaceC4004Bb interfaceC4004Bb, C4010Bh c4010Bh) throws IOException, InterruptedException {
        if (this.A01 == null) {
            if (A03(interfaceC4004Bb)) {
                interfaceC4004Bb.AEm();
            } else {
                throw new C38869d(A01(0, 34, 1));
            }
        }
        if (!this.A02) {
            InterfaceC4015Bm AFx = this.A00.AFx(0, 1);
            this.A00.A5T();
            this.A01.A06(this.A00, AFx);
            this.A02 = true;
        }
        return this.A01.A02(interfaceC4004Bb, c4010Bh);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final void AEw(long j2, long j3) {
        AbstractC4052CW abstractC4052CW = this.A01;
        if (abstractC4052CW != null) {
            abstractC4052CW.A05(j2, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4003Ba
    public final boolean AFg(InterfaceC4004Bb interfaceC4004Bb) throws IOException, InterruptedException {
        try {
            return A03(interfaceC4004Bb);
        } catch (C38869d unused) {
            return false;
        }
    }
}
