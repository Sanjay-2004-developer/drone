package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mb */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4658Mb implements View.OnClickListener {
    public final /* synthetic */ C4652MV A00;
    public final /* synthetic */ C5078TN A01;

    public ViewOnClickListenerC4658Mb(C5078TN c5078tn, C4652MV c4652mv) {
        this.A01 = c5078tn;
        this.A00 = c4652mv;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.AC6(EnumC34502I.A03);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
