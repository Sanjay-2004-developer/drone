package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.bridge.gms.AdvertisingId;

/* renamed from: com.facebook.ads.redexgen.X.Xm */
/* loaded from: assets/audience_network.dex */
public class C5347Xm implements InterfaceC37577W {
    public final /* synthetic */ AdvertisingId A00;
    public final /* synthetic */ C5346Xl A01;

    public C5347Xm(C5346Xl c5346Xl, AdvertisingId advertisingId) {
        this.A01 = c5346Xl;
        this.A00 = advertisingId;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37577W
    public final boolean A8w() {
        return this.A00.isLimitAdTracking();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC37577W
    public final String getId() {
        return this.A00.getId();
    }
}
