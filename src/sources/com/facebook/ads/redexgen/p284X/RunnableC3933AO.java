package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.AO */
/* loaded from: assets/audience_network.dex */
public class RunnableC3933AO implements Runnable {
    public final /* synthetic */ C3935AQ A00;
    public final /* synthetic */ C3965Au A01;

    public RunnableC3933AO(C3935AQ c3935aq, C3965Au c3965Au) {
        this.A00 = c3935aq;
        this.A01 = c3965Au;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3936AR interfaceC3936AR;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.A00();
            interfaceC3936AR = this.A00.A01;
            interfaceC3936AR.AAa(this.A01);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
