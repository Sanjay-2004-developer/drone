package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;

/* renamed from: com.facebook.ads.redexgen.X.It */
/* loaded from: assets/audience_network.dex */
public final class C4433It implements AdView.AdViewLoadConfigBuilder, AdView.AdViewLoadConfig {
    public String A00;
    public final C36285D A01;

    public C4433It(C36285D c36285d) {
        this.A01 = c36285d;
    }

    public final String A00() {
        return this.A00;
    }

    @Override // com.facebook.ads.InterfaceC3292Ad.LoadConfigBuilder
    public final AdView.AdViewLoadConfig build() {
        return this;
    }

    @Override // com.facebook.ads.AdView.AdViewLoadConfigBuilder
    public final AdView.AdViewLoadConfigBuilder withAdListener(AdListener adListener) {
        this.A01.A0C(adListener);
        return this;
    }

    @Override // com.facebook.ads.InterfaceC3292Ad.LoadConfigBuilder
    public final AdView.AdViewLoadConfigBuilder withBid(String str) {
        this.A00 = str;
        return this;
    }
}
