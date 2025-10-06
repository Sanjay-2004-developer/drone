package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.EQ */
/* loaded from: assets/audience_network.dex */
public class RunnableC4162EQ implements Runnable {
    public final /* synthetic */ C3998BT A00;

    public RunnableC4162EQ(C3998BT c3998bt) {
        this.A00 = c3998bt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
