package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.Nt */
/* loaded from: assets/audience_network.dex */
public final class C4738Nt {
    public static float A00(C33831D c33831d) {
        int height = c33831d.A0D().A01();
        int width = c33831d.A0D().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d2) {
        int availableWidth = (int) ((C4552Kt.A00().widthPixels - (AbstractC4740Nv.A07 * 2)) / d2);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = C4590LV.A01(16);
        int ctaTextHeight = C4719Na.A0A;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC4740Nv.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = C4552Kt.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static ViewOnClickListenerC4737Ns A03(ViewOnClickListenerC5058T3 viewOnClickListenerC5058T3, String str) {
        return new ViewOnClickListenerC4737Ns(viewOnClickListenerC5058T3, str);
    }

    public static boolean A04(double d2) {
        return d2 < 0.9d;
    }

    public static boolean A05(double d2, int i2) {
        return A02(i2) < A01(d2);
    }

    public static boolean A06(int i2, int i3, double d2) {
        return i2 == 2 || A05(d2, i3);
    }
}
