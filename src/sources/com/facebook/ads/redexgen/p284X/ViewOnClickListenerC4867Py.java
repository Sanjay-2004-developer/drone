package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Py */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4867Py implements View.OnClickListener {
    public final /* synthetic */ C4491Jr A00;

    public ViewOnClickListenerC4867Py(C4491Jr c4491Jr) {
        this.A00 = c4491Jr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C4427In c4427In;
        C5371YA c5371ya;
        C4964RX c4964rx;
        boolean A07;
        C4964RX c4964rx2;
        C4964RX c4964rx3;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            c4427In = this.A00.A03;
            c4427In.A04(EnumC4426Im.A0d, null);
            c5371ya = this.A00.A02;
            c5371ya.A0E().A37();
            c4964rx = this.A00.A00;
            if (c4964rx != null) {
                A07 = this.A00.A07();
                if (A07) {
                    c4964rx3 = this.A00.A00;
                    c4964rx3.setVolume(1.0f);
                } else {
                    c4964rx2 = this.A00.A00;
                    c4964rx2.setVolume(0.0f);
                }
                this.A00.A09();
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
