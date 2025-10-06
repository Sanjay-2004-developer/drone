package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import com.facebook.ads.internal.api.BidderTokenProviderApi;

/* renamed from: com.facebook.ads.redexgen.X.5P */
/* loaded from: assets/audience_network.dex */
public final class C36405P implements BidderTokenProviderApi {
    public final C36936H A00 = new C36936H();

    public final C36936H A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.internal.api.BidderTokenProviderApi
    public final String getBidderToken(Context context) {
        return this.A00.A06(C36415Q.A07(context));
    }
}
