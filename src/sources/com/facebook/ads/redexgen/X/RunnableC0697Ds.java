package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ds, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0697Ds implements Runnable {
    public final /* synthetic */ RunnableC0700Dv A00;

    public RunnableC0697Ds(RunnableC0700Dv runnableC0700Dv) {
        this.A00 = runnableC0700Dv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
