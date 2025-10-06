package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Nd */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4722Nd implements View.OnClickListener {
    public final /* synthetic */ C4725Ng A00;

    public ViewOnClickListenerC4722Nd(C4725Ng c4725Ng) {
        this.A00 = c4725Ng;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4724Nf interfaceC4724Nf;
        AbstractC4613Ls abstractC4613Ls;
        View[] viewArr;
        C4964RX c4964rx;
        C4964RX c4964rx2;
        C4964RX c4964rx3;
        AbstractC4613Ls abstractC4613Ls2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4724Nf = this.A00.A04;
            interfaceC4724Nf.ABz();
            abstractC4613Ls = this.A00.A00;
            if (abstractC4613Ls != null) {
                abstractC4613Ls2 = this.A00.A00;
                C4590LV.A0L(abstractC4613Ls2);
            }
            viewArr = this.A00.A06;
            for (View view2 : viewArr) {
                C4590LV.A0N(view2, 0);
            }
            C4590LV.A0J(this.A00);
            c4964rx = this.A00.A05;
            if (c4964rx == null) {
                return;
            }
            c4964rx2 = this.A00.A05;
            C4590LV.A0N(c4964rx2, 0);
            c4964rx3 = this.A00.A05;
            c4964rx3.A0b(EnumC4852Pj.A02, 14);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
