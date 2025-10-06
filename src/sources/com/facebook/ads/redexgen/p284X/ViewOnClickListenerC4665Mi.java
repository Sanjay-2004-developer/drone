package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mi */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4665Mi implements View.OnClickListener {
    public final /* synthetic */ C34522K A00;
    public final /* synthetic */ C4652MV A01;
    public final /* synthetic */ C4666Mj A02;

    public ViewOnClickListenerC4665Mi(C4666Mj c4666Mj, C4652MV c4652mv, C34522K c34522k) {
        this.A02 = c4666Mj;
        this.A01 = c4652mv;
        this.A00 = c34522k;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4650MT interfaceC4650MT;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            interfaceC4650MT = this.A02.A02;
            interfaceC4650MT.ACF(this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
