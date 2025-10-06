package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mf */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4662Mf implements View.OnClickListener {
    public final /* synthetic */ C34522K A00;
    public final /* synthetic */ C4652MV A01;
    public final /* synthetic */ C5078TN A02;

    public ViewOnClickListenerC4662Mf(C5078TN c5078tn, C4652MV c4652mv, C34522K c34522k) {
        this.A02 = c5078tn;
        this.A01 = c4652mv;
        this.A00 = c34522k;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A0B.ACF(this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
