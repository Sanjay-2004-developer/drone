package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.ac */
/* loaded from: assets/audience_network.dex */
public class C5520ac implements InterfaceC36665p {
    public final /* synthetic */ C4206FA A00;

    public C5520ac(C4206FA c4206fa) {
        this.A00 = c4206fa;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAW() {
        AtomicBoolean atomicBoolean;
        InterfaceC337515 interfaceC337515;
        atomicBoolean = this.A00.A0C;
        atomicBoolean.set(true);
        interfaceC337515 = this.A00.A01;
        interfaceC337515.ACn(this.A00);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36665p
    public final void AAX() {
        InterfaceC337515 interfaceC337515;
        interfaceC337515 = this.A00.A01;
        interfaceC337515.ACq(this.A00, AdError.CACHE_ERROR);
    }
}
