package com.facebook.ads.redexgen.X;

import android.content.ActivityNotFoundException;
import android.util.Log;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;
import okio.Utf8;

/* loaded from: assets/audience_network.dex */
public final class NW {
    public static byte[] A0A;
    public NV A00;
    public boolean A01;
    public boolean A02;
    public final C1R A03;
    public final YA A04;
    public final InterfaceC0812If A05;
    public final LN A06;
    public final InterfaceC0899Lt A07;
    public final C1011Qb A08;
    public final String A09;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0A, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 104);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A0A = new byte[]{31, 8, 29, 30, 41, 40, 40, 51, 50, 31, 48, 53, Utf8.REPLACEMENT_BYTE, 55, 16, 53, 47, 40, 57, 50, 57, 46, 114, 69, 69, 88, 69, 23, 82, 79, 82, 84, 66, 67, 94, 89, 80, 23, 86, 84, 67, 94, 88, 89, 73, 126, 126, 99, 126, 44, 123, 100, 101, 96, 105, 44, 99, 124, 105, 98, 101, 98, 107, 44};
    }

    public NW(YA ya, String str, C1011Qb c1011Qb, LN ln, InterfaceC0812If interfaceC0812If, C1R c1r) {
        this(ya, str, c1011Qb, ln, interfaceC0812If, c1r, new T4());
    }

    public NW(YA ya, String str, C1011Qb c1011Qb, LN ln, InterfaceC0812If interfaceC0812If, C1R c1r, InterfaceC0899Lt interfaceC0899Lt) {
        this.A01 = true;
        this.A04 = ya;
        this.A09 = str;
        this.A08 = c1011Qb;
        this.A06 = ln;
        this.A05 = interfaceC0812If;
        this.A03 = c1r;
        this.A07 = interfaceC0899Lt;
    }

    public static void A03(YA ya, C1011Qb c1011Qb, LN ln, InterfaceC0812If interfaceC0812If, C1N c1n, String str, C1R c1r) {
        AbstractC03830g A01 = C03840h.A01(ya, interfaceC0812If, str, C0858Kc.A00(c1n.A05()), new NL().A03(c1011Qb).A02(ln).A05(), false, false, c1r);
        if (A01 != null) {
            A01.A0A();
        }
    }

    private void A05(String str, String str2, Map<String, String> extraData) {
        this.A05.A9o(str, extraData);
        C0872Ks.A00(new NT(this, extraData, str, str2), new NU(this, str, extraData), ActivityUtils.A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(String str, String str2, Map<String, String> map) {
        String A01 = A01(0, 22, 52);
        try {
            AbstractC03830g A012 = C03840h.A01(this.A04, this.A05, str, C0858Kc.A00(str2), new NL(map).A03(this.A08).A02(this.A06).A05(), this.A01, this.A02, this.A03);
            if (A012 != null) {
                A012.A0C();
            }
            NV nv = this.A00;
            if (nv != null) {
                nv.AAz();
            }
            this.A07.A3z(this.A09);
        } catch (ActivityNotFoundException e2) {
            Log.e(A01, A01(44, 20, 100) + str2, e2);
        } catch (Exception e3) {
            Log.e(A01, A01(22, 22, 95), e3);
        }
    }

    public final void A07(NV nv) {
        this.A00 = nv;
    }

    public final void A08(String str, String str2, Map<String, String> extraData) {
        new C0820In(str, this.A05).A04(EnumC0819Im.A0J, extraData);
        if (this.A06.A09(this.A04)) {
            this.A05.A9I(str, extraData);
        } else if (IP.A1I(this.A04)) {
            A05(str, str2, extraData);
        } else {
            A06(str, str2, extraData);
        }
    }

    public final void A09(boolean z) {
        this.A02 = z;
    }

    public final void A0A(boolean z) {
        this.A01 = z;
    }
}
