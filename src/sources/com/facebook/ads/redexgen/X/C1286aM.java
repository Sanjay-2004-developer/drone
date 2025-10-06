package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.EnumSet;

/* renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C1286aM implements InterfaceC04061e {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC1292aS A01;
    public final /* synthetic */ C1290aQ A02;
    public final /* synthetic */ InterfaceC04061e A03;
    public final /* synthetic */ C04071f A04;
    public final /* synthetic */ YA A05;
    public final /* synthetic */ EnumSet A06;

    public C1286aM(C04071f c04071f, YA ya, AbstractC1292aS abstractC1292aS, C1290aQ c1290aQ, int i2, InterfaceC04061e interfaceC04061e, EnumSet enumSet) {
        this.A04 = c04071f;
        this.A05 = ya;
        this.A01 = abstractC1292aS;
        this.A02 = c1290aQ;
        this.A00 = i2;
        this.A03 = interfaceC04061e;
        this.A06 = enumSet;
    }

    private final void A00() {
        if (this.A00 + 1 >= this.A02.A0q()) {
            return;
        }
        C04071f c04071f = this.A04;
        YA ya = this.A05;
        EnumSet enumSet = this.A06;
        C1290aQ c1290aQ = this.A02;
        c04071f.A0A(ya, enumSet, c1290aQ, c1290aQ.A0t(this.A00 + 1), this.A00 + 1, this.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04061e
    public final void AAP(AdError adError) {
        if (this.A00 == 0) {
            this.A03.AAP(adError);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04061e
    public final void AAQ() {
        this.A05.A00().AF6(this.A01.A11(), this.A02.A0u());
        if (this.A00 == 0) {
            this.A03.AAQ();
        }
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04061e
    public final void AEL() {
        if (this.A00 == 0) {
            this.A03.AEL();
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04061e
    public final void AG1() {
        if (this.A00 == 0) {
            this.A03.AG1();
        }
    }
}
