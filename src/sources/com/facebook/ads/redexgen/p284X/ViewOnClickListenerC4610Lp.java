package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Lp */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4610Lp implements View.OnClickListener {
    public final /* synthetic */ C34031X A00;
    public final /* synthetic */ C4427In A01;
    public final /* synthetic */ C4611Lq A02;
    public final /* synthetic */ InterfaceC4614Lt A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC4610Lp(C4611Lq c4611Lq, C4427In c4427In, InterfaceC4614Lt interfaceC4614Lt, String str, C34031X c34031x) {
        this.A02 = c4611Lq;
        this.A01 = c4427In;
        this.A03 = interfaceC4614Lt;
        this.A04 = str;
        this.A00 = c34031x;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C34482G c34482g;
        C5371YA c5371ya;
        C5371YA c5371ya2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A01.A04(EnumC4426Im.A0A, null);
            c34482g = this.A02.A02;
            c5371ya = this.A02.A03;
            if (c34482g.A0O(c5371ya.A01(), true)) {
                this.A03.A98(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                C4532KZ c4532kz = new C4532KZ();
                c5371ya2 = this.A02.A03;
                C4532KZ.A0L(c4532kz, c5371ya2, C4535Kc.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
