package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mo */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4671Mo implements View.OnClickListener {
    public final /* synthetic */ C5077TM A00;

    public ViewOnClickListenerC4671Mo(C5077TM c5077tm) {
        this.A00 = c5077tm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A8F();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
