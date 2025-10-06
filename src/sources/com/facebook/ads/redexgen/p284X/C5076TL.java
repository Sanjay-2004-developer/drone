package com.facebook.ads.redexgen.p284X;

import android.widget.ImageView;

/* renamed from: com.facebook.ads.redexgen.X.TL */
/* loaded from: assets/audience_network.dex */
public class C5076TL implements InterfaceC4689N6 {
    public final /* synthetic */ C4679Mw A00;

    public C5076TL(C4679Mw c4679Mw) {
        this.A00 = c4679Mw;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4689N6
    public final void AAg(boolean z) {
        boolean z2;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        z2 = this.A00.A07;
        if (z2) {
            imageView = this.A00.A00;
            if (imageView != null) {
                imageView2 = this.A00.A00;
                imageView2.setEnabled(z);
                imageView3 = this.A00.A00;
                imageView3.setAlpha(z ? 1.0f : 0.3f);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4689N6
    public final void ABP(boolean z) {
        boolean z2;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        z2 = this.A00.A07;
        if (z2) {
            imageView = this.A00.A02;
            if (imageView != null) {
                imageView2 = this.A00.A02;
                imageView2.setEnabled(z);
                imageView3 = this.A00.A02;
                imageView3.setAlpha(z ? 1.0f : 0.3f);
            }
        }
    }
}
