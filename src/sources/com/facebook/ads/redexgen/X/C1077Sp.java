package com.facebook.ads.redexgen.X;

import com.ironsource.sdk.analytics.omid.a;

/* renamed from: com.facebook.ads.redexgen.X.Sp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1077Sp extends K8 {
    public static String[] A02 = {"rNojiCX4xbNIivpzxAZD5CGLpZSsB0cf", "gTQMgTVmh4ndJptIt2sMORjeQpSXRBHW", "eFvAsOcf4OUvtKLZ0zJ9A4a6xINuf65M", "zedo6J0UAAprXKggsrFcNuadwxMeMHbQ", a.f11004e, "DS8lWC61Mxa3ewGRcwm3azNk9qEARxSc", "rDtiV9g6xH5YbmosdU0JJzpAD7mTk2Ku", "p7bHcfGz1j3c8F8Ipm9kGqYxxb8HylgU"};
    public final /* synthetic */ C1073Sl A00;
    public final /* synthetic */ boolean A01;

    public C1077Sp(C1073Sl c1073Sl, boolean z) {
        this.A00 = c1073Sl;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        C0957Nz c0957Nz;
        c0957Nz = this.A00.A0L;
        AbstractC0898Ls A08 = c0957Nz.A08();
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
