package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Nd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0935Nd implements View.OnClickListener {
    public final /* synthetic */ C0938Ng A00;

    public ViewOnClickListenerC0935Nd(C0938Ng c0938Ng) {
        this.A00 = c0938Ng;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC0937Nf interfaceC0937Nf;
        AbstractC0898Ls abstractC0898Ls;
        View[] viewArr;
        RX rx;
        RX rx2;
        RX rx3;
        AbstractC0898Ls abstractC0898Ls2;
        if (K0.A02(this)) {
            return;
        }
        try {
            interfaceC0937Nf = this.A00.A04;
            interfaceC0937Nf.ABz();
            abstractC0898Ls = this.A00.A00;
            if (abstractC0898Ls != null) {
                abstractC0898Ls2 = this.A00.A00;
                LV.A0L(abstractC0898Ls2);
            }
            viewArr = this.A00.A06;
            for (View view2 : viewArr) {
                LV.A0N(view2, 0);
            }
            LV.A0J(this.A00);
            rx = this.A00.A05;
            if (rx == null) {
                return;
            }
            rx2 = this.A00.A05;
            LV.A0N(rx2, 0);
            rx3 = this.A00.A05;
            rx3.A0b(EnumC0993Pj.A02, 14);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
