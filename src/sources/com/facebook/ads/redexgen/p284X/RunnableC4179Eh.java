package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Eh */
/* loaded from: assets/audience_network.dex */
public class RunnableC4179Eh implements Runnable {
    public final /* synthetic */ C4181Ej A00;
    public final /* synthetic */ C4183El A01;
    public final /* synthetic */ InterfaceC4184Em A02;

    public RunnableC4179Eh(C4181Ej c4181Ej, InterfaceC4184Em interfaceC4184Em, C4183El c4183El) {
        this.A00 = c4181Ej;
        this.A02 = interfaceC4184Em;
        this.A01 = c4183El;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A02.AB8(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
