package com.facebook.ads.redexgen.p284X;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.F6 */
/* loaded from: assets/audience_network.dex */
public final class C4202F6 extends AbstractC5510aS {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A04();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 8);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{-123, -124, -111, -111, -120, -107};
    }

    public C4202F6(List<C33831D> list) {
        super(list);
    }

    public static C4202F6 A02(JSONObject jSONObject, C5371YA c5371ya) {
        C4202F6 c4202f6 = new C4202F6(AbstractC5510aS.A08(jSONObject, c5371ya, new C5509aR()));
        c4202f6.A15(jSONObject);
        c4202f6.A0Z(A03(0, 6, 27));
        return c4202f6;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33821C
    public final int A0F() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33821C
    public final int A0G() {
        return 0;
    }
}
