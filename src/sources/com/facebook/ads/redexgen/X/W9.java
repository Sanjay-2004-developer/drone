package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class W9 implements InterfaceC0673Co {
    public static byte[] A03;
    public InterfaceC0656Bm A00;
    public C0800Ht A01;
    public boolean A02;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 88);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{90, 75, 75, 87, 82, 88, 90, 79, 82, 84, 85, 20, 67, 22, 72, 88, 79, 94, 8, 14};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0673Co
    public final void A4O(C0788Hh c0788Hh) {
        if (!this.A02) {
            if (this.A01.A05() == C.TIME_UNSET) {
                return;
            }
            this.A00.A5j(Format.A02(null, A00(0, 20, 99), this.A01.A05()));
            this.A02 = true;
        }
        int A04 = c0788Hh.A04();
        this.A00.AEr(c0788Hh, A04);
        this.A00.AEs(this.A01.A04(), 1, A04, 0, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0673Co
    public final void A8g(C0800Ht c0800Ht, InterfaceC0648Bc interfaceC0648Bc, C0678Cu c0678Cu) {
        this.A01 = c0800Ht;
        c0678Cu.A05();
        InterfaceC0656Bm AFx = interfaceC0648Bc.AFx(c0678Cu.A03(), 4);
        this.A00 = AFx;
        AFx.A5j(Format.A0B(c0678Cu.A04(), A00(0, 20, 99), null, -1, null));
    }
}
