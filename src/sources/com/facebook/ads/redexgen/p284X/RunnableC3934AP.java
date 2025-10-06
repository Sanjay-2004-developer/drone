package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.AP */
/* loaded from: assets/audience_network.dex */
public class RunnableC3934AP implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C3935AQ A01;

    public RunnableC3934AP(C3935AQ c3935aq, int i2) {
        this.A01 = c3935aq;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3936AR interfaceC3936AR;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC3936AR = this.A01.A01;
            interfaceC3936AR.AAd(this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
