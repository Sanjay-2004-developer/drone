package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Dt */
/* loaded from: assets/audience_network.dex */
public class RunnableC4129Dt implements Runnable {
    public final /* synthetic */ RunnableC4131Dv A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC4129Dt(RunnableC4131Dv runnableC4131Dv, Throwable th) {
        this.A00 = runnableC4131Dv;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean A0G;
        boolean A0F;
        boolean A0F2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            RunnableC4131Dv runnableC4131Dv = this.A00;
            Throwable th = this.A01;
            A0G = runnableC4131Dv.A0G(1, th != null ? 4 : 2, th);
            if (A0G) {
                return;
            }
            A0F = this.A00.A0F(6, 3);
            if (A0F) {
                return;
            }
            A0F2 = this.A00.A0F(7, 0);
            if (!A0F2) {
                throw new IllegalStateException();
            }
        } catch (Throwable th2) {
            C4499K0.A00(th2, this);
        }
    }
}
