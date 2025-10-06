package com.facebook.ads.redexgen.p284X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: com.facebook.ads.redexgen.X.ZN */
/* loaded from: assets/audience_network.dex */
public class C5444ZN extends C34882v {
    public static String[] A01 = {"qdMAGnvFuVn0ea0M3RnyzUUMgxm0S2Dt", "2PeyHnmE0bX58Ffgk0gx7OXrgxltyZLW", "2int", "nVrienaBQfkWnV6qIsNJmuY2fGTgVaBy", "EIAfoPo9YRxYx4hqHxVbjlkHHJjThpFm", "", "SPMlRY4DBSEQqdOiv1Q7wDslDeTbAa0F", "kfFOHzhabps7JVIWzUifit9US33gkwJk"};
    public final /* synthetic */ C35233V A00;

    public C5444ZN(C35233V c35233v) {
        this.A00 = c35233v;
    }

    private boolean A00() {
        return this.A00.A01 != null && this.A00.A01.A05() > 1;
    }

    @Override // com.facebook.ads.redexgen.p284X.C34882v
    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(C35233V.class.getName());
        accessibilityEvent.setScrollable(A00());
        if (accessibilityEvent.getEventType() == 4096 && this.A00.A01 != null) {
            accessibilityEvent.setItemCount(this.A00.A01.A05());
            accessibilityEvent.setFromIndex(this.A00.A00);
            accessibilityEvent.setToIndex(this.A00.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C34882v
    public final void A08(View view, C35343g c35343g) {
        super.A08(view, c35343g);
        c35343g.A0O(C35233V.class.getName());
        c35343g.A0R(A00());
        if (this.A00.canScrollHorizontally(1)) {
            c35343g.A0N(4096);
        }
        if (this.A00.canScrollHorizontally(-1)) {
            c35343g.A0N(8192);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.C34882v
    public final boolean A09(View view, int i2, Bundle bundle) {
        if (super.A09(view, i2, bundle)) {
            return true;
        }
        switch (i2) {
            case 4096:
                if (!this.A00.canScrollHorizontally(1)) {
                    return false;
                }
                C35233V c35233v = this.A00;
                c35233v.setCurrentItem(c35233v.A00 + 1);
                return true;
            case 8192:
                if (!this.A00.canScrollHorizontally(-1)) {
                    return false;
                }
                C35233V c35233v2 = this.A00;
                int i3 = c35233v2.A00;
                String[] strArr = A01;
                if (strArr[3].charAt(13) != strArr[7].charAt(13)) {
                    throw new RuntimeException();
                }
                A01[4] = "Vr8sNFSEZwclN9wLDYuYxTMloU2ohTqa";
                c35233v2.setCurrentItem(i3 - 1);
                return true;
            default:
                return false;
        }
    }
}
