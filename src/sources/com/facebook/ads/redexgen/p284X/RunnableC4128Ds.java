package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Ds */
/* loaded from: assets/audience_network.dex */
public class RunnableC4128Ds implements Runnable {
    public final /* synthetic */ RunnableC4131Dv A00;

    public RunnableC4128Ds(RunnableC4131Dv runnableC4131Dv) {
        this.A00 = runnableC4131Dv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
