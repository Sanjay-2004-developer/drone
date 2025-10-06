package com.facebook.ads.redexgen.p284X;

import android.graphics.Rect;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.ZO */
/* loaded from: assets/audience_network.dex */
public class C5445ZO implements InterfaceC349431 {
    public final Rect A00 = new Rect();
    public final /* synthetic */ C35233V A01;

    public C5445ZO(C35233V c35233v) {
        this.A01 = c35233v;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC349431
    public final C35263Y AAV(View view, C35263Y c35263y) {
        C35263Y A06 = C35103H.A06(view, c35263y);
        if (A06.A07()) {
            return A06;
        }
        Rect rect = this.A00;
        rect.left = A06.A03();
        rect.top = A06.A05();
        rect.right = A06.A04();
        rect.bottom = A06.A02();
        int i2 = this.A01.getChildCount();
        for (int count = 0; count < i2; count++) {
            C35263Y A05 = C35103H.A05(this.A01.getChildAt(count), A06);
            rect.left = Math.min(A05.A03(), rect.left);
            rect.top = Math.min(A05.A05(), rect.top);
            rect.right = Math.min(A05.A04(), rect.right);
            rect.bottom = Math.min(A05.A02(), rect.bottom);
        }
        int count2 = rect.left;
        C35263Y applied = A06.A06(count2, rect.top, rect.right, rect.bottom);
        return applied;
    }
}
