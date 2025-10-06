package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.ZZ */
/* loaded from: assets/audience_network.dex */
public final class C5455ZZ implements InterfaceC34622U {
    private C34632V A00(InterfaceC34612T interfaceC34612T) {
        return (C34632V) interfaceC34612T.A6E();
    }

    public final void A01(InterfaceC34612T interfaceC34612T) {
        if (!interfaceC34612T.A87()) {
            interfaceC34612T.AFT(0, 0, 0, 0);
            return;
        }
        float A7E = A7E(interfaceC34612T);
        float A7e = A7e(interfaceC34612T);
        float elevation = C34652X.A00(A7E, A7e, interfaceC34612T.A7d());
        int vPadding = (int) Math.ceil(elevation);
        float elevation2 = C34652X.A01(A7E, A7e, interfaceC34612T.A7d());
        int ceil = (int) Math.ceil(elevation2);
        interfaceC34612T.AFT(vPadding, ceil, vPadding, ceil);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final ColorStateList A61(InterfaceC34612T interfaceC34612T) {
        return A00(interfaceC34612T).A05();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A6m(InterfaceC34612T interfaceC34612T) {
        return interfaceC34612T.A6F().getElevation();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7E(InterfaceC34612T interfaceC34612T) {
        return A00(interfaceC34612T).A03();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7J(InterfaceC34612T interfaceC34612T) {
        return A7e(interfaceC34612T) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7K(InterfaceC34612T interfaceC34612T) {
        return A7e(interfaceC34612T) * 2.0f;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final float A7e(InterfaceC34612T interfaceC34612T) {
        return A00(interfaceC34612T).A04();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void A8h() {
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void A8i(InterfaceC34612T interfaceC34612T, Context context, ColorStateList colorStateList, float f2, float f3, float f4) {
        C34632V background = new C34632V(colorStateList, f2);
        interfaceC34612T.AFA(background);
        View view = interfaceC34612T.A6F();
        view.setClipToOutline(true);
        view.setElevation(f3);
        AFL(interfaceC34612T, f4);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AAs(InterfaceC34612T interfaceC34612T) {
        AFL(interfaceC34612T, A7E(interfaceC34612T));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void ACX(InterfaceC34612T interfaceC34612T) {
        AFL(interfaceC34612T, A7E(interfaceC34612T));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AF9(InterfaceC34612T interfaceC34612T, ColorStateList colorStateList) {
        A00(interfaceC34612T).A08(colorStateList);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AFF(InterfaceC34612T interfaceC34612T, float f2) {
        interfaceC34612T.A6F().setElevation(f2);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AFL(InterfaceC34612T interfaceC34612T, float f2) {
        A00(interfaceC34612T).A07(f2, interfaceC34612T.A87(), interfaceC34612T.A7d());
        A01(interfaceC34612T);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34622U
    public final void AFR(InterfaceC34612T interfaceC34612T, float f2) {
        A00(interfaceC34612T).A06(f2);
    }
}
