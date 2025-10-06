package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.VE */
/* loaded from: assets/audience_network.dex */
public final class C5192VE implements InterfaceC4294Gc {
    public static byte[] A00;
    public static final InterfaceC4293Gb A01;
    public static final C5192VE A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 107);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{51, 2, 26, 26, 14, 87, 4, 24, 2, 5, 20, 18};
    }

    static {
        A01();
        A02 = new C5192VE();
        A01 = new C5193VF();
    }

    public C5192VE() {
    }

    public /* synthetic */ C5192VE(C5193VF c5193vf) {
        this();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final Uri A85() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final long ADb(C4298Gg c4298Gg) throws IOException {
        throw new IOException(A00(0, 12, 28));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final void close() throws IOException {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4294Gc
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        throw new UnsupportedOperationException();
    }
}
