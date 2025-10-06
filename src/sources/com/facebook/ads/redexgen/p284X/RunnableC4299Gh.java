package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Gh */
/* loaded from: assets/audience_network.dex */
public class RunnableC4299Gh implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C5196VI A03;

    public RunnableC4299Gh(C5196VI c5196vi, int i2, long j2, long j3) {
        this.A03 = c5196vi;
        this.A00 = i2;
        this.A02 = j2;
        this.A01 = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4288GW interfaceC4288GW;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4288GW = this.A03.A07;
            interfaceC4288GW.AAh(this.A00, this.A02, this.A01);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
