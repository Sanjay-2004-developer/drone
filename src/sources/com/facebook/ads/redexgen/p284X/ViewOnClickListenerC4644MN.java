package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.MN */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4644MN implements View.OnClickListener {
    public final /* synthetic */ C4647MQ A00;

    public ViewOnClickListenerC4644MN(C4647MQ c4647mq) {
        this.A00 = c4647mq;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        InterfaceC4650MT interfaceC4650MT;
        InterfaceC4650MT interfaceC4650MT2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            z = this.A00.A05;
            if (z) {
                interfaceC4650MT2 = this.A00.A04;
                interfaceC4650MT2.A4I();
            } else {
                interfaceC4650MT = this.A00.A04;
                interfaceC4650MT.A4J();
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
