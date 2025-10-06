package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.View;

/* loaded from: assets/audience_network.dex */
public class OG implements View.OnClickListener {
    public final /* synthetic */ C1073Sl A00;

    public OG(C1073Sl c1073Sl) {
        this.A00 = c1073Sl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        AbstractC03830g abstractC03830g;
        AbstractC1292aS abstractC1292aS;
        Handler handler;
        Runnable runnable;
        AbstractC1292aS abstractC1292aS2;
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0P = true;
            z = this.A00.A0O;
            if (!z) {
                C1073Sl c1073Sl = this.A00;
                abstractC03830g = c1073Sl.A0d;
                c1073Sl.A0c(((FH) abstractC03830g).A0G().toString());
                abstractC1292aS = this.A00.A0G;
                if (abstractC1292aS.A0H() >= 0) {
                    handler = this.A00.A09;
                    runnable = this.A00.A0j;
                    abstractC1292aS2 = this.A00.A0G;
                    handler.postDelayed(runnable, abstractC1292aS2.A0H());
                }
            }
            C1073Sl c1073Sl2 = this.A00;
            z2 = c1073Sl2.A0O;
            c1073Sl2.A0f(z2 ? false : true);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
