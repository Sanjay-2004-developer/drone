package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.EZ */
/* loaded from: assets/audience_network.dex */
public class RunnableC4171EZ implements Runnable {
    public final /* synthetic */ C4181Ej A00;
    public final /* synthetic */ InterfaceC4184Em A01;

    public RunnableC4171EZ(C4181Ej c4181Ej, InterfaceC4184Em interfaceC4184Em) {
        this.A00 = c4181Ej;
        this.A01 = interfaceC4184Em;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.AC4(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
