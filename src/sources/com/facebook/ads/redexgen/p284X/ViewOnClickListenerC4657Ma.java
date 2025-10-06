package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ma */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4657Ma implements View.OnClickListener {
    public final /* synthetic */ C5078TN A00;

    public ViewOnClickListenerC4657Ma(C5078TN c5078tn) {
        this.A00 = c5078tn;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A8F();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
