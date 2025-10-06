package com.facebook.ads.redexgen.p284X;

import android.view.Surface;

/* renamed from: com.facebook.ads.redexgen.X.II */
/* loaded from: assets/audience_network.dex */
public class RunnableC4396II implements Runnable {
    public final /* synthetic */ Surface A00;
    public final /* synthetic */ C4398IK A01;

    public RunnableC4396II(C4398IK c4398ik, Surface surface) {
        this.A01 = c4398ik;
        this.A00 = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4399IL interfaceC4399IL;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4399IL = this.A01.A01;
            interfaceC4399IL.ACi(this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
