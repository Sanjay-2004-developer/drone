package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.bY */
/* loaded from: assets/audience_network.dex */
public class RunnableC5571bY implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C5570bX A01;

    public RunnableC5571bY(C5570bX c5570bX, int i2) {
        this.A01 = c5570bX;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InterfaceC4982Rp interfaceC4982Rp;
        Handler handler;
        Runnable runnable;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            z = this.A01.A01;
            if (z) {
                C5570bX c5570bX = this.A01;
                interfaceC4982Rp = c5570bX.A05;
                c5570bX.A04(interfaceC4982Rp.AAE());
                handler = this.A01.A04;
                runnable = this.A01.A09;
                handler.postDelayed(runnable, this.A00);
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
