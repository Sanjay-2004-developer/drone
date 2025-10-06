package com.facebook.ads.redexgen.p284X;

import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.QK */
/* loaded from: assets/audience_network.dex */
public class RunnableC4889QK implements Runnable {
    public final /* synthetic */ C4892QN A00;

    public RunnableC4889QK(C4892QN c4892qn) {
        this.A00 = c4892qn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        Handler handler2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
            handler = this.A00.A04;
            handler.removeCallbacks(this);
            handler2 = this.A00.A04;
            handler2.postDelayed(this, 250L);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
