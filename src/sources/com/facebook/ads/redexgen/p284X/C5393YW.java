package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: com.facebook.ads.redexgen.X.YW */
/* loaded from: assets/audience_network.dex */
public class C5393YW implements InterfaceC36535c {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ C36555e A01;
    public final /* synthetic */ C5135UJ A02;

    public C5393YW(C36555e c36555e, ImageView imageView, C5135UJ c5135uj) {
        this.A01 = c36555e;
        this.A00 = imageView;
        this.A02 = c5135uj;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36535c
    public final void ABY(Drawable drawable) {
        C5135UJ.A0e(drawable, this.A00);
        this.A02.A1J(drawable);
    }
}
