package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mh */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4664Mh implements View.OnClickListener {
    public final /* synthetic */ C4666Mj A00;

    public ViewOnClickListenerC4664Mh(C4666Mj c4666Mj) {
        this.A00 = c4666Mj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4650MT interfaceC4650MT;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4650MT = this.A00.A02;
            interfaceC4650MT.A8F();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
