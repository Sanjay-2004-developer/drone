package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.IJ */
/* loaded from: assets/audience_network.dex */
public class RunnableC4397IJ implements Runnable {
    public final /* synthetic */ C3965Au A00;
    public final /* synthetic */ C4398IK A01;

    public RunnableC4397IJ(C4398IK c4398ik, C3965Au c3965Au) {
        this.A01 = c4398ik;
        this.A00 = c3965Au;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4399IL interfaceC4399IL;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A00();
            interfaceC4399IL = this.A01.A01;
            interfaceC4399IL.ADL(this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
