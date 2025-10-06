package com.facebook.ads.redexgen.p284X;

import android.content.ActivityNotFoundException;
import android.util.Log;
import com.facebook.ads.internal.util.activity.ActivityUtils;
import java.util.Arrays;
import java.util.Map;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.NW */
/* loaded from: assets/audience_network.dex */
public final class C4715NW {
    public static byte[] A0A;
    public InterfaceC4714NV A00;
    public boolean A01;
    public boolean A02;
    public final C33971R A03;
    public final C5371YA A04;
    public final InterfaceC4419If A05;
    public final C4582LN A06;
    public final InterfaceC4614Lt A07;
    public final C4906Qb A08;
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

    public C4715NW(C5371YA c5371ya, String str, C4906Qb c4906Qb, C4582LN c4582ln, InterfaceC4419If interfaceC4419If, C33971R c33971r) {
        this(c5371ya, str, c4906Qb, c4582ln, interfaceC4419If, c33971r, new C5059T4());
    }

    public C4715NW(C5371YA c5371ya, String str, C4906Qb c4906Qb, C4582LN c4582ln, InterfaceC4419If interfaceC4419If, C33971R c33971r, InterfaceC4614Lt interfaceC4614Lt) {
        this.A01 = true;
        this.A04 = c5371ya;
        this.A09 = str;
        this.A08 = c4906Qb;
        this.A06 = c4582ln;
        this.A05 = interfaceC4419If;
        this.A03 = c33971r;
        this.A07 = interfaceC4614Lt;
    }

    public static void A03(C5371YA c5371ya, C4906Qb c4906Qb, C4582LN c4582ln, InterfaceC4419If interfaceC4419If, C33931N c33931n, String str, C33971R c33971r) {
        AbstractC33510g A01 = C33520h.A01(c5371ya, interfaceC4419If, str, C4535Kc.A00(c33931n.A05()), new C4704NL().A03(c4906Qb).A02(c4582ln).A05(), false, false, c33971r);
        if (A01 != null) {
            A01.A0A();
        }
    }

    private void A05(String str, String str2, Map<String, String> extraData) {
        this.A05.A9o(str, extraData);
        C4551Ks.A00(new DialogInterfaceOnClickListenerC4712NT(this, extraData, str, str2), new DialogInterfaceOnClickListenerC4713NU(this, str, extraData), ActivityUtils.A00());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(String str, String str2, Map<String, String> map) {
        String A01 = A01(0, 22, 52);
        try {
            AbstractC33510g A012 = C33520h.A01(this.A04, this.A05, str, C4535Kc.A00(str2), new C4704NL(map).A03(this.A08).A02(this.A06).A05(), this.A01, this.A02, this.A03);
            if (A012 != null) {
                A012.A0C();
            }
            InterfaceC4714NV interfaceC4714NV = this.A00;
            if (interfaceC4714NV != null) {
                interfaceC4714NV.AAz();
            }
            this.A07.A3z(this.A09);
        } catch (ActivityNotFoundException e2) {
            Log.e(A01, A01(44, 20, 100) + str2, e2);
        } catch (Exception e3) {
            Log.e(A01, A01(22, 22, 95), e3);
        }
    }

    public final void A07(InterfaceC4714NV interfaceC4714NV) {
        this.A00 = interfaceC4714NV;
    }

    public final void A08(String str, String str2, Map<String, String> extraData) {
        new C4427In(str, this.A05).A04(EnumC4426Im.A0J, extraData);
        if (this.A06.A09(this.A04)) {
            this.A05.A9I(str, extraData);
        } else if (C4403IP.A1I(this.A04)) {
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
