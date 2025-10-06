package com.facebook.ads.redexgen.p284X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.F0 */
/* loaded from: assets/audience_network.dex */
public final class C4198F0 extends AbstractC5510aS implements Serializable {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772011L;

    static {
        A04();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 98);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{72, 79, 85, 68, 83, 82, 85, 72, 85, 72, 64, 77};
    }

    public C4198F0(List<C33831D> list) {
        super(list);
    }

    public static C4198F0 A02(JSONObject jSONObject, C5371YA c5371ya) {
        C4198F0 c4198f0 = new C4198F0(AbstractC5510aS.A08(jSONObject, c5371ya, new C5507aP()));
        c4198f0.A15(jSONObject);
        c4198f0.A0Z(A03(0, 12, 67));
        return c4198f0;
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
