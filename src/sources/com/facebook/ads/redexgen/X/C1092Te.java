package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Te, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1092Te implements InterfaceC0868Km {
    public static String[] A02 = {"loUGRX1wFwfO8pi8DgxPrGsPJe85sO42", "t9Fx4", "3oarn8HbUVUj6u6EULIVhfy23k9jn", "", "MOoTM", "MayuUyWiOMYLrKJeDUJbe9Zh46", "X9niQtR04keYRbnSLMpJZHmvyyUcrdIf", "5gFPyDfRsmHweMwy7A1yA2IFiPZ"};
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC1091Td A01;

    public C1092Te(AbstractC1091Td abstractC1091Td, int i2) {
        this.A01 = abstractC1091Td;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0868Km
    public final void AAv() {
        InterfaceC0899Lt interfaceC0899Lt;
        this.A01.A03 = false;
        this.A01.A0U();
        this.A01.A0E.setToolbarActionMode(this.A01.getCloseButtonStyle());
        if (this.A01.A07) {
            PU pu = this.A01.A06;
            if (A02[2].length() == 15) {
                throw new RuntimeException();
            }
            String[] strArr = A02;
            strArr[7] = "KtnVXPQG8pyake3V1oVxr2XzOzf";
            strArr[3] = "";
            if (pu != null) {
                this.A01.A06.A05();
                interfaceC0899Lt = this.A01.A09;
                interfaceC0899Lt.A3z(new TQ().A5o());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0868Km
    public final void ACZ(float f2) {
        this.A01.A0E.setProgress(100.0f * (1.0f - (f2 / this.A00)));
    }
}
