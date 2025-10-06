package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Oy, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0982Oy implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C8C A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 86);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{116, 75, 70, 71, 77, 114, 78, 67, 91, 64, 67, 65, 73, 103, 80, 80, 77, 80};
    }

    public RunnableC0982Oy(C8C c8c) {
        this.A00 = c8c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        P0 p0;
        if (K0.A02(this)) {
            return;
        }
        try {
            p0 = this.A00.A00.A0F;
            p0.ADN(A00(0, 18, 116));
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
