package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.bridge.fbsdk.FBLoginASID;
import com.facebook.ads.internal.bridge.gms.AdvertisingId;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Xl */
/* loaded from: assets/audience_network.dex */
public final class C5346Xl implements InterfaceC37587X {
    public static byte[] A01;
    public static String[] A02 = {"5s7Vvh0NyBhQSPw27iRWGG1DtqQsP1Sv", "FrTyZebbkrmGpsa0d1dFSR1fbKrcWzi5", "vbBgTS8gp4295EX74czAq4g", "ai", "WolquZ0AL0Qdfn", "cakCtq0fnE5al5DYRrCiV1B2lu7xESbR", "HXQXhYUpdji2Kg3a54R03lC9IEJsCvaM", "NPxj8bqKiKcB9Z0ZqCVSMRQGt9eaxHA1"};
    public final C37537S A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 16);
            String[] strArr = A02;
            if (strArr[2].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[0] = "3cPMFplOUK5Ssg4O5bRCUJRCJG4m75Bq";
            strArr2[6] = "bSCrfJrMY4RCrVdm5HRU5l61ngvuX2qf";
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-81, -36, -46, -32, -35, -41, -46};
    }

    static {
        A01();
    }

    public C5346Xl(C37537S c37537s) {
        this.A00 = c37537s;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A69() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A6w() {
        return C4488Jo.A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A6x() {
        return FBLoginASID.getFBLoginASID();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A7I() {
        return AdInternalSettings.getMediationService();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A7N() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final InterfaceC37577W A7h() {
        AdvertisingId advertisingIdInfoDirectly = AdvertisingId.getAdvertisingIdInfoDirectly(this.A00);
        if (advertisingIdInfoDirectly == null) {
            return null;
        }
        return new C5347Xm(this, advertisingIdInfoDirectly);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A86() {
        return AdInternalSettings.getUrlPrefix();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A88() {
        return A00(0, 7, 94);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final String A89() {
        return BuildConfigApi.getVersionName(this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37587X
    public final boolean A8o() {
        return BuildConfigApi.isDebug();
    }
}
