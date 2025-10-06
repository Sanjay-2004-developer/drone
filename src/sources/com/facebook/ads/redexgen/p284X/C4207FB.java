package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.FB */
/* loaded from: assets/audience_network.dex */
public class C4207FB extends AbstractC5495aD {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C4206FA A01;
    public final /* synthetic */ C5508aQ A02;
    public final /* synthetic */ C4196Ey A03;
    public final /* synthetic */ C5371YA A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4207FB(C4206FA c4206fa, boolean z, C5371YA c5371ya, C4196Ey c4196Ey, C5508aQ c5508aQ, int i2) {
        super(z);
        this.A01 = c4206fa;
        this.A04 = c5371ya;
        this.A03 = c4196Ey;
        this.A02 = c5508aQ;
        this.A00 = i2;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5495aD
    public final void A00() {
        InterfaceC337515 interfaceC337515;
        interfaceC337515 = this.A01.A01;
        interfaceC337515.ACq(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5495aD
    public final void A01(boolean z) {
        AtomicBoolean atomicBoolean;
        InterfaceC337515 interfaceC337515;
        C4206FA.A0D = null;
        if (z) {
            this.A04.A00().AF6(this.A03.A11(), this.A02.A0u());
        }
        if (this.A00 == 0) {
            atomicBoolean = this.A01.A0C;
            atomicBoolean.set(true);
            interfaceC337515 = this.A01.A01;
            interfaceC337515.ACn(this.A01);
        }
        this.A01.A0B(this.A04, this.A02, this.A00 + 1);
    }
}
