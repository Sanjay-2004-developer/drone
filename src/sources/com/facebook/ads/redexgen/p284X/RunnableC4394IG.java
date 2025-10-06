package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.IG */
/* loaded from: assets/audience_network.dex */
public class RunnableC4394IG implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C4398IK A02;

    public RunnableC4394IG(C4398IK c4398ik, int i2, long j2) {
        this.A02 = c4398ik;
        this.A00 = i2;
        this.A01 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4399IL interfaceC4399IL;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4399IL = this.A02.A01;
            interfaceC4399IL.ABD(this.A00, this.A01);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
