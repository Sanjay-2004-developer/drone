package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.6F */
/* loaded from: assets/audience_network.dex */
public final class C36916F {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06;
    public final C36926G A00;
    public final C36936H A01;
    public final C5370Y9 A02;
    public final InterfaceC4937R6 A03;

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
        A06 = C36916F.class.getSimpleName();
    }

    public C36916F(C5370Y9 c5370y9, InterfaceC4296Ge interfaceC4296Ge, C36926G c36926g, C36936H c36936h) {
        this.A02 = c5370y9;
        InterfaceC4937R6 A4e = interfaceC4296Ge.A4e(EnumC4938R7.A06);
        this.A03 = A4e;
        this.A00 = c36926g;
        this.A01 = c36936h;
        A4e.A3N(new C5379YI(this));
        A02();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void A02() {
        if (C4499K0.A02(this)) {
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
                if (!A04 || C4403IP.A0i(this.A02)) {
                    A04 = true;
                    this.A01.A07();
                }
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
