package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ne */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4723Ne implements View.OnClickListener {
    public final /* synthetic */ C4725Ng A00;

    public ViewOnClickListenerC4723Ne(C4725Ng c4725Ng) {
        this.A00 = c4725Ng;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A04();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
