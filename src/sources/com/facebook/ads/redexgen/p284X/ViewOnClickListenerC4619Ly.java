package com.facebook.ads.redexgen.p284X;

import android.view.View;
import com.facebook.ads.internal.view.FullScreenAdToolbar;

/* renamed from: com.facebook.ads.redexgen.X.Ly */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC4619Ly implements View.OnClickListener {
    public final /* synthetic */ FullScreenAdToolbar A00;

    public ViewOnClickListenerC4619Ly(FullScreenAdToolbar fullScreenAdToolbar) {
        this.A00 = fullScreenAdToolbar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC4612Lr interfaceC4612Lr;
        C4635ME c4635me;
        InterfaceC4612Lr interfaceC4612Lr2;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4612Lr = this.A00.A02;
            if (interfaceC4612Lr != null) {
                c4635me = this.A00.A07;
                if (c4635me.A04()) {
                    interfaceC4612Lr2 = this.A00.A02;
                    interfaceC4612Lr2.AAr();
                }
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
