package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class WW implements InterfaceC0646Ba {
    public static byte[] A03;
    public static final InterfaceC0649Bd A04;
    public InterfaceC0648Bc A00;
    public CW A01;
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
        A04 = new WX();
    }

    public static C0788Hh A00(C0788Hh c0788Hh) {
        c0788Hh.A0Y(0);
        return c0788Hh;
    }

    private boolean A03(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        CS cs = new CS();
        if (!cs.A03(interfaceC0647Bb, true) || (cs.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(cs.A00, 8);
        C0788Hh c0788Hh = new C0788Hh(length);
        interfaceC0647Bb.ADl(c0788Hh.A00, 0, length);
        if (WY.A04(A00(c0788Hh))) {
            this.A01 = new WY();
        } else if (WT.A06(A00(c0788Hh))) {
            this.A01 = new WT();
        } else {
            if (!WV.A04(A00(c0788Hh))) {
                return false;
            }
            this.A01 = new WV();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final void A8e(InterfaceC0648Bc interfaceC0648Bc) {
        this.A00 = interfaceC0648Bc;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final int AE9(InterfaceC0647Bb interfaceC0647Bb, C0651Bh c0651Bh) throws IOException, InterruptedException {
        if (this.A01 == null) {
            if (A03(interfaceC0647Bb)) {
                interfaceC0647Bb.AEm();
            } else {
                throw new C05989d(A01(0, 34, 1));
            }
        }
        if (!this.A02) {
            InterfaceC0656Bm AFx = this.A00.AFx(0, 1);
            this.A00.A5T();
            this.A01.A06(this.A00, AFx);
            this.A02 = true;
        }
        return this.A01.A02(interfaceC0647Bb, c0651Bh);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final void AEw(long j2, long j3) {
        CW cw = this.A01;
        if (cw != null) {
            cw.A05(j2, j3);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0646Ba
    public final boolean AFg(InterfaceC0647Bb interfaceC0647Bb) throws IOException, InterruptedException {
        try {
            return A03(interfaceC0647Bb);
        } catch (C05989d unused) {
            return false;
        }
    }
}
