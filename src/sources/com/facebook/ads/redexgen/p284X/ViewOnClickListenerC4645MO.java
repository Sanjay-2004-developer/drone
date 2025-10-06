package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.MO */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4645MO implements View.OnClickListener {
    public final /* synthetic */ C4647MQ A00;

    public ViewOnClickListenerC4645MO(C4647MQ c4647mq) {
        this.A00 = c4647mq;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4650MT interfaceC4650MT;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4650MT = this.A00.A04;
            interfaceC4650MT.A99();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
