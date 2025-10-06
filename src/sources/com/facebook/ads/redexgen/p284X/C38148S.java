package com.facebook.ads.redexgen.p284X;

import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.8S */
/* loaded from: assets/audience_network.dex */
public final class C38148S {
    public static C38148S A00 = new C38148S();

    public static C38148S A00() {
        return A00;
    }

    public final C5340Xf A01(C37537S c37537s, boolean z) {
        return new C5340Xf(c37537s, z, new C36926G());
    }

    public final Map<String, String> A02(C37537S c37537s) {
        try {
            return A01(c37537s, false).A0C();
        } catch (Throwable th) {
            c37537s.A07().A3Y(th);
            return C38108O.A01(c37537s);
        }
    }
}
