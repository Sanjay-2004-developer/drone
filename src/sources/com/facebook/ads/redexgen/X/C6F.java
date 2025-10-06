package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.6F, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class C6F {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C6G A00;
    public final C6H A01;
    public final Y9 A02;
    public final R6 A03;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 114);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{46, 56, 19, 41, 52, 56, 62, 45, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A01();
        A06 = C6F.class.getSimpleName();
    }

    public C6F(Y9 y9, InterfaceC0761Ge interfaceC0761Ge, C6G c6g, C6H c6h) {
        this.A02 = y9;
        R6 A4e = interfaceC0761Ge.A4e(R7.A06);
        this.A03 = A4e;
        this.A00 = c6g;
        this.A01 = c6h;
        A4e.A3N(new YI(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (K0.A02(this)) {
            return;
        }
        try {
            if (!this.A03.A90()) {
                this.A02.A04().A8o();
                return;
            }
            String btExtras = this.A03.A6b().optString(A00(0, 9, 62));
            if (!TextUtils.isEmpty(btExtras)) {
                this.A00.A04(this.A02, btExtras);
                if (!A04 || IP.A0i(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
