package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.ag */
/* loaded from: assets/audience_network.dex */
public class C5524ag implements InterfaceC36946I {
    public final /* synthetic */ C4206FA A00;

    public C5524ag(C4206FA c4206fa) {
        this.A00 = c4206fa;
    }

    private void A00(boolean z) {
        InterfaceC337515 interfaceC337515;
        AtomicBoolean atomicBoolean;
        InterfaceC337515 interfaceC3375152;
        if (!z) {
            interfaceC337515 = this.A00.A01;
            interfaceC337515.ACq(this.A00, AdError.CACHE_ERROR);
        } else {
            atomicBoolean = this.A00.A0C;
            atomicBoolean.set(true);
            interfaceC3375152 = this.A00.A01;
            interfaceC3375152.ACn(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAn() {
        A00(false);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC36946I
    public final void AAw() {
        A00(true);
    }
}
