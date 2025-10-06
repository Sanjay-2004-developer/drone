package com.facebook.ads.redexgen.p284X;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.facebook.ads.redexgen.X.9c */
/* loaded from: assets/audience_network.dex */
public final class C38859c {
    public static String[] A0C = {"Lb1", "HAO", "yCHPPE9w0w81YCKuxFE6L9DmrxkJ2tU0", "DWgdxvM8Y7BV8jWWEqdgbbwmU3UKZQmt", "Bgm", "OOw1FrSehBTCipzYy8xUBx5", "Tcr4i3yvYCwS9F", "vvoyvovICPFY35FJOKkJE7b"};
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C38839a A04;
    public C38839a A05;
    public C38839a A06;
    public AbstractC39089z A07;
    public Object A08;
    public boolean A09;
    public final C39069x A0A = new C39069x();
    public final C39079y A0B = new C39079y();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C38849b A02(int i2, long j2, long j3) {
        C4168EW c4168ew = new C4168EW(i2, j3);
        this.A07.A09(c4168ew.A02, this.A0A);
        int A04 = this.A0A.A04(j2);
        long A09 = A04 == -1 ? Long.MIN_VALUE : this.A0A.A09(A04);
        boolean A0A = A0A(c4168ew, A09);
        return new C38849b(c4168ew, j2, A09, C7963C.TIME_UNSET, A09 == Long.MIN_VALUE ? this.A0A.A07() : A09, A0A, A0B(c4168ew, A0A));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C38849b A03(C38839a c38839a, long j2) {
        long j3;
        C38849b c38849b = c38839a.A02;
        if (c38849b.A06) {
            int A03 = this.A07.A03(c38849b.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
            if (A03 == -1) {
                return null;
            }
            int i2 = this.A07.A0A(A03, this.A0A, true).A00;
            Object obj = this.A0A.A03;
            long j4 = c38849b.A04.A03;
            if (this.A07.A0B(i2, this.A0B).A00 == A03) {
                Pair<Integer, Long> A08 = this.A07.A08(this.A0B, this.A0A, i2, C7963C.TIME_UNSET, Math.max(0L, (c38839a.A07() + c38849b.A01) - j2));
                if (A08 == null) {
                    return null;
                }
                A03 = ((Integer) A08.first).intValue();
                j3 = ((Long) A08.second).longValue();
                if (c38839a.A01 != null) {
                    boolean equals = c38839a.A01.A09.equals(obj);
                    String[] strArr = A0C;
                    if (strArr[5].length() == strArr[7].length()) {
                        String[] strArr2 = A0C;
                        strArr2[4] = "1Mi";
                        strArr2[1] = "4wM";
                        if (equals) {
                            j4 = c38839a.A01.A02.A04.A03;
                        }
                    }
                }
                j4 = this.A02;
                this.A02 = j4 + 1;
            } else {
                j3 = 0;
            }
            return A06(A07(A03, j3, j4), j3, j3);
        }
        C4168EW c4168ew = c38849b.A04;
        this.A07.A09(c4168ew.A02, this.A0A);
        if (c4168ew.A01()) {
            int i3 = c4168ew.A00;
            int A01 = this.A0A.A01(i3);
            if (A01 == -1) {
                return null;
            }
            int A032 = this.A0A.A03(i3, c4168ew.A01);
            if (A032 >= A01) {
                return A02(c4168ew.A02, c38849b.A00, c4168ew.A03);
            }
            if (this.A0A.A0E(i3, A032)) {
                return A01(c4168ew.A02, i3, A032, c38849b.A00, c4168ew.A03);
            }
            return null;
        }
        long j5 = c38849b.A02;
        String[] strArr3 = A0C;
        if (strArr3[6].length() == strArr3[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr4 = A0C;
        strArr4[4] = "Mkh";
        strArr4[1] = "LRN";
        if (j5 != Long.MIN_VALUE) {
            int A05 = this.A0A.A05(c38849b.A02);
            if (A05 == -1) {
                return A02(c4168ew.A02, c38849b.A02, c4168ew.A03);
            }
            int A02 = this.A0A.A02(A05);
            if (this.A0A.A0E(A05, A02)) {
                return A01(c4168ew.A02, A05, A02, c38849b.A02, c4168ew.A03);
            }
            return null;
        }
        int A00 = this.A0A.A00();
        if (A00 == 0) {
            return null;
        }
        int i4 = A00 - 1;
        if (this.A0A.A09(i4) == Long.MIN_VALUE) {
            C39069x c39069x = this.A0A;
            if (A0C[3].charAt(17) == 'q') {
                String[] strArr5 = A0C;
                strArr5[6] = "v4RqMCCMyohjhj";
                strArr5[0] = "VaJ";
                if (!c39069x.A0D(i4)) {
                    int A022 = this.A0A.A02(i4);
                    if (!this.A0A.A0E(i4, A022)) {
                        String[] strArr6 = A0C;
                        if (strArr6[6].length() == strArr6[0].length()) {
                            return null;
                        }
                        A0C[2] = "nHRVyYi6CwR1mKhXGjDN4SEBRB6Sc1lP";
                        return null;
                    }
                    long A07 = this.A0A.A07();
                    int i5 = c4168ew.A02;
                    String[] strArr7 = A0C;
                    if (strArr7[5].length() != strArr7[7].length()) {
                        throw new RuntimeException();
                    }
                    A0C[2] = "rKR9SUNE0wWlvttO7fw3rD4zdQIUaCm2";
                    return A01(i5, i4, A022, A07, c4168ew.A03);
                }
            }
        }
        if (A0C[2].charAt(9) != 'w') {
            return null;
        }
        String[] strArr8 = A0C;
        strArr8[6] = "OaXxy4ZAPPYV9k";
        strArr8[0] = "tU4";
        return null;
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C38849b A04(C38849b c38849b, C4168EW c4168ew) {
        long j2 = c38849b.A03;
        long j3 = c38849b.A02;
        boolean A0A = A0A(c4168ew, j3);
        boolean A0B = A0B(c4168ew, A0A);
        this.A07.A09(c4168ew.A02, this.A0A);
        return new C38849b(c4168ew, j2, j3, c38849b.A00, c4168ew.A01() ? this.A0A.A0A(c4168ew.A00, c4168ew.A01) : j3 == Long.MIN_VALUE ? this.A0A.A07() : j3, A0A, A0B);
    }

    private long A00(int i2) {
        int oldFrontPeriodIndex;
        Object obj = this.A07.A0A(i2, this.A0A, true).A03;
        int holderWindowIndex = this.A0A.A00;
        Object obj2 = this.A08;
        if (obj2 != null && (oldFrontPeriodIndex = this.A07.A04(obj2)) != -1 && this.A07.A09(oldFrontPeriodIndex, this.A0A).A00 == holderWindowIndex) {
            return this.A03;
        }
        for (C38839a A0E = A0E(); A0E != null; A0E = A0E.A01) {
            Object periodUid = A0E.A09;
            if (periodUid.equals(obj)) {
                return A0E.A02.A04.A03;
            }
        }
        for (C38839a A0E2 = A0E(); A0E2 != null; A0E2 = A0E2.A01) {
            AbstractC39089z abstractC39089z = this.A07;
            Object periodUid2 = A0E2.A09;
            int A04 = abstractC39089z.A04(periodUid2);
            if (A04 != -1 && this.A07.A09(A04, this.A0A).A00 == holderWindowIndex) {
                return A0E2.A02.A04.A03;
            }
        }
        long j2 = this.A02;
        this.A02 = 1 + j2;
        return j2;
    }

    private C38849b A01(int i2, int i3, int i4, long j2, long j3) {
        long j4;
        C4168EW c4168ew = new C4168EW(i2, i3, i4, j3);
        boolean A0A = A0A(c4168ew, Long.MIN_VALUE);
        boolean A0B = A0B(c4168ew, A0A);
        long A0A2 = this.A07.A09(c4168ew.A02, this.A0A).A0A(c4168ew.A00, c4168ew.A01);
        if (i4 == this.A0A.A02(i3)) {
            j4 = this.A0A.A06();
        } else {
            j4 = 0;
        }
        return new C38849b(c4168ew, j4, Long.MIN_VALUE, j2, A0A2, A0A, A0B);
    }

    private C38849b A05(C38879e c38879e) {
        return A06(c38879e.A04, c38879e.A01, c38879e.A02);
    }

    private C38849b A06(C4168EW c4168ew, long j2, long j3) {
        this.A07.A09(c4168ew.A02, this.A0A);
        if (c4168ew.A01()) {
            if (!this.A0A.A0E(c4168ew.A00, c4168ew.A01)) {
                return null;
            }
            return A01(c4168ew.A02, c4168ew.A00, c4168ew.A01, j2, c4168ew.A03);
        }
        return A02(c4168ew.A02, j3, c4168ew.A03);
    }

    private C4168EW A07(int i2, long j2, long j3) {
        this.A07.A09(i2, this.A0A);
        int A05 = this.A0A.A05(j2);
        if (A05 == -1) {
            return new C4168EW(i2, j3);
        }
        return new C4168EW(i2, A05, this.A0A.A02(A05), j3);
    }

    /* JADX WARN: Incorrect condition in loop: B:7:0x001e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean A08() {
        /*
            r13 = this;
            com.facebook.ads.redexgen.X.9a r3 = r13.A0E()
            r6 = 1
            if (r3 != 0) goto L8
            return r6
        L8:
            com.facebook.ads.redexgen.X.9z r7 = r13.A07
            com.facebook.ads.redexgen.X.9b r0 = r3.A02
            com.facebook.ads.redexgen.X.EW r0 = r0.A04
            int r8 = r0.A02
            com.facebook.ads.redexgen.X.9x r9 = r13.A0A
            com.facebook.ads.redexgen.X.9y r10 = r13.A0B
            int r11 = r13.A01
            boolean r12 = r13.A09
            int r5 = r7.A03(r8, r9, r10, r11, r12)
        L1c:
            com.facebook.ads.redexgen.X.9a r0 = r3.A01
            if (r0 == 0) goto L29
            com.facebook.ads.redexgen.X.9b r0 = r3.A02
            boolean r0 = r0.A06
            if (r0 != 0) goto L29
            com.facebook.ads.redexgen.X.9a r3 = r3.A01
            goto L1c
        L29:
            r0 = -1
            if (r5 == r0) goto L5b
            com.facebook.ads.redexgen.X.9a r0 = r3.A01
            if (r0 == 0) goto L5b
            com.facebook.ads.redexgen.X.9a r0 = r3.A01
            com.facebook.ads.redexgen.X.9b r0 = r0.A02
            com.facebook.ads.redexgen.X.EW r0 = r0.A04
            int r4 = r0.A02
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C38859c.A0C
            r0 = 3
            r1 = r1[r0]
            r0 = 17
            char r1 = r1.charAt(r0)
            r0 = 113(0x71, float:1.58E-43)
            if (r1 == r0) goto L4d
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L4d:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C38859c.A0C
            java.lang.String r1 = "04e"
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "fTm"
            r0 = 1
            r2[r0] = r1
            if (r4 == r5) goto L76
        L5b:
            boolean r2 = r13.A0S(r3)
            com.facebook.ads.redexgen.X.9b r1 = r3.A02
            com.facebook.ads.redexgen.X.9b r0 = r3.A02
            com.facebook.ads.redexgen.X.EW r0 = r0.A04
            com.facebook.ads.redexgen.X.9b r0 = r13.A04(r1, r0)
            r3.A02 = r0
            if (r2 == 0) goto L73
            boolean r0 = r13.A0P()
            if (r0 != 0) goto L74
        L73:
            return r6
        L74:
            r6 = 0
            goto L73
        L76:
            com.facebook.ads.redexgen.X.9a r3 = r3.A01
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C38859c.A08():boolean");
    }

    private boolean A09(C38839a c38839a, C38849b c38849b) {
        C38849b c38849b2 = c38839a.A02;
        return c38849b2.A03 == c38849b.A03 && c38849b2.A02 == c38849b.A02 && c38849b2.A04.equals(c38849b.A04);
    }

    private boolean A0A(C4168EW c4168ew, long j2) {
        int adGroupCount = this.A07.A09(c4168ew.A02, this.A0A).A00();
        if (adGroupCount == 0) {
            return true;
        }
        int i2 = adGroupCount - 1;
        boolean A01 = c4168ew.A01();
        if (this.A0A.A09(i2) != Long.MIN_VALUE) {
            return !A01 && j2 == Long.MIN_VALUE;
        }
        int postrollAdCount = this.A0A.A01(i2);
        if (A0C[3].charAt(17) != 'q') {
            throw new RuntimeException();
        }
        String[] strArr = A0C;
        strArr[4] = "dZB";
        strArr[1] = "bbK";
        if (postrollAdCount == -1) {
            return false;
        }
        if (((A01 && c4168ew.A00 == i2 && c4168ew.A01 == postrollAdCount + (-1)) ? 1 : 0) == 0) {
            return !A01 && this.A0A.A02(i2) == postrollAdCount;
        }
        return true;
    }

    private boolean A0B(C4168EW c4168ew, boolean z) {
        return !this.A07.A0B(this.A07.A09(c4168ew.A02, this.A0A).A00, this.A0B).A08 && this.A07.A0F(c4168ew.A02, this.A0A, this.A0B, this.A01, this.A09) && z;
    }

    public final C38839a A0C() {
        C38839a c38839a = this.A05;
        if (c38839a != null) {
            if (c38839a == this.A06) {
                this.A06 = c38839a.A01;
            }
            this.A05.A0D();
            int i2 = this.A00 - 1;
            this.A00 = i2;
            if (i2 == 0) {
                this.A04 = null;
                this.A08 = this.A05.A09;
                this.A03 = this.A05.A02.A04.A03;
            }
            C38839a c38839a2 = this.A05.A01;
            if (A0C[3].charAt(17) != 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A0C;
            strArr[5] = "umGBE5C5CuHWhY73AVgogVf";
            strArr[7] = "vM8t2ZsrAby17UFg4572Zd2";
            this.A05 = c38839a2;
        } else {
            C38839a c38839a3 = this.A04;
            this.A05 = c38839a3;
            this.A06 = c38839a3;
        }
        return this.A05;
    }

    public final C38839a A0D() {
        C38839a c38839a = this.A06;
        C4336HI.A04((c38839a == null || c38839a.A01 == null) ? false : true);
        C38839a c38839a2 = this.A06.A01;
        this.A06 = c38839a2;
        return c38839a2;
    }

    public final C38839a A0E() {
        return A0P() ? this.A05 : this.A04;
    }

    public final C38839a A0F() {
        return this.A04;
    }

    public final C38839a A0G() {
        return this.A05;
    }

    public final C38839a A0H() {
        return this.A06;
    }

    public final C38849b A0I(long j2, C38879e c38879e) {
        C38839a c38839a = this.A04;
        if (c38839a == null) {
            return A05(c38879e);
        }
        return A03(c38839a, j2);
    }

    public final C38849b A0J(C38849b c38849b, int i2) {
        return A04(c38849b, c38849b.A04.A00(i2));
    }

    public final InterfaceC5220Vg A0K(InterfaceC39019s[] interfaceC39019sArr, AbstractC4283GR abstractC4283GR, InterfaceC4286GU interfaceC4286GU, InterfaceC4170EY interfaceC4170EY, Object obj, C38849b c38849b) {
        long A07;
        C38839a c38839a = this.A04;
        if (c38839a != null) {
            A07 = c38839a.A07() + this.A04.A02.A01;
            String[] strArr = A0C;
            if (strArr[6].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[5] = "XFCrwzIN7SxWEMf0fznSlHt";
            strArr2[7] = "zDOSpelqL3O1zvPqWZMR4dG";
        } else {
            A07 = c38849b.A03;
        }
        C38839a c38839a2 = new C38839a(interfaceC39019sArr, A07, abstractC4283GR, interfaceC4286GU, interfaceC4170EY, obj, c38849b);
        if (this.A04 != null) {
            C4336HI.A04(A0P());
            this.A04.A01 = c38839a2;
        }
        this.A08 = null;
        this.A04 = c38839a2;
        this.A00++;
        return c38839a2.A08;
    }

    public final C4168EW A0L(int i2, long j2) {
        return A07(i2, j2, A00(i2));
    }

    public final void A0M(long j2) {
        C38839a c38839a = this.A04;
        if (c38839a != null) {
            c38839a.A0G(j2);
        }
    }

    public final void A0N(AbstractC39089z abstractC39089z) {
        this.A07 = abstractC39089z;
    }

    public final void A0O(boolean z) {
        C38839a A0E = A0E();
        if (A0E != null) {
            this.A08 = z ? A0E.A09 : null;
            this.A03 = A0E.A02.A04.A03;
            A0E.A0D();
            A0S(A0E);
        } else if (!z) {
            this.A08 = null;
        }
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
    }

    public final boolean A0P() {
        return this.A05 != null;
    }

    public final boolean A0Q() {
        C38839a c38839a = this.A04;
        return c38839a == null || (!c38839a.A02.A05 && this.A04.A0H() && this.A04.A02.A01 != C7963C.TIME_UNSET && this.A00 < 100);
    }

    public final boolean A0R(int i2) {
        this.A01 = i2;
        return A08();
    }

    public final boolean A0S(C38839a c38839a) {
        C4336HI.A04(c38839a != null);
        boolean z = false;
        String[] strArr = A0C;
        if (strArr[4].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[4] = "VEc";
        strArr2[1] = "0t0";
        this.A04 = c38839a;
        while (c38839a.A01 != null) {
            c38839a = c38839a.A01;
            if (c38839a == this.A06) {
                this.A06 = this.A05;
                z = true;
            }
            c38839a.A0D();
            this.A00--;
        }
        this.A04.A01 = null;
        return z;
    }

    public final boolean A0T(InterfaceC5220Vg interfaceC5220Vg) {
        C38839a c38839a = this.A04;
        return c38839a != null && c38839a.A08 == interfaceC5220Vg;
    }

    public final boolean A0U(C4168EW c4168ew, long j2) {
        int i2 = c4168ew.A02;
        C38839a c38839a = null;
        for (C38839a previousPeriodHolder = A0E(); previousPeriodHolder != null; previousPeriodHolder = previousPeriodHolder.A01) {
            if (c38839a == null) {
                C38849b periodInfo = previousPeriodHolder.A02;
                if (A0C[3].charAt(17) != 'q') {
                    throw new RuntimeException();
                }
                String[] strArr = A0C;
                strArr[6] = "pn8srZEQfSJzxw";
                strArr[0] = "zNd";
                previousPeriodHolder.A02 = A0J(periodInfo, i2);
            } else {
                if (i2 == -1 || !previousPeriodHolder.A09.equals(this.A07.A0A(i2, this.A0A, true).A03)) {
                    return true ^ A0S(c38839a);
                }
                C38849b A03 = A03(c38839a, j2);
                if (A03 == null) {
                    return true ^ A0S(c38839a);
                }
                previousPeriodHolder.A02 = A0J(previousPeriodHolder.A02, i2);
                if (!A09(previousPeriodHolder, A03)) {
                    boolean A0S = A0S(c38839a);
                    String[] strArr2 = A0C;
                    String str = strArr2[4];
                    String str2 = strArr2[1];
                    int length = str.length();
                    int periodIndex = str2.length();
                    if (length != periodIndex) {
                        return true ^ A0S;
                    }
                    String[] strArr3 = A0C;
                    strArr3[5] = "009NTdXku0rfOoGLKxDbxOM";
                    strArr3[7] = "1WlPwvG5U3NzzyaZC20RJwC";
                    return true ^ A0S;
                }
            }
            if (previousPeriodHolder.A02.A06) {
                i2 = this.A07.A03(i2, this.A0A, this.A0B, this.A01, this.A09);
            }
            c38839a = previousPeriodHolder;
        }
        return true;
    }

    public final boolean A0V(boolean z) {
        this.A09 = z;
        return A08();
    }
}
