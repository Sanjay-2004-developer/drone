package com.facebook.ads.redexgen.p284X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.facebook.ads.redexgen.X.62 */
/* loaded from: assets/audience_network.dex */
public final class C367962 {
    public static byte[] A00;
    public static String[] A01 = {"zJ7sRo3sU3MwvYkxVq5sKXU", "uwqdBBQkb", "sk1pAaPClwmr1DZFuM4XEVJDjMgj4luU", "2DEAuAVf", "LM1sVeBw6DNfIdZzIYsj5hqYQDPEhJFy", "hYSBjzGCwuKpFZFqojmwIwdxMJLMCyYz", "BWOi5Qn34m6VEGTMmYfzcDYeX0GTjOOy", "rscTiGR64sMWr7IEiXLU0M2EjoTwZlLg"};
    public static final AtomicReference<C367760> A02;
    public static final AtomicReference<String> A03;

    public static String A04(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 52);
        }
        return new String(copyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{-98, -90, -95, -100, -84, -77, -94, -81, -81, -90, -95, -94, -95, -97, -88, -97, -84, -93, -99, -20, -25, -23, -28, -30, -14, -7, -24, -11, -11, -20, -25, -24};
    }

    static {
        A05();
        A02 = new AtomicReference<>();
        A03 = new AtomicReference<>(A04(0, 0, 68));
    }

    public static C367760 A00() {
        C367760 c367760 = A02.get();
        if (A01[6].charAt(15) == 'M') {
            String[] strArr = A01;
            strArr[3] = "GQnQs3ZS";
            strArr[1] = "yTwJu7KeR";
            C367760 c3677602 = c367760;
            if (c3677602 == null) {
                C367760 A002 = C367760.A00();
                String[] strArr2 = A01;
                if (strArr2[3].length() != strArr2[1].length()) {
                    A01[0] = "yvynwBtI7EoQ7kGRkYf58OE";
                    return A002;
                }
            } else {
                return c3677602;
            }
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x000a, code lost:
    
        if (android.text.TextUtils.isEmpty(r6.A03()) != false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.ads.redexgen.p284X.C367760 A01(com.facebook.ads.redexgen.p284X.C37537S r5, com.facebook.ads.redexgen.p284X.C367760 r6) {
        /*
            if (r6 == 0) goto Lc
            java.lang.String r0 = r6.A03()     // Catch: java.lang.Throwable -> L11
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L11
            if (r0 == 0) goto L28
        Lc:
            com.facebook.ads.redexgen.X.60 r0 = com.facebook.ads.redexgen.p284X.C368468.A00(r5)     // Catch: java.lang.Throwable -> L11
            return r0
        L11:
            r0 = move-exception
            com.facebook.ads.redexgen.X.7w r5 = r5.A07()
            int r4 = com.facebook.ads.redexgen.p284X.C37847x.A1Q
            com.facebook.ads.redexgen.X.7y r3 = new com.facebook.ads.redexgen.X.7y
            r3.<init>(r0)
            r2 = 12
            r1 = 7
            r0 = 6
            java.lang.String r0 = A04(r2, r1, r0)
            r5.A9M(r0, r4, r3)
        L28:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C367962.A01(com.facebook.ads.redexgen.X.7S, com.facebook.ads.redexgen.X.60):com.facebook.ads.redexgen.X.60");
    }

    public static C367760 A02(C37537S c37537s, C367760 c367760, C367861 c367861) {
        C368063 c368063 = null;
        try {
            if (C4402IO.A06(c37537s) && (c367760 == null || TextUtils.isEmpty(c367760.A03()))) {
                c368063 = C368164.A00(c37537s.getContentResolver());
            }
        } catch (Throwable th) {
            c37537s.A07().A9M(A04(12, 7, 6), C37847x.A1S, new C37857y(th));
        }
        if (c368063 != null && c368063.A01 != null) {
            A03.set(c368063.A01);
            c367861.A05(c368063.A01);
        }
        if (c367760 == null && c368063 != null && !TextUtils.isEmpty(c368063.A00)) {
            return new C367760(c368063.A00, c368063.A02, EnumC36765z.A05);
        }
        return c367760;
    }

    public static String A03() {
        String attributionId = A03.get();
        if (attributionId == null) {
            return A04(0, 0, 68);
        }
        return attributionId;
    }

    public static void A06(C367861 c367861) {
        A02.set(c367861.A02());
        A03.set(c367861.A03());
    }

    public static void A07(C37537S c37537s) {
        long j2;
        C367760 A022;
        try {
            C367861 c367861 = new C367861(c37537s);
            A06(c367861);
            if (A08()) {
                return;
            }
            AtomicReference<C367760> atomicReference = A02;
            C367760 c367760 = atomicReference.get();
            if (c367760 != null && !TextUtils.isEmpty(c367760.A03())) {
                j2 = c367760.A01();
            } else {
                j2 = -1;
            }
            if (j2 > 0) {
                long cacheTS = System.currentTimeMillis();
                if (cacheTS - j2 < C4402IO.A00(c37537s)) {
                    return;
                }
            }
            if (C4402IO.A07(c37537s)) {
                A022 = A01(c37537s, A02(c37537s, null, c367861));
            } else {
                A022 = A02(c37537s, A01(c37537s, null), c367861);
            }
            if (A022 != null && !TextUtils.isEmpty(A022.A03())) {
                atomicReference.set(A022);
                c367861.A04(A022);
            }
        } catch (Throwable t) {
            c37537s.A07().A9M(A04(12, 7, 6), C37847x.A1R, new C37857y(t));
        }
    }

    public static boolean A08() {
        boolean z = false;
        boolean updated = C4537Ke.A04();
        if (updated) {
            if (A01[0].length() != 23) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[3] = "OqjdKmMb";
            strArr[1] = "Sbvi0a9C0";
            String A04 = A04(0, 12, 9);
            boolean updated2 = C4537Ke.A05(A04);
            if (updated2) {
                A03.set(C4537Ke.A01(A04));
                z = true;
            }
        }
        boolean A042 = C4537Ke.A04();
        String[] strArr2 = A01;
        if (strArr2[5].charAt(29) != strArr2[4].charAt(29)) {
            A01[6] = "1QSggKSi3jrfAw1MbHCsavUz8mNGSj1M";
            if (!A042) {
                return z;
            }
        } else {
            A01[6] = "SqTb5lTJEle7YRZML8ItyxwGEN07wws1";
            if (!A042) {
                return z;
            }
        }
        String A043 = A04(19, 13, 79);
        boolean updated3 = C4537Ke.A05(A043);
        if (updated3) {
            String A012 = C4537Ke.A01(A043);
            AtomicReference<C367760> atomicReference = A02;
            if (A012 == null) {
                A012 = A04(0, 0, 68);
            }
            atomicReference.set(new C367760(A012, false, EnumC36765z.A04));
            return true;
        }
        return z;
    }
}
