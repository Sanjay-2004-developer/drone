package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.ER */
/* loaded from: assets/audience_network.dex */
public class RunnableC4163ER implements Runnable {
    public final /* synthetic */ C3998BT A00;

    public RunnableC4163ER(C3998BT c3998bt) {
        this.A00 = c3998bt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InterfaceC5221Vh interfaceC5221Vh;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            z = this.A00.A0G;
            if (!z) {
                interfaceC5221Vh = this.A00.A08;
                interfaceC5221Vh.AAx(this.A00);
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
