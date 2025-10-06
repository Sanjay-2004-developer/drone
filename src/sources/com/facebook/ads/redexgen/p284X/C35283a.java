package com.facebook.ads.redexgen.p284X;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: com.facebook.ads.redexgen.X.3a */
/* loaded from: assets/audience_network.dex */
public final class C35283a {
    public static final C35273Z A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A00 = new C4156EK();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A00 = new C5442ZK();
        } else {
            A00 = new C35273Z();
        }
    }

    public static int A00(AccessibilityEvent accessibilityEvent) {
        return A00.A00(accessibilityEvent);
    }

    public static void A01(AccessibilityEvent accessibilityEvent, int i2) {
        A00.A01(accessibilityEvent, i2);
    }
}
