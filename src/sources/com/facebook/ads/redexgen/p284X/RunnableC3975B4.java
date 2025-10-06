package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.B4 */
/* loaded from: assets/audience_network.dex */
public class RunnableC3975B4 implements Runnable {
    public final /* synthetic */ C3978B7 A00;
    public final /* synthetic */ InterfaceC3979B8 A01;

    public RunnableC3975B4(C3978B7 c3978b7, InterfaceC3979B8 interfaceC3979B8) {
        this.A00 = c3978b7;
        this.A01 = interfaceC3979B8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.ABB();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
