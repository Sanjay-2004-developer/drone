package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.bY, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC1353bY implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1352bX A01;

    public RunnableC1353bY(C1352bX c1352bX, int i2) {
        this.A01 = c1352bX;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InterfaceC1051Rp interfaceC1051Rp;
        Handler handler;
        Runnable runnable;
        if (K0.A02(this)) {
            return;
        }
        try {
            z = this.A01.A01;
            if (z) {
                C1352bX c1352bX = this.A01;
                interfaceC1051Rp = c1352bX.A05;
                c1352bX.A04(interfaceC1051Rp.AAE());
                handler = this.A01.A04;
                runnable = this.A01.A09;
                handler.postDelayed(runnable, this.A00);
            }
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
