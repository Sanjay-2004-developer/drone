package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* renamed from: com.facebook.ads.redexgen.X.Xw */
/* loaded from: assets/audience_network.dex */
public class C5357Xw extends AbstractRunnableC4507K8 {
    public final /* synthetic */ C5370Y9 A00;

    public C5357Xw(C5370Y9 c5370y9) {
        this.A00 = c5370y9;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4507K8
    public final void A06() {
        DynamicLoader dynamicLoader = DynamicLoaderFactory.getDynamicLoader();
        if (dynamicLoader != null) {
            dynamicLoader.createBidderTokenProviderApi().getBidderToken(this.A00);
        }
    }
}
