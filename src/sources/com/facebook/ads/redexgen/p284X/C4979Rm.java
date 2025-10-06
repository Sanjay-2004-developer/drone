package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Rm */
/* loaded from: assets/audience_network.dex */
public class C4979Rm implements InterfaceC36325H {
    public final /* synthetic */ C36345J A00;
    public final /* synthetic */ C37447H A01;

    public C4979Rm(C37447H c37447h, C36345J c36345j) {
        this.A01 = c37447h;
        this.A00 = c36345j;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36325H
    public final boolean A8k() {
        boolean A0a;
        boolean A0b;
        if (!this.A01.A0Z()) {
            A0a = this.A01.A0a();
            if (A0a) {
                return true;
            }
            A0b = this.A01.A0b();
            return A0b;
        }
        this.A01.A0Y(this.A00);
        return true;
    }
}
