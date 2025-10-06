package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.AN */
/* loaded from: assets/audience_network.dex */
public class RunnableC3932AN implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C3935AQ A03;

    public RunnableC3932AN(C3935AQ c3935aq, int i2, long j2, long j3) {
        this.A03 = c3935aq;
        this.A00 = i2;
        this.A01 = j2;
        this.A02 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3936AR interfaceC3936AR;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC3936AR = this.A03.A01;
            interfaceC3936AR.AAe(this.A00, this.A01, this.A02);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
