package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Yy */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5421Yy extends AbstractC35874Y {
    public static String[] A01 = {"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    public boolean A00 = true;

    public abstract boolean A0R(AbstractC36094u abstractC36094u);

    public abstract boolean A0S(AbstractC36094u abstractC36094u);

    public abstract boolean A0T(AbstractC36094u abstractC36094u, int i2, int i3, int i4, int i5);

    public abstract boolean A0U(AbstractC36094u abstractC36094u, AbstractC36094u abstractC36094u2, int i2, int i3, int i4, int i5);

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final boolean A0D(AbstractC36094u abstractC36094u) {
        return !this.A00 || abstractC36094u.A0b();
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final boolean A0E(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2) {
        if (c35864x != null && (c35864x.A01 != c35864x2.A01 || c35864x.A03 != c35864x2.A03)) {
            return A0T(abstractC36094u, c35864x.A01, c35864x.A03, c35864x2.A01, c35864x2.A03);
        }
        return A0R(abstractC36094u);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final boolean A0F(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2) {
        int i2 = c35864x.A01;
        int i3 = c35864x.A03;
        View view = abstractC36094u.A0H;
        int oldLeft = c35864x2 == null ? view.getLeft() : c35864x2.A01;
        int oldTop = c35864x2 == null ? view.getTop() : c35864x2.A03;
        if (!abstractC36094u.A0c() && (i2 != oldLeft || i3 != oldTop)) {
            view.layout(oldLeft, oldTop, view.getWidth() + oldLeft, view.getHeight() + oldTop);
            return A0T(abstractC36094u, i2, i3, oldLeft, oldTop);
        }
        return A0S(abstractC36094u);
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final boolean A0G(AbstractC36094u abstractC36094u, C35864X c35864x, C35864X c35864x2) {
        if (c35864x.A01 != c35864x2.A01 || c35864x.A03 != c35864x2.A03) {
            return A0T(abstractC36094u, c35864x.A01, c35864x.A03, c35864x2.A01, c35864x2.A03);
        }
        A0O(abstractC36094u);
        return false;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC35874Y
    public final boolean A0H(AbstractC36094u abstractC36094u, AbstractC36094u abstractC36094u2, C35864X c35864x, C35864X c35864x2) {
        int fromTop;
        int toLeft;
        int i2 = c35864x.A01;
        int fromLeft = c35864x.A03;
        if (abstractC36094u2.A0h()) {
            fromTop = c35864x.A01;
            toLeft = c35864x.A03;
        } else {
            fromTop = c35864x2.A01;
            toLeft = c35864x2.A03;
        }
        int toTop = A01[1].length();
        if (toTop != 14) {
            throw new RuntimeException();
        }
        A01[1] = "7F8ns227Orjao7";
        return A0U(abstractC36094u, abstractC36094u2, i2, fromLeft, fromTop, toLeft);
    }

    public final void A0N(AbstractC36094u abstractC36094u) {
        A0C(abstractC36094u);
    }

    public final void A0O(AbstractC36094u abstractC36094u) {
        A0C(abstractC36094u);
    }

    public final void A0P(AbstractC36094u abstractC36094u) {
        A0C(abstractC36094u);
    }

    public final void A0Q(AbstractC36094u abstractC36094u, boolean z) {
        A0C(abstractC36094u);
    }
}
