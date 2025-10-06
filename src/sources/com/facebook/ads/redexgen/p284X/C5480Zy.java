package com.facebook.ads.redexgen.p284X;

import android.os.Message;

/* renamed from: com.facebook.ads.redexgen.X.Zy */
/* loaded from: assets/audience_network.dex */
public class C5480Zy extends AbstractRunnableC4494Jv {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ AbstractC5478Zw A01;

    public C5480Zy(AbstractC5478Zw abstractC5478Zw, Message message) {
        this.A01 = abstractC5478Zw;
        this.A00 = message;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractRunnableC4494Jv
    public final void A01() {
        InterfaceC343725 interfaceC343725;
        interfaceC343725 = this.A01.A04;
        interfaceC343725.A8M(this.A00);
    }
}
