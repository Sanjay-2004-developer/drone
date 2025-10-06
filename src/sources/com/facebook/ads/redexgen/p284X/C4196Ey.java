package com.facebook.ads.redexgen.p284X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.facebook.ads.redexgen.X.Ey */
/* loaded from: assets/audience_network.dex */
public final class C4196Ey extends AbstractC5510aS implements Serializable {
    public static byte[] A00 = null;
    public static String[] A01 = {"lNfLNH12lo092G91EOzeY1GmrD7sd3LT", "IfriMLumcJB6cDz8CdV53z8mw", "VqAXCxmiQObdbt99qEtF0Khtp", "Er74lg0w9IOdrBN2LYFe3VajafM65LKV", "PApxnlfYZYjRi2lMOUBi6X3WbwZz37rL", "HRTNeezFOCXWn2GXnxOdBfrunSk2O2aN", "VET24gqvkOE8n1LMNVzexbAvR8qySpIp", "2OknKa0ZFArae7oBhfBaswv35Z02O68Z"};
    public static final long serialVersionUID = 2751287062553772011L;

    public static String A03(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 1);
        }
        return new String(copyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{123, 108, 126, 104, 123, 109, 108, 109, 86, Byte.MAX_VALUE, 96, 109, 108, 102};
    }

    static {
        A04();
    }

    public C4196Ey(List<C33831D> list) {
        super(list);
    }

    public static C4196Ey A02(JSONObject jSONObject, C5371YA c5371ya) {
        C4196Ey c4196Ey = new C4196Ey(AbstractC5510aS.A08(jSONObject, c5371ya, new C5505aN()));
        c4196Ey.A15(jSONObject);
        c4196Ey.A0Z(A03(0, 14, 8));
        return c4196Ey;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33821C
    public final int A0F() {
        if (!A0g()) {
            if (A0v().A0D().A06() != null) {
                return 1;
            }
            return 0;
        }
        String[] strArr = A01;
        if (strArr[2].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A01[3] = "Avc54I4RohpfVXuEjhFSHVQISVBIYsCd";
        return 3;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC33821C
    public final int A0G() {
        return A0v().A0D().A04();
    }
}
