package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.ae */
/* loaded from: assets/audience_network.dex */
public class C5522ae implements InterfaceC36665p {
    public final /* synthetic */ C4206FA A00;
    public final /* synthetic */ boolean A01;

    public C5522ae(C4206FA c4206fa, boolean z) {
        this.A00 = c4206fa;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAW() {
        C5371YA c5371ya;
        AtomicBoolean atomicBoolean;
        InterfaceC337515 interfaceC337515;
        C5371YA c5371ya2;
        AbstractC33821C abstractC33821C;
        c5371ya = this.A00.A04;
        if (!C4403IP.A1S(c5371ya) || !this.A01) {
            atomicBoolean = this.A00.A0C;
            atomicBoolean.set(true);
            interfaceC337515 = this.A00.A01;
            interfaceC337515.ACn(this.A00);
            return;
        }
        C4206FA c4206fa = this.A00;
        c5371ya2 = c4206fa.A04;
        abstractC33821C = this.A00.A03;
        c4206fa.A06 = C4789Oi.A01(c5371ya2, (C4196Ey) abstractC33821C, 0, new C5523af(this));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAX() {
        InterfaceC337515 interfaceC337515;
        interfaceC337515 = this.A00.A01;
        interfaceC337515.ACq(this.A00, AdError.CACHE_ERROR);
    }
}
