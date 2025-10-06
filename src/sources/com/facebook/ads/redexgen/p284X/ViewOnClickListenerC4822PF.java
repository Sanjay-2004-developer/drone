package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.PF */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4822PF implements View.OnClickListener {
    public final /* synthetic */ C4825PI A00;

    public ViewOnClickListenerC4822PF(C4825PI c4825pi) {
        this.A00 = c4825pi;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4824PH interfaceC4824PH;
        EnumC4823PG enumC4823PG;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4824PH = this.A00.A02;
            enumC4823PG = this.A00.A01;
            interfaceC4824PH.AD6(enumC4823PG);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
