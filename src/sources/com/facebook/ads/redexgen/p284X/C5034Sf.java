package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Sf */
/* loaded from: assets/audience_network.dex */
public class C5034Sf implements InterfaceC4779OY {
    public static byte[] A01;
    public final /* synthetic */ C385496 A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 23);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-49, -53, -64, -40};
    }

    public C5034Sf(C385496 c385496) {
        this.A00 = c385496;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4779OY
    public final void ADO(String str, JSONObject jSONObject) {
        C4788Oh c4788Oh;
        C5371YA c5371ya;
        C5371YA c5371ya2;
        if (str.equals(A00(0, 4, 72))) {
            this.A00.AFn();
            c5371ya = this.A00.A07;
            if (C4403IP.A1X(c5371ya)) {
                c5371ya2 = this.A00.A07;
                c5371ya2.A0A().AB1();
            }
        }
        c4788Oh = this.A00.A0F;
        c4788Oh.A0h(str, jSONObject);
    }
}
