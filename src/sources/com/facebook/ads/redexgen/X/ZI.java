package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public class ZI implements InterfaceC04633k {
    public final /* synthetic */ EI A00;
    public final /* synthetic */ C04613i A01;

    public ZI(EI ei, C04613i c04613i) {
        this.A00 = ei;
        this.A01 = c04613i;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04633k
    public final Object A4T(int i2) {
        C04593g compatInfo = this.A01.A00(i2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04633k
    public final List<Object> A5c(String str, int i2) {
        List<C04593g> A03 = this.A01.A03(str, i2);
        if (A03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int infoCount = A03.size();
        for (int i3 = 0; i3 < infoCount; i3++) {
            arrayList.add(A03.get(i3).A0M());
        }
        return arrayList;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04633k
    public final boolean ADn(int i2, int i3, Bundle bundle) {
        return this.A01.A04(i2, i3, bundle);
    }
}
