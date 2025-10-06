package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AudienceNetworkAds;

/* renamed from: com.facebook.ads.redexgen.X.8K */
/* loaded from: assets/audience_network.dex */
public class C38068K implements AudienceNetworkAds.InitResult {
    public final String A00;
    public final boolean A01;

    public C38068K(boolean z, String str) {
        this.A01 = z;
        this.A00 = str;
    }

    @Override // com.facebook.ads.AudienceNetworkAds.InitResult
    public final String getMessage() {
        return this.A00;
    }

    @Override // com.facebook.ads.AudienceNetworkAds.InitResult
    public final boolean isSuccess() {
        return this.A01;
    }
}
