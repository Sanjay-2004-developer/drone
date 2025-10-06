package com.facebook.ads.redexgen.p284X;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.3H */
/* loaded from: assets/audience_network.dex */
public final class C35103H {
    public static final C35093G A00;

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            A00 = new C33330O() { // from class: com.facebook.ads.redexgen.X.04
            };
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            A00 = new C33330O();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            A00 = new C33360R();
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            A00 = new C33450a();
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            A00 = new C33470c();
            return;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            A00 = new C34131h();
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            A00 = new C35293b();
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            A00 = new C4158EM();
        } else if (Build.VERSION.SDK_INT >= 15) {
            A00 = new C5446ZP();
        } else {
            A00 = new C35093G();
        }
    }

    public static int A00(View view) {
        return A00.A03(view);
    }

    public static int A01(View view) {
        return A00.A04(view);
    }

    public static int A02(View view) {
        return A00.A05(view);
    }

    public static int A03(View view) {
        return A00.A06(view);
    }

    public static Display A04(View view) {
        return A00.A07(view);
    }

    public static C35263Y A05(View view, C35263Y c35263y) {
        return A00.A08(view, c35263y);
    }

    public static C35263Y A06(View view, C35263Y c35263y) {
        return A00.A09(view, c35263y);
    }

    public static void A07(View view) {
        A00.A0A(view);
    }

    public static void A08(View view) {
        A00.A0B(view);
    }

    public static void A09(View view, int i2) {
        A00.A0C(view, i2);
    }

    public static void A0A(View view, Drawable drawable) {
        A00.A0D(view, drawable);
    }

    public static void A0B(View view, C34882v c34882v) {
        A00.A0E(view, c34882v);
    }

    public static void A0C(View view, InterfaceC349431 interfaceC349431) {
        A00.A0F(view, interfaceC349431);
    }

    public static void A0D(View view, Runnable runnable) {
        A00.A0G(view, runnable);
    }

    public static void A0E(View view, Runnable runnable, long j2) {
        A00.A0H(view, runnable, j2);
    }

    public static boolean A0F(View view) {
        return A00.A0K(view);
    }

    public static boolean A0G(View view) {
        return A00.A0I(view);
    }

    public static boolean A0H(View view) {
        return A00.A0J(view);
    }
}
