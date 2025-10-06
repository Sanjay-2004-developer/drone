package com.facebook.ads.redexgen.X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Mr, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0923Mr implements View.OnClickListener {
    public final /* synthetic */ C0928Mw A00;

    public ViewOnClickListenerC0923Mr(C0928Mw c0928Mw) {
        this.A00 = c0928Mw;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC0927Mv interfaceC0927Mv;
        InterfaceC0927Mv interfaceC0927Mv2;
        if (K0.A02(this)) {
            return;
        }
        try {
            interfaceC0927Mv = this.A00.A04;
            if (interfaceC0927Mv == null) {
                return;
            }
            interfaceC0927Mv2 = this.A00.A04;
            interfaceC0927Mv2.AAr();
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
