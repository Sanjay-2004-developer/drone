package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.bO */
/* loaded from: assets/audience_network.dex */
public final class C5561bO {
    public final C5572bZ A00;
    public final C5570bX A01;

    public C5561bO(AbstractC5577be abstractC5577be, C5570bX c5570bX, C5572bZ c5572bZ) {
        this.A00 = c5572bZ;
        this.A01 = c5570bX;
        abstractC5577be.A02(new C4232Fa(c5570bX));
    }

    public static C5561bO A00(AbstractC5577be abstractC5577be, InterfaceC5581bi interfaceC5581bi, InterfaceC4254Fw interfaceC4254Fw) {
        C5572bZ c5572bZ = new C5572bZ();
        C5570bX viewpointScanner = new C5570bX(interfaceC5581bi, new C4260G2(), interfaceC4254Fw, c5572bZ, new Handler(Looper.getMainLooper()));
        return new C5561bO(abstractC5577be, viewpointScanner, c5572bZ);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C5579bg c5579bg) {
        this.A00.A02(view, c5579bg);
    }

    public final void A03(InterfaceC5576bd interfaceC5576bd) {
        this.A01.A09(interfaceC5576bd);
    }

    public final void A04(InterfaceC5574bb interfaceC5574bb) {
        this.A01.A0A(interfaceC5574bb);
    }
}
