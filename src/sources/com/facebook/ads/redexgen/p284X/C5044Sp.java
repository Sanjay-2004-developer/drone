package com.facebook.ads.redexgen.p284X;

import com.ironsource.sdk.analytics.omid.C7195a;

/* renamed from: com.facebook.ads.redexgen.X.Sp */
/* loaded from: assets/audience_network.dex */
public class C5044Sp extends AbstractRunnableC4507K8 {
    public static String[] A02 = {"rNojiCX4xbNIivpzxAZD5CGLpZSsB0cf", "gTQMgTVmh4ndJptIt2sMORjeQpSXRBHW", "eFvAsOcf4OUvtKLZ0zJ9A4a6xINuf65M", "zedo6J0UAAprXKggsrFcNuadwxMeMHbQ", C7195a.f17333e, "DS8lWC61Mxa3ewGRcwm3azNk9qEARxSc", "rDtiV9g6xH5YbmosdU0JJzpAD7mTk2Ku", "p7bHcfGz1j3c8F8Ipm9kGqYxxb8HylgU"};
    public final /* synthetic */ C5040Sl A00;
    public final /* synthetic */ boolean A01;

    public C5044Sp(C5040Sl c5040Sl, boolean z) {
        this.A00 = c5040Sl;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        C4744Nz c4744Nz;
        c4744Nz = this.A00.A0L;
        AbstractC4613Ls A08 = c4744Nz.A08();
        if (A08 != null) {
            A08.setPageDetailsVisible((this.A01 || A08.A07()) ? false : true);
            int closeButtonStyle = this.A00.getCloseButtonStyle();
            String[] strArr = A02;
            if (strArr[2].charAt(24) != strArr[7].charAt(24)) {
                throw new RuntimeException();
            }
            A02[5] = "wL2nmppPftTmZMu9Z6aXcUYY8F6iliST";
            A08.setToolbarActionMode(closeButtonStyle);
        }
    }
}
