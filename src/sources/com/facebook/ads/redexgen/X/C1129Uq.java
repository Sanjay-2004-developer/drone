package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Uq, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1129Uq implements InterfaceC1364bj<IV, C0807Ia> {
    public C1126Un A00;

    public C1129Uq(C1126Un c1126Un) {
        this.A00 = c1126Un;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.bg != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1364bj
    public final void A5X(C1361bg<IV, C0807Ia> c1361bg, InterfaceC1350bV interfaceC1350bV) {
        switch (IT.A00[interfaceC1350bV.A8A(c1361bg).ordinal()]) {
            case 1:
            case 2:
                this.A00.A02(c1361bg, interfaceC1350bV);
                break;
        }
    }
}
