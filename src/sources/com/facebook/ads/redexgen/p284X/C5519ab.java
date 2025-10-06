package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.ab */
/* loaded from: assets/audience_network.dex */
public class C5519ab implements InterfaceC34191n {
    public final /* synthetic */ C4206FA A00;

    public C5519ab(C4206FA c4206fa) {
        this.A00 = c4206fa;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34191n
    public final void ACM(AdError adError) {
        InterfaceC337515 interfaceC337515;
        interfaceC337515 = this.A00.A01;
        interfaceC337515.ACq(this.A00, adError);
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC34191n
    public final void ACN() {
        AtomicBoolean atomicBoolean;
        InterfaceC337515 interfaceC337515;
        atomicBoolean = this.A00.A0C;
        atomicBoolean.set(true);
        interfaceC337515 = this.A00.A01;
        interfaceC337515.ACn(this.A00);
    }
}
