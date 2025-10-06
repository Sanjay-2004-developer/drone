package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.MF */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4636MF implements View.OnClickListener {
    public final /* synthetic */ C5083TS A00;

    public ViewOnClickListenerC4636MF(C5083TS c5083ts) {
        this.A00 = c5083ts;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4638MH interfaceC4638MH;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4638MH = this.A00.A07;
            interfaceC4638MH.ABN();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
