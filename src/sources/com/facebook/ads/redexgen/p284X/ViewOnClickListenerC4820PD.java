package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.PD */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4820PD implements View.OnClickListener {
    public final /* synthetic */ C4821PE A00;

    public ViewOnClickListenerC4820PD(C4821PE c4821pe) {
        this.A00 = c4821pe;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C36906E c36906e;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            c36906e = this.A00.A05;
            c36906e.performClick();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
