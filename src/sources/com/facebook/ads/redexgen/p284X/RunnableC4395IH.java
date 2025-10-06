package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.IH */
/* loaded from: assets/audience_network.dex */
public class RunnableC4395IH implements Runnable {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ C4398IK A04;

    public RunnableC4395IH(C4398IK c4398ik, int i2, int i3, int i4, float f2) {
        this.A04 = c4398ik;
        this.A03 = i2;
        this.A01 = i3;
        this.A02 = i4;
        this.A00 = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4399IL interfaceC4399IL;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4399IL = this.A04.A01;
            interfaceC4399IL.ADV(this.A03, this.A01, this.A02, this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
