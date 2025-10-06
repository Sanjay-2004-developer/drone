package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.NC */
/* loaded from: assets/audience_network.dex */
public class RunnableC4695NC implements Runnable {
    public final /* synthetic */ C4696ND A00;
    public final /* synthetic */ InterfaceC4697NE A01;

    public RunnableC4695NC(C4696ND c4696nd, InterfaceC4697NE interfaceC4697NE) {
        this.A00 = c4696nd;
        this.A01 = interfaceC4697NE;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.AAY();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
