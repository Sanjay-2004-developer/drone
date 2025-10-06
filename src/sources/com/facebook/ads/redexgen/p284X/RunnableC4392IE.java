package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.IE */
/* loaded from: assets/audience_network.dex */
public class RunnableC4392IE implements Runnable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C4398IK A02;
    public final /* synthetic */ String A03;

    public RunnableC4392IE(C4398IK c4398ik, String str, long j2, long j3) {
        this.A02 = c4398ik;
        this.A03 = str;
        this.A01 = j2;
        this.A00 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4399IL interfaceC4399IL;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4399IL = this.A02.A01;
            interfaceC4399IL.ADK(this.A03, this.A01, this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
