package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class ES {
    public static byte[] A03;
    public static String[] A04 = {"UShKNNFg87kJKFq9zZ4MXrM1TZqBqByP", "bNbNgwYs44UALuoZhh", "UOZFjFwmfZ6Uk9K0z0C", "pvrkJysKsIVU", "ICsDSmeasSqv6BvMkmxncpzNQ0k3b5KN", "yTEFvUo2j", "amPx4bchTjSSxZ8pJApIWlQt7YwmxhXF", "zL4iYMzloDmr1aHfk19k2KMtR5ocnLoy"};
    public InterfaceC0646Ba A00;
    public final InterfaceC0648Bc A01;
    public final InterfaceC0646Ba[] A02;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 47);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        String[] strArr = A04;
        if (strArr[6].charAt(23) != strArr[7].charAt(23)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[2] = "BFR1v4rNBeEaqGbowcf";
        strArr2[5] = "QYASgTnFJ";
        A03 = new byte[]{-52, -61, 6, 18, 24, 15, 7, -61, 21, 8, 4, 7, -61, 23, 11, 8, -61, 22, 23, 21, 8, 4, 16, -47, -17, 16, 15, 6, -63, 16, 7, -63, 21, 9, 6, -63, 2, 23, 2, 10, 13, 2, 3, 13, 6, -63, 6, 25, 21, 19, 2, 4, 21, 16, 19, 20, -63, -55};
    }

    static {
        A01();
    }

    public ES(InterfaceC0646Ba[] interfaceC0646BaArr, InterfaceC0648Bc interfaceC0648Bc) {
        this.A02 = interfaceC0646BaArr;
        this.A01 = interfaceC0648Bc;
    }

    public final InterfaceC0646Ba A02(InterfaceC0647Bb interfaceC0647Bb, Uri uri) throws IOException, InterruptedException {
        InterfaceC0646Ba interfaceC0646Ba = this.A00;
        if (interfaceC0646Ba != null) {
            return interfaceC0646Ba;
        }
        InterfaceC0646Ba[] interfaceC0646BaArr = this.A02;
        int length = interfaceC0646BaArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            InterfaceC0646Ba interfaceC0646Ba2 = interfaceC0646BaArr[i2];
            try {
            } catch (EOFException unused) {
            } catch (Throwable th) {
                interfaceC0647Bb.AEm();
                throw th;
            }
            if (interfaceC0646Ba2.AFg(interfaceC0647Bb)) {
                this.A00 = interfaceC0646Ba2;
                interfaceC0647Bb.AEm();
                break;
            }
            continue;
            interfaceC0647Bb.AEm();
            i2++;
        }
        InterfaceC0646Ba interfaceC0646Ba3 = this.A00;
        if (interfaceC0646Ba3 != null) {
            interfaceC0646Ba3.A8e(this.A01);
            return this.A00;
        }
        throw new C1142Vd(A00(24, 34, 114) + C0804Hx.A0S(this.A02) + A00(0, 24, 116), uri);
    }

    public final void A03() {
        if (this.A00 != null) {
            this.A00 = null;
        }
    }
}
