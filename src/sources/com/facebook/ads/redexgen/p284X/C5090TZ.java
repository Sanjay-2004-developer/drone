package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.TZ */
/* loaded from: assets/audience_network.dex */
public class C5090TZ implements InterfaceC4545Km {
    public static byte[] A01;
    public final /* synthetic */ C5085TU A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 97);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{108, 120, 121, 98, 110, 97, 100, 110, 102};
    }

    public C5090TZ(C5085TU c5085tu) {
        this.A00 = c5085tu;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void AAv() {
        boolean z;
        boolean z2;
        z = this.A00.A0B;
        if (!z) {
            z2 = this.A00.A09;
            if (!z2) {
                this.A00.A0X(false, A00(0, 9, 108));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4545Km
    public final void ACZ(float f2) {
    }
}
