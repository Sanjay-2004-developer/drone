package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.W9 */
/* loaded from: assets/audience_network.dex */
public final class C5246W9 implements InterfaceC4068Co {
    public static byte[] A03;
    public InterfaceC4015Bm A00;
    public C4373Ht A01;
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

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4068Co
    public final void A4O(C4361Hh c4361Hh) {
        if (!this.A02) {
            if (this.A01.A05() == C7963C.TIME_UNSET) {
                return;
            }
            this.A00.A5j(Format.A02(null, A00(0, 20, 99), this.A01.A05()));
            this.A02 = true;
        }
        int A04 = c4361Hh.A04();
        this.A00.AEr(c4361Hh, A04);
        this.A00.AEs(this.A01.A04(), 1, A04, 0, null);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4068Co
    public final void A8g(C4373Ht c4373Ht, InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
        this.A01 = c4373Ht;
        c4073Cu.A05();
        InterfaceC4015Bm AFx = interfaceC4005Bc.AFx(c4073Cu.A03(), 4);
        this.A00 = AFx;
        AFx.A5j(Format.A0B(c4073Cu.A04(), A00(0, 20, 99), null, -1, null));
    }
}
