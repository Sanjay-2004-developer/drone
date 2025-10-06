package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.4v */
/* loaded from: assets/audience_network.dex */
public final class C36104v {
    public static String[] A00 = {"UqypfisWbLbbWLDfIVvpiaUsz0iS", "wEiCJDeLGzLJebV", "cX", "dRMEhdR7kDOm9Ob", "SmhGT229bW5LAFpAZzaxeRYqKvMDeGhX", "QcSoUKFtoryhyFMFYIfDI81ChPsDlMu7", "SBvSWfqovIH0ljTVzoffsyrdWCNw", "n"};

    public static int A00(C36064r c36064r, AbstractC35754M abstractC35754M, View view, View view2, AbstractC35914c abstractC35914c, boolean z) {
        if (abstractC35914c.A0W() == 0 || c36064r.A03() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(abstractC35914c.A0p(view) - abstractC35914c.A0p(view2)) + 1;
        }
        int A0C = abstractC35754M.A0C(view2);
        int A0F = abstractC35754M.A0F(view);
        String[] strArr = A00;
        if (strArr[4].charAt(28) == strArr[5].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A00;
        strArr2[3] = "xd2oZUwi45Npmqe";
        strArr2[1] = "1k2xoHfklbXXQiR";
        int extend = abstractC35754M.A0B();
        return Math.min(extend, A0C - A0F);
    }

    public static int A01(C36064r c36064r, AbstractC35754M abstractC35754M, View view, View view2, AbstractC35914c abstractC35914c, boolean z) {
        if (abstractC35914c.A0W() == 0 || c36064r.A03() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return c36064r.A03();
        }
        int A0C = abstractC35754M.A0C(view2) - abstractC35754M.A0F(view);
        int A0p = abstractC35914c.A0p(view);
        int laidOutArea = abstractC35914c.A0p(view2);
        float abs = A0C / (Math.abs(A0p - laidOutArea) + 1);
        int laidOutArea2 = c36064r.A03();
        return (int) (abs * laidOutArea2);
    }

    public static int A02(C36064r c36064r, AbstractC35754M abstractC35754M, View view, View view2, AbstractC35914c abstractC35914c, boolean z, boolean z2) {
        int laidOutArea;
        if (abstractC35914c.A0W() != 0) {
            int A03 = c36064r.A03();
            String[] strArr = A00;
            if (strArr[3].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[6] = "xSzU3PMpL9LC7k2G9V08vNIV3nIP";
            strArr2[0] = "UsrmTbcEPDcBULmsiiLKltF5MwgK";
            if (A03 != 0 && view != null && view2 != null) {
                int maxPosition = Math.min(abstractC35914c.A0p(view), abstractC35914c.A0p(view2));
                int A0p = abstractC35914c.A0p(view);
                int minPosition = abstractC35914c.A0p(view2);
                int max = Math.max(A0p, minPosition);
                if (z2) {
                    int minPosition2 = c36064r.A03();
                    laidOutArea = Math.max(0, (minPosition2 - max) - 1);
                } else {
                    laidOutArea = Math.max(0, maxPosition);
                }
                if (!z) {
                    return laidOutArea;
                }
                int itemsBefore = abstractC35754M.A0C(view2);
                int minPosition3 = abstractC35754M.A0F(view);
                int maxPosition2 = Math.abs(itemsBefore - minPosition3);
                int itemsBefore2 = abstractC35914c.A0p(view);
                int minPosition4 = abstractC35914c.A0p(view2);
                float abs = laidOutArea * (maxPosition2 / (Math.abs(itemsBefore2 - minPosition4) + 1));
                int itemsBefore3 = abstractC35754M.A0A();
                int minPosition5 = abstractC35754M.A0F(view);
                return Math.round(abs + (itemsBefore3 - minPosition5));
            }
        }
        return 0;
    }
}
