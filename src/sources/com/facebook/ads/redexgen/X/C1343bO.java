package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.bO, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1343bO {
    public final C1354bZ A00;
    public final C1352bX A01;

    public C1343bO(AbstractC1359be abstractC1359be, C1352bX c1352bX, C1354bZ c1354bZ) {
        this.A00 = c1354bZ;
        this.A01 = c1352bX;
        abstractC1359be.A02(new C0731Fa(c1352bX));
    }

    public static C1343bO A00(AbstractC1359be abstractC1359be, InterfaceC1363bi interfaceC1363bi, InterfaceC0753Fw interfaceC0753Fw) {
        C1354bZ c1354bZ = new C1354bZ();
        C1352bX viewpointScanner = new C1352bX(interfaceC1363bi, new G2(), interfaceC0753Fw, c1354bZ, new Handler(Looper.getMainLooper()));
        return new C1343bO(abstractC1359be, viewpointScanner, c1354bZ);
    }

    public final void A01(View view) {
        this.A00.A01(view);
    }

    public final void A02(View view, C1361bg c1361bg) {
        this.A00.A02(view, c1361bg);
    }

    public final void A03(InterfaceC1358bd interfaceC1358bd) {
        this.A01.A09(interfaceC1358bd);
    }

    public final void A04(InterfaceC1356bb interfaceC1356bb) {
        this.A01.A0A(interfaceC1356bb);
    }
}
