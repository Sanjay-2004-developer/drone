package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.OG */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4761OG implements View.OnClickListener {
    public final /* synthetic */ C5040Sl A00;

    public ViewOnClickListenerC4761OG(C5040Sl c5040Sl) {
        this.A00 = c5040Sl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        AbstractC33510g abstractC33510g;
        AbstractC5510aS abstractC5510aS;
        Handler handler;
        Runnable runnable;
        AbstractC5510aS abstractC5510aS2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0P = true;
            z = this.A00.A0O;
            if (!z) {
                C5040Sl c5040Sl = this.A00;
                abstractC33510g = c5040Sl.A0d;
                c5040Sl.A0c(((C4213FH) abstractC33510g).A0G().toString());
                abstractC5510aS = this.A00.A0G;
                if (abstractC5510aS.A0H() >= 0) {
                    handler = this.A00.A09;
                    runnable = this.A00.A0j;
                    abstractC5510aS2 = this.A00.A0G;
                    handler.postDelayed(runnable, abstractC5510aS2.A0H());
                }
            }
            C5040Sl c5040Sl2 = this.A00;
            z2 = c5040Sl2.A0O;
            c5040Sl2.A0f(z2 ? false : true);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
