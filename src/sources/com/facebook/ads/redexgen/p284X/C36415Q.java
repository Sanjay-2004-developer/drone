package com.facebook.ads.redexgen.p284X;

import android.app.Activity;
import android.content.Context;

/* renamed from: com.facebook.ads.redexgen.X.5Q */
/* loaded from: assets/audience_network.dex */
public final class C36415Q {
    public static InterfaceC33370S A00(Context context, InterfaceC37557U interfaceC37557U) {
        C5370Y9 sdkContext = A07(context);
        InterfaceC33400V A70 = interfaceC37557U.A70(sdkContext);
        if (A70 != null) {
            return A70.A9y();
        }
        return new C5542ay();
    }

    public static C5371YA A01(Activity activity) {
        return new C5371YA(activity, (InterfaceC37557U) A08(), A00(activity, A08()));
    }

    public static C5371YA A02(Context context) {
        return new C5371YA(context, A08(), new C5542ay());
    }

    public static C5371YA A03(Context context) {
        return new C5371YA(context, A08(), A00(context, A08()));
    }

    public static C5371YA A04(Context context) {
        if (C4403IP.A0s(context)) {
            return new C5371YA(context, A08(), A00(context, A08()));
        }
        return A02(context);
    }

    public static C5371YA A05(Context context) {
        return new C5371YA(context, A08(), A00(context, A08()));
    }

    public static C4135Dz A06(Context context) {
        return new C4135Dz(context, A08(), A08().A70(A07(context)));
    }

    public static C5370Y9 A07(Context context) {
        return new C5370Y9(context, A08());
    }

    public static synchronized C5343Xi A08() {
        C5343Xi A02;
        synchronized (C36415Q.class) {
            A02 = C5343Xi.A02();
        }
        return A02;
    }
}
