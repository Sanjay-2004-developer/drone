package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.MW */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4653MW implements View.OnClickListener {
    public final /* synthetic */ C5079TO A00;

    public ViewOnClickListenerC4653MW(C5079TO c5079to) {
        this.A00 = c5079to;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A4J();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
