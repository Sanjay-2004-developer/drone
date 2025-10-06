package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Sf, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1067Sf implements OY {
    public static byte[] A01;
    public final /* synthetic */ AnonymousClass96 A00;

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

    public C1067Sf(AnonymousClass96 anonymousClass96) {
        this.A00 = anonymousClass96;
    }

    @Override // com.facebook.ads.redexgen.X.OY
    public final void ADO(String str, JSONObject jSONObject) {
        C0965Oh c0965Oh;
        YA ya;
        YA ya2;
        if (str.equals(A00(0, 4, 72))) {
            this.A00.AFn();
            ya = this.A00.A07;
            if (IP.A1X(ya)) {
                ya2 = this.A00.A07;
                ya2.A0A().AB1();
            }
        }
        c0965Oh = this.A00.A0F;
        c0965Oh.A0h(str, jSONObject);
    }
}
