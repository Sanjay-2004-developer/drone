package com.facebook.ads.redexgen.p284X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: com.facebook.ads.redexgen.X.0a */
/* loaded from: assets/audience_network.dex */
public class C33450a extends C33470c {
    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final C35263Y A08(View view, C35263Y c35263y) {
        WindowInsets result = (WindowInsets) C35263Y.A01(c35263y);
        WindowInsets unwrapped = view.dispatchApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C35263Y.A00(result);
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final C35263Y A09(View view, C35263Y c35263y) {
        WindowInsets result = (WindowInsets) C35263Y.A01(c35263y);
        WindowInsets unwrapped = view.onApplyWindowInsets(result);
        if (unwrapped != result) {
            result = new WindowInsets(unwrapped);
        }
        return C35263Y.A00(result);
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final void A0B(View view) {
        view.stopNestedScroll();
    }

    @Override // com.facebook.ads.redexgen.p284X.C35093G
    public final void A0F(View view, final InterfaceC349431 interfaceC349431) {
        if (interfaceC349431 == null) {
            view.setOnApplyWindowInsetsListener(null);
        } else {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.facebook.ads.redexgen.X.3F
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    C35263Y compatInsets = interfaceC349431.AAV(view2, C35263Y.A00(windowInsets));
                    return (WindowInsets) C35263Y.A01(compatInsets);
                }
            });
        }
    }
}
