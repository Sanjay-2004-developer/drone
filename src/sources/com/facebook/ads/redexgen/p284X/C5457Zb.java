package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.Drawable;

/* renamed from: com.facebook.ads.redexgen.X.Zb */
/* loaded from: assets/audience_network.dex */
public class C5457Zb implements InterfaceC34612T {
    public Drawable A00;
    public final /* synthetic */ C34602S A01;

    public C5457Zb(C34602S c34602s) {
        this.A01 = c34602s;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final Drawable A6E() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final C34602S A6F() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final boolean A7d() {
        return this.A01.getPreventCornerOverlap();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final boolean A87() {
        return this.A01.getUseCompatPadding();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final void AFA(Drawable drawable) {
        this.A00 = drawable;
        this.A01.setBackgroundDrawable(drawable);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final void AFM(int i2, int i3) {
        if (i2 > this.A01.A01) {
            super/*android.widget.FrameLayout*/.setMinimumWidth(i2);
        }
        if (i3 > this.A01.A00) {
            super/*android.widget.FrameLayout*/.setMinimumHeight(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34612T
    public final void AFT(int i2, int i3, int i4, int i5) {
        this.A01.A05.set(i2, i3, i4, i5);
        C34602S c34602s = this.A01;
        super/*android.widget.FrameLayout*/.setPadding(c34602s.A04.left + i2, this.A01.A04.top + i3, this.A01.A04.right + i4, this.A01.A04.bottom + i5);
    }
}
