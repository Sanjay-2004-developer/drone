package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.Ur */
/* loaded from: assets/audience_network.dex */
public class C5169Ur implements InterfaceC4939R8 {
    public static byte[] A02;
    public final /* synthetic */ C5370Y9 A00;
    public final /* synthetic */ InterfaceC4937R6 A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 32);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-120, -121, -125, -106, -105, -108, -121, -127, -123, -111, -112, -120, -117, -119};
    }

    public C5169Ur(InterfaceC4937R6 interfaceC4937R6, C5370Y9 c5370y9) {
        this.A01 = interfaceC4937R6;
        this.A00 = c5370y9;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4939R8
    public final void A41() {
        try {
            C4403IP.A0Q(this.A00).A2T(this.A01.A6b().optJSONObject(A00(0, 14, 2)));
        } catch (JSONException e2) {
            this.A00.A07().A3Y(e2);
        }
    }
}
