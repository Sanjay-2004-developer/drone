package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Aw */
/* loaded from: assets/audience_network.dex */
public class C3967Aw extends Thread {
    public final /* synthetic */ AbstractC5311XC A00;

    public C3967Aw(AbstractC5311XC abstractC5311XC) {
        this.A00 = abstractC5311XC;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0M();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
