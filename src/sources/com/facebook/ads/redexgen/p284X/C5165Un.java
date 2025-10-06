package com.facebook.ads.redexgen.p284X;

import android.graphics.Rect;

/* renamed from: com.facebook.ads.redexgen.X.Un */
/* loaded from: assets/audience_network.dex */
public final class C5165Un implements InterfaceC4408IU {
    public static String[] A02 = {"AMQNzlG2eGPOJo74lPpddO6twtMEce", "8uZuLGh3CZSzV4eSaK74M9a8aAW81o1g", "CYs8BZmCr6kO5jRRUq4laItl384RlovT", "PO4hUmmCpilEicL1R3sLdD9hI0Kiey5Z", "WmgRsP13YsLJamj9MMjVCco3tjnpIVCq", "0ErvOAeoLZJf3MJzf6jF5Cw5BrHPqp", "S0kgbIpbc64QMPj8XCJtTK8zDrzNpUnW", "MO6xPizLQkqntlkNHRrNVg7dZ2stU5UP"};
    public final Rect A00 = new Rect();
    public final Rect A01 = new Rect();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private boolean A01(C5579bg<C4409IV, C4414Ia> c5579bg, InterfaceC5568bV interfaceC5568bV) {
        float f2 = -1.0f;
        try {
            f2 = interfaceC5568bV.A8D(c5579bg);
        } catch (IllegalStateException unused) {
        }
        if (f2 > 0.0f && A00(c5579bg)) {
            return true;
        }
        if (c5579bg.A02.A00().getGlobalVisibleRect(this.A01) && this.A01.bottom - this.A01.top > 0 && A00(c5579bg)) {
            return true;
        }
        interfaceC5568bV.A8C(this.A00);
        interfaceC5568bV.A71(c5579bg, this.A01);
        return (this.A00.bottom - this.A00.top > 0 && this.A01.bottom - this.A00.top > 0) && A00(c5579bg);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bg != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C5579bg<C4409IV, C4414Ia> c5579bg) {
        if (c5579bg.A02.A05()) {
            return c5579bg.A03.A07();
        }
        if (!c5579bg.A02.A06()) {
            return true;
        }
        C4414Ia c4414Ia = c5579bg.A03;
        String[] strArr = A02;
        if (strArr[3].charAt(7) != strArr[2].charAt(7)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[3] = "8O0EOVeCMdEJdeSbYPFIeNjJXhTUSITs";
        strArr2[2] = "Km62DwbCV8Ma1ecjtuIU72b1y8KakI9d";
        return c4414Ia.A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bg != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C5579bg<C4409IV, C4414Ia> c5579bg, InterfaceC5568bV interfaceC5568bV) {
        if (c5579bg.A03.A04() && A01(c5579bg, interfaceC5568bV)) {
            c5579bg.A03.A01();
            c5579bg.A02.A02().A9e(c5579bg.A02.A03(), c5579bg.A02.A04());
        }
        if (c5579bg.A03.A05() && C4403IP.A1L(c5579bg.A02.A01())) {
            c5579bg.A03.A02();
            c5579bg.A02.A02().A9U(c5579bg.A02.A03(), c5579bg.A02.A04());
        }
    }
}
