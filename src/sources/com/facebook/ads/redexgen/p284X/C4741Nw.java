package com.facebook.ads.redexgen.p284X;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;
import okio.Utf8;

/* renamed from: com.facebook.ads.redexgen.X.Nw */
/* loaded from: assets/audience_network.dex */
public final class C4741Nw {
    public static byte[] A00;
    public static String[] A01 = {"zHQaRI8Z04iZfuq60cOZ3MtOUQtnyLXk", "Py81lTfXTPvOohagzwztlFMwKgIeaa04", "ZBx", "ff4Sljy7OS0rEQC0yVPpTgSrr8dBXGgO", "WJ7E7dTZMlxiqC9ofw7stZL7dYzOgEyn", "lEp0yqe8iFuZgqtiF5MEL7dQIxoaDf7o", "1LQBU", "K3MGC9Pem9CSlPJADsZARPOkTW1wXgVW"};

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 71);
        }
        return new String(copyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{8, 97, 91, 8, 97, 70, 91, 92, 73, 70, 92, 8, 79, 73, 69, 77, 91, 8, 73, 68, 68, 71, 95, 77, 76, 18, 8, 64, 41, 19, 64, 41, 14, 19, 20, 1, 14, 20, 64, 7, 1, 13, 5, 19, 90, 64, 77, 10, 2, 2, 10, 1, 8, 77, 11, 12, 1, 1, 15, 12, 14, 6, 77, 24, 31, 1, 77, 12, 27, 12, 4, 1, 12, 15, 1, 8, 87, 77, 119, 62, 36, 4, 35, 56, 37, 50, 109, 119, 124, 108, 58, 37, 40, 41, 35, 108, 57, 62, 32, 108, 37, Utf8.REPLACEMENT_BYTE, 108, 34, 57, 32, 32, 118, 108, 94, 82, 80, 19, 91, 92, 94, 88, 95, 82, 82, 86, 19, 86, 92, 73, 92, 83, 92, 74, 77, 86, 75, 92, 120, Byte.MAX_VALUE, 100, 121, 110, 84, 126, 121, 103, 84, 124, 110, 105, 84, 109, 106, 103, 103, 105, 106, 104, 96, 69, 90, 87, 86, 92, 108, 70, 65, 95};
    }

    static {
        A02();
    }

    public static AbstractC4740Nv A00(final C4744Nz c4744Nz, Bundle bundle, boolean z) {
        AbstractC4740Nv c5049Su;
        C33831D A0v = c4744Nz.A04().A0v();
        double A002 = C4738Nt.A00(A0v);
        boolean isWatchAndBrowse = c4744Nz.A04().A0v().A0N();
        final boolean A06 = C4738Nt.A06(c4744Nz.A00(), c4744Nz.A01(), A002);
        AbstractC33510g A003 = C33520h.A00(c4744Nz.A05(), c4744Nz.A06(), A01(0, 0, 67), C4535Kc.A00(c4744Nz.A04().A0v().A0F().A05()), new HashMap(), c4744Nz.A04().A0x());
        boolean z2 = !TextUtils.isEmpty(A0v.A0D().A08());
        if (C4403IP.A1X(c4744Nz.A05())) {
            c4744Nz.A05().A0A().AGA(c4744Nz.A02(), c4744Nz.A04().A11(), z2);
        }
        boolean A03 = A03(c4744Nz, z2);
        if ((isWatchAndBrowse && (A003 instanceof C4212FG)) || A03) {
            c5049Su = new C5040Sl(c4744Nz, A03);
        } else if (z2) {
            c5049Su = new C38619D(c4744Nz);
        } else if (!z2 && C4403IP.A26(c4744Nz.A05())) {
            c5049Su = new AbstractC5053Sy(c4744Nz, A06) { // from class: com.facebook.ads.redexgen.X.9F
                public static final int A02 = Resources.getSystem().getDisplayMetrics().widthPixels;
                public final View A00;
                public final boolean A01;

                {
                    super(c4744Nz, true);
                    this.A01 = A06;
                    View A022 = c4744Nz.A02();
                    this.A00 = A022;
                    A13();
                    if (A06) {
                        addView(c4744Nz.A02(), new RelativeLayout.LayoutParams(-1, -1));
                    } else {
                        FrameLayout frameLayout = new FrameLayout(c4744Nz.A05());
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                        layoutParams.addRule(2, getAdDetailsView().getId());
                        frameLayout.setLayoutParams(layoutParams);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams2.gravity = 17;
                        layoutParams2.setMargins(AbstractC4740Nv.A07, 0, AbstractC4740Nv.A07, 0);
                        frameLayout.addView(A022, layoutParams2);
                        addView(frameLayout);
                    }
                    if (A022 != null && C4403IP.A17(getAdContextWrapper())) {
                        C4707NO.A00(A022, C4403IP.A18(getAdContextWrapper()), new ViewOnClickListenerC4745O0(this));
                    }
                    getAdDetailsView().bringToFront();
                }

                @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
                public final boolean A02() {
                    return this.A01 && super.A02();
                }

                @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
                public final boolean A0D() {
                    return this.A01 && super.A02();
                }

                @Override // com.facebook.ads.redexgen.p284X.AbstractC5053Sy, com.facebook.ads.redexgen.p284X.AbstractC4740Nv
                public final void A0z(C33831D c33831d, String str, double d2, Bundle bundle2) {
                    super.A0z(c33831d, str, d2, bundle2);
                    if (!this.A01 && d2 > 0.0d) {
                        int mediaHeight = (int) ((A02 - (AbstractC4740Nv.A07 * 2)) / d2);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mediaHeight);
                        layoutParams.gravity = 17;
                        int i2 = AbstractC4740Nv.A07;
                        int mediaHeight2 = AbstractC4740Nv.A07;
                        layoutParams.setMargins(i2, 0, mediaHeight2, 0);
                        this.A00.setLayoutParams(layoutParams);
                    }
                }

                @Override // com.facebook.ads.redexgen.p284X.AbstractC4740Nv
                public final boolean A10() {
                    return this.A01;
                }
            };
        } else if (!A06) {
            c5049Su = new C5049Su(c4744Nz, C4738Nt.A04(A002));
        } else {
            int A004 = c4744Nz.A00();
            if (A01[2].length() != 3) {
                throw new RuntimeException();
            }
            A01[6] = "JelR9";
            c5049Su = new C5052Sx(c4744Nz, A004 == 2);
        }
        if (z) {
            c5049Su.A0z(A0v, c4744Nz.A04().A11(), A002, bundle);
        }
        return c5049Su;
    }

    public static boolean A03(C4744Nz c4744Nz, boolean z) {
        boolean z2 = false;
        if (!c4744Nz.A04().A0n() || !z) {
            return false;
        }
        Uri A002 = C4535Kc.A00(c4744Nz.A04().A0v().A0F().A05());
        String authority = A002.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            c4744Nz.A05().A0E().A9v();
            return false;
        }
        boolean isInstantGamesEnabled = authority.equals(A01(128, 5, 126));
        boolean isInstantGames = A002.getQueryParameter(A01(155, 9, 116)) == null;
        String queryParameter = A002.getQueryParameter(A01(133, 22, 76));
        boolean isGoogleFallBackUrlAvailable = !TextUtils.isEmpty(queryParameter) && queryParameter.contains(c4744Nz.A04().A0P());
        boolean equals = c4744Nz.A05().getPackageName().equals(A01(109, 19, 122));
        boolean A0o = c4744Nz.A04().A0o();
        if (isInstantGamesEnabled && isInstantGames && isGoogleFallBackUrlAvailable && (!equals || A0o)) {
            z2 = true;
        }
        if (!z2) {
            int i2 = Build.VERSION.SDK_INT;
            if (A01[2].length() != 3) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[4] = "ixVJz4LKAvkUhWpfUwnrm68OXA5reQsq";
            strArr[1] = "n4hyezKFC81nHjNiPwRfUtRp762j8aVq";
            if (i2 >= 24) {
                c4744Nz.A05().A0E().A9u(A01(78, 11, 16) + isInstantGamesEnabled + A01(89, 20, 11) + isInstantGames + A01(46, 32, 42) + isGoogleFallBackUrlAvailable + A01(27, 19, 39) + equals + A01(0, 27, 111) + A0o);
            }
        }
        return z2;
    }
}
