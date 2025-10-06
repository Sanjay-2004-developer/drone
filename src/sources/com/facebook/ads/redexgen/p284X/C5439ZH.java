package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.ZH */
/* loaded from: assets/audience_network.dex */
public class C5439ZH implements InterfaceC35413n {
    public final /* synthetic */ C4153EH A00;
    public final /* synthetic */ C35363i A01;

    public C5439ZH(C4153EH c4153eh, C35363i c35363i) {
        this.A00 = c4153eh;
        this.A01 = c35363i;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35413n
    public final Object A4T(int i2) {
        C35343g compatInfo = this.A01.A00(i2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35413n
    public final List<Object> A5c(String str, int i2) {
        List<C35343g> A03 = this.A01.A03(str, i2);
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

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35413n
    public final Object A5d(int i2) {
        C35343g compatInfo = this.A01.A01(i2);
        if (compatInfo == null) {
            return null;
        }
        return compatInfo.A0M();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC35413n
    public final boolean ADn(int i2, int i3, Bundle bundle) {
        return this.A01.A04(i2, i3, bundle);
    }
}
