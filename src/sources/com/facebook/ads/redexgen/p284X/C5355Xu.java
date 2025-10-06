package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Xu */
/* loaded from: assets/audience_network.dex */
public class C5355Xu implements InterfaceC4497Jy {
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4497Jy
    public final void AEc(Throwable th, Object obj) {
        if (obj instanceof InterfaceC37507P) {
            C5371YA adContext = ((InterfaceC37507P) obj).A5p();
            if (adContext != null) {
                adContext.A0I(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof C5371YA)) {
            return;
        }
        ((C5371YA) context).A0I(th);
    }
}
