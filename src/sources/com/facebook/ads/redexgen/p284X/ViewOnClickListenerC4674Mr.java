package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mr */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4674Mr implements View.OnClickListener {
    public final /* synthetic */ C4679Mw A00;

    public ViewOnClickListenerC4674Mr(C4679Mw c4679Mw) {
        this.A00 = c4679Mw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4678Mv interfaceC4678Mv;
        InterfaceC4678Mv interfaceC4678Mv2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4678Mv = this.A00.A04;
            if (interfaceC4678Mv == null) {
                return;
            }
            interfaceC4678Mv2 = this.A00.A04;
            interfaceC4678Mv2.AAr();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
