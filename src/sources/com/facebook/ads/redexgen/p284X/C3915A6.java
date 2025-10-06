package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.A6 */
/* loaded from: assets/audience_network.dex */
public class C3915A6 extends AbstractC4651MU {
    public static byte[] A01;
    public final /* synthetic */ C5083TS A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 63);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{72, 87, 90, 91, 81, 119, 80, 74, 91, 76, 77, 74, 87, 74, 95, 82, 123, 72, 91, 80, 74};
    }

    public C3915A6(C5083TS c5083ts) {
        this.A00 = c5083ts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC38228a
    /* renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(C373372 c373372) {
        InterfaceC4614Lt interfaceC4614Lt;
        interfaceC4614Lt = this.A00.A06;
        interfaceC4614Lt.A40(A00(0, 21, 1), c373372);
    }
}
