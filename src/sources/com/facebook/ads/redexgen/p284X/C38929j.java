package com.facebook.ads.redexgen.p284X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.9j */
/* loaded from: assets/audience_network.dex */
public final class C38929j extends C4993S0 {
    public static String[] A00 = {"4DJOkXe9rib7uWc4nLa4kcuSPdxs7gf4", "Dyxr4XzeXsq4jjw5BU630cyoQdL32ISv", "MScpZjpz", "3XC0FNsyX3k6WX9dbHhU9IwCEOagJZ1X", "JEKgPGdFYfe9RoD8dW0t8x0Mvi1GtEmi", "N5tdloXdcly7PUtxD1ZshZXdUDk2Lr2A", "5elKCHWntj6O1Wqi1faAvLWvEV4yzp2T", "JBMx9492vmjOwkRP6"};

    public C38929j(C34562O c34562o, int i2, List<C4819PC> list, C4906Qb c4906Qb, Bundle bundle) {
        super(c34562o, i2, list, c4906Qb, bundle);
        c34562o.A1k(this);
        this.A03 = new C5073TI(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00() {
        int A27 = this.A0C.A27();
        if (this.A05 == null || A27 == -1) {
            return;
        }
        int curPos = this.A05.size();
        if (A27 < curPos - 1) {
            int curPos2 = A27 + 1;
            A0V(curPos2);
        }
    }

    private void A01(int i2) {
        int visibleItem = this.A0C.A28();
        int lastVisibleItem = this.A0C.A29();
        int firstVisibleItem = this.A0C.A27();
        if (firstVisibleItem != visibleItem) {
            A0S(visibleItem);
        }
        if (firstVisibleItem != lastVisibleItem) {
            A0S(lastVisibleItem);
        }
        A0T(firstVisibleItem);
        A0W(visibleItem, lastVisibleItem, i2);
    }

    @Override // com.facebook.ads.redexgen.p284X.C4993S0, com.facebook.ads.redexgen.p284X.AbstractC35964h
    public final void A0L(C4149ED c4149ed, int i2) {
    }

    @Override // com.facebook.ads.redexgen.p284X.C4993S0, com.facebook.ads.redexgen.p284X.AbstractC35964h
    public final void A0M(C4149ED c4149ed, int i2, int i3) {
        if (this.A0C.A27() != -1) {
            AbstractC5039Sk abstractC5039Sk = (AbstractC5039Sk) this.A0C.A1q(this.A0C.A27());
            if (A00[2].length() == 4) {
                throw new RuntimeException();
            }
            String[] strArr = A00;
            strArr[3] = "IxYVUA16uQkbjXwNztolao4gyOA0tKzF";
            strArr[6] = "jcO9EzcXxFOxyF2BSjZiD0vteRj0mA5y";
            if (abstractC5039Sk != null && abstractC5039Sk.A17() && !abstractC5039Sk.A16()) {
                abstractC5039Sk.A14();
            }
            A01(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C4993S0
    public final void A0Y(View view, boolean z) {
        view.setAlpha(z ? 1.0f : 0.8f);
    }

    @Override // com.facebook.ads.redexgen.p284X.C4993S0
    public final void A0a(AbstractC5039Sk abstractC5039Sk, boolean z) {
        A0Y(abstractC5039Sk, z);
        if (!z && abstractC5039Sk.A16()) {
            abstractC5039Sk.A13();
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C4993S0
    public final boolean A0b(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.75f;
    }

    public final C4906Qb A0c() {
        return this.A04;
    }

    public final void A0d(C4906Qb c4906Qb) {
        this.A04 = c4906Qb;
    }

    public final void A0e(List<C4819PC> list) {
        this.A05 = list;
    }
}
