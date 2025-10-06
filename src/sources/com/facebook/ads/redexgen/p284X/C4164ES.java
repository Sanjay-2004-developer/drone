package com.facebook.ads.redexgen.p284X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.ES */
/* loaded from: assets/audience_network.dex */
public final class C4164ES {
    public static byte[] A03;
    public static String[] A04 = {"UShKNNFg87kJKFq9zZ4MXrM1TZqBqByP", "bNbNgwYs44UALuoZhh", "UOZFjFwmfZ6Uk9K0z0C", "pvrkJysKsIVU", "ICsDSmeasSqv6BvMkmxncpzNQ0k3b5KN", "yTEFvUo2j", "amPx4bchTjSSxZ8pJApIWlQt7YwmxhXF", "zL4iYMzloDmr1aHfk19k2KMtR5ocnLoy"};
    public InterfaceC4003Ba A00;
    public final InterfaceC4005Bc A01;
    public final InterfaceC4003Ba[] A02;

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

    public C4164ES(InterfaceC4003Ba[] interfaceC4003BaArr, InterfaceC4005Bc interfaceC4005Bc) {
        this.A02 = interfaceC4003BaArr;
        this.A01 = interfaceC4005Bc;
    }

    public final InterfaceC4003Ba A02(InterfaceC4004Bb interfaceC4004Bb, Uri uri) throws IOException, InterruptedException {
        InterfaceC4003Ba interfaceC4003Ba = this.A00;
        if (interfaceC4003Ba != null) {
            return interfaceC4003Ba;
        }
        InterfaceC4003Ba[] interfaceC4003BaArr = this.A02;
        int length = interfaceC4003BaArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            InterfaceC4003Ba interfaceC4003Ba2 = interfaceC4003BaArr[i2];
            try {
            } catch (EOFException unused) {
            } catch (Throwable th) {
                interfaceC4004Bb.AEm();
                throw th;
            }
            if (interfaceC4003Ba2.AFg(interfaceC4004Bb)) {
                this.A00 = interfaceC4003Ba2;
                interfaceC4004Bb.AEm();
                break;
            }
            continue;
            interfaceC4004Bb.AEm();
            i2++;
        }
        InterfaceC4003Ba interfaceC4003Ba3 = this.A00;
        if (interfaceC4003Ba3 != null) {
            interfaceC4003Ba3.A8e(this.A01);
            return this.A00;
        }
        throw new C5217Vd(A00(24, 34, 114) + C4377Hx.A0S(this.A02) + A00(0, 24, 116), uri);
    }

    public final void A03() {
        if (this.A00 != null) {
            this.A00 = null;
        }
    }
}
