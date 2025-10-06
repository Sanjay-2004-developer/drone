package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: com.facebook.ads.redexgen.X.ZX */
/* loaded from: assets/audience_network.dex */
public class C5453ZX implements InterfaceC34622U {
    public final RectF A00 = new RectF();

    private C34652X A00(Context context, ColorStateList colorStateList, float f2, float f3, float f4) {
        return new C34652X(context.getResources(), colorStateList, f2, f3, f4);
    }

    private C34652X A01(InterfaceC34612T interfaceC34612T) {
        return (C34652X) interfaceC34612T.A6E();
    }

    public final void A02(InterfaceC34612T interfaceC34612T) {
        Rect rect = new Rect();
        A01(interfaceC34612T).A0K(rect);
        interfaceC34612T.AFM((int) Math.ceil(A7K(interfaceC34612T)), (int) Math.ceil(A7J(interfaceC34612T)));
        interfaceC34612T.AFT(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final ColorStateList A61(InterfaceC34612T interfaceC34612T) {
        return A01(interfaceC34612T).A0F();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A6m(InterfaceC34612T interfaceC34612T) {
        return A01(interfaceC34612T).A0E();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7E(InterfaceC34612T interfaceC34612T) {
        return A01(interfaceC34612T).A0B();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7J(InterfaceC34612T interfaceC34612T) {
        return A01(interfaceC34612T).A0C();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7K(InterfaceC34612T interfaceC34612T) {
        return A01(interfaceC34612T).A0D();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7e(InterfaceC34612T interfaceC34612T) {
        return A01(interfaceC34612T).A0A();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public void A8h() {
        C34652X.A0G = new C5454ZY(this);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void A8i(InterfaceC34612T interfaceC34612T, Context context, ColorStateList colorStateList, float f2, float f3, float f4) {
        C34652X A00 = A00(context, colorStateList, f2, f3, f4);
        A00.A0L(interfaceC34612T.A7d());
        interfaceC34612T.AFA(A00);
        A02(interfaceC34612T);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AAs(InterfaceC34612T interfaceC34612T) {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void ACX(InterfaceC34612T interfaceC34612T) {
        A01(interfaceC34612T).A0L(interfaceC34612T.A7d());
        A02(interfaceC34612T);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AF9(InterfaceC34612T interfaceC34612T, ColorStateList colorStateList) {
        A01(interfaceC34612T).A0J(colorStateList);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AFF(InterfaceC34612T interfaceC34612T, float f2) {
        A01(interfaceC34612T).A0I(f2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AFL(InterfaceC34612T interfaceC34612T, float f2) {
        A01(interfaceC34612T).A0H(f2);
        A02(interfaceC34612T);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AFR(InterfaceC34612T interfaceC34612T, float f2) {
        A01(interfaceC34612T).A0G(f2);
        A02(interfaceC34612T);
    }
}
