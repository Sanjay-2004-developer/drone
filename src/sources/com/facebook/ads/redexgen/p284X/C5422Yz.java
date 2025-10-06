package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: com.facebook.ads.redexgen.X.Yz */
/* loaded from: assets/audience_network.dex */
public final class C5422Yz extends C34882v {
    public static String[] A02 = {"kCJseLSqSIrXu4CFjUZgH7qP37OfZeHD", "xEAmwUG5TGVzyoKH1PTTnmgJSds6zi0t", "yfye5wiKddzXjwKpYSAHRZ10SdbOyGIS", "FmBYeFx3U0BhjOzbepjZtX", "pFd99JFbVQiCxR8NKRmLZvqZPwpJ8hMq", "9sA", "zOMSQIOQC2uzgyYA4i3GoXbtL5yC1N4Y", "6JUJmYz6"};
    public final C34882v A00 = new C5423Z0(this);
    public final C4149ED A01;

    public C5422Yz(C4149ED c4149ed) {
        this.A01 = c4149ed;
    }

    @Override // com.facebook.ads.redexgen.p284X.C34882v
    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(C4149ED.class.getName());
        if ((view instanceof C4149ED) && !A0B()) {
            C4149ED c4149ed = (C4149ED) view;
            if (c4149ed.getLayoutManager() != null) {
                c4149ed.getLayoutManager().A1x(accessibilityEvent);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C34882v
    public final void A08(View view, C35343g c35343g) {
        super.A08(view, c35343g);
        c35343g.A0O(C4149ED.class.getName());
        if (!A0B() && this.A01.getLayoutManager() != null) {
            this.A01.getLayoutManager().A1F(c35343g);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C34882v
    public final boolean A09(View view, int i2, Bundle bundle) {
        if (super.A09(view, i2, bundle)) {
            String[] strArr = A02;
            if (strArr[2].charAt(11) != strArr[0].charAt(11)) {
                throw new RuntimeException();
            }
            A02[4] = "nByhcE3HAON4xHhAaRL71J2smf2uyoDS";
            return true;
        }
        if (!A0B() && this.A01.getLayoutManager() != null) {
            AbstractC35914c layoutManager = this.A01.getLayoutManager();
            if (A02[5].length() != 3) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[7] = "ZdbAAVtg";
            strArr2[3] = "rBKlzqXoYmUf6BYv0O8fT1";
            return layoutManager.A1Z(i2, bundle);
        }
        return false;
    }

    public final C34882v A0A() {
        return this.A00;
    }

    public final boolean A0B() {
        return this.A01.A1u();
    }
}
