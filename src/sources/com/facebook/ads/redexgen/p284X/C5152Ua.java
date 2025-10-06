package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;

/* renamed from: com.facebook.ads.redexgen.X.Ua */
/* loaded from: assets/audience_network.dex */
public class C5152Ua implements InterfaceC4439Iz {
    public final /* synthetic */ MediaViewVideoRendererApi A00;
    public final /* synthetic */ C5147UV A01;

    public C5152Ua(C5147UV c5147uv, MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        this.A01 = c5147uv;
        this.A00 = mediaViewVideoRendererApi;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4439Iz
    public final void AFI() {
        this.A00.setVolume(1.0f);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4439Iz
    public final void AFN(NativeAd nativeAd) {
        this.A01.A0I(C5135UJ.A0L(nativeAd.getInternalNativeAd()), new C5148UW(C5135UJ.A0L(nativeAd.getInternalNativeAd())));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4439Iz
    public final void AG2() {
        this.A01.A0D();
    }
}
