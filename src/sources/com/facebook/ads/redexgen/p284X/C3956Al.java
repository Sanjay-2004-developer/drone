package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* renamed from: com.facebook.ads.redexgen.X.Al */
/* loaded from: assets/audience_network.dex */
public final class C3956Al implements InterfaceC5134UI {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C3956Al(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4434Iu
    public final void AAN() {
        C4498Jz.A00(new C5130UE(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4434Iu
    public final void AAR() {
        C4498Jz.A00(new C5131UF(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4434Iu
    public final void ABH(C4455JG c4455jg) {
        C4498Jz.A00(new C5133UH(this, c4455jg));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4434Iu
    public final void ABy() {
        C4498Jz.A00(new C5129UD(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC5134UI
    public final void AC3() {
        C4498Jz.A00(new C5132UG(this));
    }
}
