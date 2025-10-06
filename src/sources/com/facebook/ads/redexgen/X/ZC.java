package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcelable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.FragmentTransaction;
import com.amazon.device.ads.DtbConstants;
import com.facebook.ads.internal.androidx.support.v7.widget.LinearLayoutManager$SavedState;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import java.util.Arrays;
import java.util.List;

/* loaded from: assets/audience_network.dex */
public class ZC extends AbstractC04804c implements InterfaceC04914o {
    public static byte[] A0F;
    public static String[] A0G = {"VKH6HNPW", "5SG7ZkmA1SrYT5HpW6e3lHPIEdQjCnoY", "GUFAcNFlkHbDslOxTlAKu2zM5da70L8W", "8EarDdUd0wjX", "ogiAdIZLqFL2ODTGKcli7xbzAuQZVFku", "k0c9canuweazyFazM74f3pFcokchiBr", "yJQv9VjGutzUoxdr6", "vBYUiSK7FkagYmvZS"};
    public int A00;
    public int A01;
    public int A02;
    public LinearLayoutManager$SavedState A03;
    public C4M A04;
    public boolean A05;
    public int A06;
    public C4H A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final C4F A0D;
    public final C4G A0E;

    public static String A0T(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0F, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 118);
        }
        return new String(copyOfRange);
    }

    public static void A0V() {
        A0F = new byte[]{30, 25, 1, 22, 27, 30, 19, 87, 24, 5, 30, 18, 25, 3, 22, 3, 30, 24, 25, 77};
    }

    static {
        A0V();
    }

    public ZC(Context context) {
        this(context, 1, false);
    }

    public ZC(Context context, int i2, boolean z) {
        this.A0A = false;
        this.A05 = false;
        this.A0C = false;
        this.A0B = true;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A03 = null;
        this.A0D = new C4F(this);
        this.A0E = new C4G();
        this.A06 = 2;
        A2E(i2);
        A0h(z);
        A1V(true);
    }

    private final int A04(int i2, C04874k c04874k, C04944r c04944r) {
        if (A0W() == 0 || i2 == 0) {
            return 0;
        }
        this.A07.A0B = true;
        A2D();
        int absDy = i2 > 0 ? 1 : -1;
        int consumed = Math.abs(i2);
        A0Y(absDy, consumed, true, c04944r);
        int i3 = this.A07.A07;
        int layoutDirection = A08(c04874k, this.A07, c04944r, false);
        int i4 = i3 + layoutDirection;
        if (i4 < 0) {
            return 0;
        }
        int absDy2 = consumed > i4 ? absDy * i4 : i2;
        int layoutDirection2 = -absDy2;
        this.A04.A0J(layoutDirection2);
        this.A07.A04 = absDy2;
        return absDy2;
    }

    private int A05(int i2, C04874k c04874k, C04944r c04944r, boolean z) {
        int gap = this.A04.A07() - i2;
        if (gap > 0) {
            int i3 = -A04(-gap, c04874k, c04944r);
            int i4 = i2 + i3;
            if (z) {
                int A07 = this.A04.A07();
                int fixOffset = A0G[0].length();
                if (fixOffset == 7) {
                    throw new RuntimeException();
                }
                A0G[0] = "DiKLRwr5Jced9h1IWYQQBSe";
                int i5 = A07 - i4;
                if (i5 > 0) {
                    this.A04.A0J(i5);
                    return i5 + i3;
                }
            }
            return i3;
        }
        return 0;
    }

    private int A06(int i2, C04874k c04874k, C04944r c04944r, boolean z) {
        int A0A;
        int gap = i2 - this.A04.A0A();
        if (gap > 0) {
            int i3 = -A04(gap, c04874k, c04944r);
            int i4 = i2 + i3;
            if (z && (A0A = i4 - this.A04.A0A()) > 0) {
                this.A04.A0J(-A0A);
                return i3 - A0A;
            }
            return i3;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        r0 = r11.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        return r7 - r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int A08(com.facebook.ads.redexgen.X.C04874k r10, com.facebook.ads.redexgen.X.C4H r11, com.facebook.ads.redexgen.X.C04944r r12, boolean r13) {
        /*
            r9 = this;
            int r7 = r11.A00
            int r0 = r11.A07
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r6) goto L16
            int r0 = r11.A00
            if (r0 >= 0) goto L13
            int r1 = r11.A07
            int r0 = r11.A00
            int r1 = r1 + r0
            r11.A07 = r1
        L13:
            r9.A0e(r10, r11)
        L16:
            int r5 = r11.A00
            int r0 = r11.A02
            int r5 = r5 + r0
            com.facebook.ads.redexgen.X.4G r4 = r9.A0E
        L1d:
            boolean r0 = r11.A09
            if (r0 != 0) goto L23
            if (r5 <= 0) goto L33
        L23:
            boolean r0 = r11.A05(r12)
            if (r0 == 0) goto L33
            r4.A00()
            r9.A2H(r10, r12, r11, r4)
            boolean r0 = r4.A01
            if (r0 == 0) goto L37
        L33:
            int r0 = r11.A00
            int r7 = r7 - r0
            return r7
        L37:
            int r2 = r11.A06
            int r1 = r4.A00
            int r0 = r11.A05
            int r1 = r1 * r0
            int r2 = r2 + r1
            r11.A06 = r2
            boolean r0 = r4.A03
            if (r0 == 0) goto L51
            com.facebook.ads.redexgen.X.4H r0 = r9.A07
            java.util.List<com.facebook.ads.redexgen.X.4u> r0 = r0.A08
            if (r0 != 0) goto L51
            boolean r0 = r12.A07()
            if (r0 != 0) goto L5b
        L51:
            int r1 = r11.A00
            int r0 = r4.A00
            int r1 = r1 - r0
            r11.A00 = r1
            int r0 = r4.A00
            int r5 = r5 - r0
        L5b:
            int r0 = r11.A07
            if (r0 == r6) goto L87
            int r1 = r11.A07
            int r0 = r4.A00
            int r1 = r1 + r0
            r11.A07 = r1
            int r0 = r11.A00
            if (r0 >= 0) goto L84
            int r8 = r11.A07
            int r3 = r11.A00
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.ZC.A0G
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 7
            if (r1 == r0) goto La1
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            java.lang.String r1 = "4Yaap7YPoeEmBfNVznjneaOXF1T3Chf"
            r0 = 5
            r2[r0] = r1
            int r8 = r8 + r3
            r11.A07 = r8
        L84:
            r9.A0e(r10, r11)
        L87:
            if (r13 == 0) goto L1d
            boolean r3 = r4.A02
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.ZC.A0G
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 7
            if (r1 == r0) goto La1
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            java.lang.String r1 = "BoRZmQ3r1kYFEVrzuprqJgVQBsgHE2ov"
            r0 = 1
            r2[r0] = r1
            if (r3 == 0) goto L1d
            goto L33
        La1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.ZC.A08(com.facebook.ads.redexgen.X.4k, com.facebook.ads.redexgen.X.4H, com.facebook.ads.redexgen.X.4r, boolean):int");
    }

    private int A09(C04944r c04944r) {
        if (A0W() != 0) {
            A2D();
            return C04984v.A00(c04944r, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
        }
        if (A0G[5].length() != 31) {
            throw new RuntimeException();
        }
        A0G[5] = "JS1EmTokFkofHdCiZDqGUekHou375gK";
        return 0;
    }

    private int A0A(C04944r c04944r) {
        if (A0W() == 0) {
            return 0;
        }
        A2D();
        return C04984v.A02(c04944r, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B, this.A05);
    }

    private int A0B(C04944r c04944r) {
        if (A0W() != 0) {
            A2D();
            return C04984v.A01(c04944r, this.A04, A0R(!this.A0B, true), A0Q(!this.A0B, true), this, this.A0B);
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[2] = "SnDsIEYZVkVP365fclIsQ2wSHS1GnuqA";
        strArr2[4] = "cd1sjhoNq3y2dBxKlbos6To2J3BafTHs";
        return 0;
    }

    private final int A0C(C04944r c04944r) {
        if (c04944r.A06()) {
            return this.A04.A0B();
        }
        return 0;
    }

    private View A0D() {
        return A0H(0, A0W());
    }

    private View A0E() {
        return A0H(A0W() - 1, -1);
    }

    private View A0F() {
        return A0t(this.A05 ? 0 : A0W() - 1);
    }

    private View A0G() {
        return A0t(this.A05 ? A0W() - 1 : 0);
    }

    private final View A0H(int i2, int i3) {
        int next;
        int acceptableBoundsFlag;
        int preferredBoundsFlag;
        A2D();
        if (i3 > i2) {
            next = 1;
        } else {
            next = i3 < i2 ? -1 : 0;
        }
        if (next == 0) {
            View A0t = A0t(i2);
            String[] strArr = A0G;
            String str = strArr[6];
            String str2 = strArr[7];
            int length = str.length();
            int next2 = str2.length();
            if (length != next2) {
                throw new RuntimeException();
            }
            A0G[5] = "tEP4S10y6AtQbDA9ff3H424KLTnX0k7";
            return A0t;
        }
        int preferredBoundsFlag2 = this.A04.A0F(A0t(i2));
        int next3 = this.A04.A0A();
        if (preferredBoundsFlag2 < next3) {
            acceptableBoundsFlag = 16644;
            preferredBoundsFlag = 16388;
        } else {
            acceptableBoundsFlag = 4161;
            preferredBoundsFlag = FragmentTransaction.TRANSIT_FRAGMENT_OPEN;
        }
        int next4 = this.A00;
        if (next4 == 0) {
            return super.A04.A00(i2, i3, acceptableBoundsFlag, preferredBoundsFlag);
        }
        return super.A05.A00(i2, i3, acceptableBoundsFlag, preferredBoundsFlag);
    }

    private final View A0J(int i2, int i3, boolean z, boolean z2) {
        int i4;
        A2D();
        int i5 = 0;
        if (z) {
            i4 = 24579;
        } else {
            i4 = DtbConstants.DEFAULT_PLAYER_WIDTH;
        }
        if (z2) {
            i5 = DtbConstants.DEFAULT_PLAYER_WIDTH;
        }
        int i6 = this.A00;
        int acceptableBoundsFlag = A0G[1].charAt(30);
        if (acceptableBoundsFlag != 111) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "NnwW0AnvRBQDKBAe7Vp9NN4SqY6y39Zg";
        strArr[4] = "snWQRfIRwdJNOSPMdDWVpUmegwlUrdsl";
        if (i6 == 0) {
            return super.A04.A00(i2, i3, i4, i5);
        }
        return super.A05.A00(i2, i3, i4, i5);
    }

    private View A0K(C04874k c04874k, C04944r c04944r) {
        return A2C(c04874k, c04944r, 0, A0W(), c04944r.A03());
    }

    private View A0L(C04874k c04874k, C04944r c04944r) {
        return A2C(c04874k, c04944r, A0W() - 1, -1, c04944r.A03());
    }

    private View A0M(C04874k c04874k, C04944r c04944r) {
        return this.A05 ? A0D() : A0E();
    }

    private View A0N(C04874k c04874k, C04944r c04944r) {
        return this.A05 ? A0E() : A0D();
    }

    private View A0O(C04874k c04874k, C04944r c04944r) {
        return this.A05 ? A0K(c04874k, c04944r) : A0L(c04874k, c04944r);
    }

    private View A0P(C04874k c04874k, C04944r c04944r) {
        return this.A05 ? A0L(c04874k, c04944r) : A0K(c04874k, c04944r);
    }

    private View A0Q(boolean z, boolean z2) {
        if (this.A05) {
            return A0J(0, A0W(), z, z2);
        }
        return A0J(A0W() - 1, -1, z, z2);
    }

    private View A0R(boolean z, boolean z2) {
        if (this.A05) {
            return A0J(A0W() - 1, -1, z, z2);
        }
        return A0J(0, A0W(), z, z2);
    }

    private final C4H A0S() {
        return new C4H();
    }

    private void A0U() {
        if (this.A00 == 1 || !A2J()) {
            this.A05 = this.A0A;
            return;
        }
        boolean z = !this.A0A;
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0G;
        strArr2[6] = "rvopS3hSB7itRsuyG";
        strArr2[7] = "9RTUShXs4ZXrU4n03";
        this.A05 = z;
    }

    private void A0W(int i2, int i3) {
        this.A07.A00 = this.A04.A07() - i3;
        this.A07.A03 = this.A05 ? -1 : 1;
        this.A07.A01 = i2;
        this.A07.A05 = 1;
        this.A07.A06 = i3;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0X(int i2, int i3) {
        this.A07.A00 = i3 - this.A04.A0A();
        this.A07.A01 = i2;
        this.A07.A03 = this.A05 ? 1 : -1;
        this.A07.A05 = -1;
        this.A07.A06 = i3;
        this.A07.A07 = Integer.MIN_VALUE;
    }

    private void A0Y(int i2, int i3, boolean z, C04944r c04944r) {
        int A0A;
        this.A07.A09 = A0i();
        this.A07.A02 = A0C(c04944r);
        this.A07.A05 = i2;
        if (i2 == 1) {
            this.A07.A02 += this.A04.A08();
            View A0F2 = A0F();
            C4H c4h = this.A07;
            if (!this.A05) {
                r4 = 1;
            }
            c4h.A03 = r4;
            this.A07.A01 = A0p(A0F2) + this.A07.A03;
            this.A07.A06 = this.A04.A0C(A0F2);
            A0A = this.A04.A0C(A0F2) - this.A04.A07();
        } else {
            View A0G2 = A0G();
            this.A07.A02 += this.A04.A0A();
            this.A07.A03 = this.A05 ? 1 : -1;
            this.A07.A01 = A0p(A0G2) + this.A07.A03;
            this.A07.A06 = this.A04.A0F(A0G2);
            A0A = (-this.A04.A0F(A0G2)) + this.A04.A0A();
        }
        this.A07.A00 = i3;
        if (z) {
            C4H c4h2 = this.A07;
            int scrollingOffset = c4h2.A00;
            c4h2.A00 = scrollingOffset - A0A;
        }
        this.A07.A07 = A0A;
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        A0G[1] = "rmKnvh8FAT7bzRdUkYGsCRYa1fX1DRoz";
    }

    private void A0Z(C4F c4f) {
        A0W(c4f.A01, c4f.A00);
    }

    private void A0a(C4F c4f) {
        A0X(c4f.A01, c4f.A00);
    }

    private void A0b(C04874k c04874k, int i2) {
        int A0W = A0W();
        if (i2 < 0) {
            return;
        }
        int A06 = this.A04.A06() - i2;
        if (this.A05) {
            for (int i3 = 0; i3 < A0W; i3++) {
                View A0t = A0t(i3);
                int childCount = this.A04.A0F(A0t);
                if (childCount >= A06) {
                    int childCount2 = this.A04.A0H(A0t);
                    if (childCount2 >= A06) {
                    }
                }
                A0d(c04874k, 0, i3);
                return;
            }
            return;
        }
        for (int i4 = A0W - 1; i4 >= 0; i4--) {
            View A0t2 = A0t(i4);
            int childCount3 = this.A04.A0F(A0t2);
            if (childCount3 >= A06) {
                int childCount4 = this.A04.A0H(A0t2);
                if (childCount4 >= A06) {
                }
            }
            int childCount5 = A0W - 1;
            A0d(c04874k, childCount5, i4);
            return;
        }
    }

    private void A0c(C04874k c04874k, int i2) {
        if (i2 < 0) {
            return;
        }
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[0] = "66";
        int A0W = A0W();
        if (this.A05) {
            for (int i3 = A0W - 1; i3 >= 0; i3--) {
                View A0t = A0t(i3);
                int limit = this.A04.A0C(A0t);
                if (limit <= i2) {
                    C4M c4m = this.A04;
                    String[] strArr2 = A0G;
                    String str = strArr2[6];
                    String str2 = strArr2[7];
                    int childCount = str.length();
                    int limit2 = str2.length();
                    if (childCount != limit2) {
                        int limit3 = c4m.A0G(A0t);
                        if (limit3 <= i2) {
                        }
                    } else {
                        A0G[3] = "uDZbJl3GZvnd0";
                        int limit4 = c4m.A0G(A0t);
                        if (limit4 <= i2) {
                        }
                    }
                }
                int limit5 = A0W - 1;
                A0d(c04874k, limit5, i3);
                return;
            }
            return;
        }
        for (int i4 = 0; i4 < A0W; i4++) {
            View A0t2 = A0t(i4);
            int A0C = this.A04.A0C(A0t2);
            int childCount2 = A0G[3].length();
            if (childCount2 == 28) {
                throw new RuntimeException();
            }
            A0G[1] = "ET87P0AumYMcjI6vylu4qFXoEmTHeXod";
            if (A0C <= i2) {
                int limit6 = this.A04.A0G(A0t2);
                if (limit6 <= i2) {
                }
            }
            A0d(c04874k, 0, i4);
            return;
        }
    }

    private void A0d(C04874k c04874k, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        if (i3 > i2) {
            for (int i4 = i3 - 1; i4 >= i2; i4--) {
                A14(i4, c04874k);
            }
            return;
        }
        while (i2 > i3) {
            A14(i2, c04874k);
            i2--;
        }
    }

    private void A0e(C04874k c04874k, C4H c4h) {
        if (!c4h.A0B || c4h.A09) {
            return;
        }
        int i2 = c4h.A05;
        String[] strArr = A0G;
        if (strArr[6].length() == strArr[7].length()) {
            String[] strArr2 = A0G;
            strArr2[2] = "M7iaeQoExhHh03f7x1XNzmreS2Lq1zJK";
            strArr2[4] = "3weclwG7n9RXAySrMV3Jn51LrKgutG4n";
            if (i2 == -1) {
                int i3 = c4h.A07;
                if (A0G[1].charAt(30) == 'o') {
                    A0G[3] = "CiNTyTfZO3PW6tP";
                    A0b(c04874k, i3);
                    return;
                }
            } else {
                A0c(c04874k, c4h.A07);
                return;
            }
        }
        throw new RuntimeException();
    }

    private void A0f(C04874k c04874k, C04944r c04944r, int scrapExtraEnd, int scrapExtraEnd2) {
        if (!c04944r.A08() || A0W() == 0 || c04944r.A07() || !A26()) {
            return;
        }
        int i2 = 0;
        int scrapExtraStart = 0;
        List<AbstractC04974u> A0J = c04874k.A0J();
        int i3 = A0J.size();
        int A0p = A0p(A0t(0));
        for (int scrapSize = 0; scrapSize < i3; scrapSize++) {
            AbstractC04974u abstractC04974u = A0J.get(scrapSize);
            if (!abstractC04974u.A0c()) {
                int direction = 1;
                if ((abstractC04974u.A0I() < A0p) != this.A05) {
                    direction = -1;
                }
                if (direction == -1) {
                    i2 += this.A04.A0D(abstractC04974u.A0H);
                } else {
                    scrapExtraStart += this.A04.A0D(abstractC04974u.A0H);
                }
            }
        }
        this.A07.A08 = A0J;
        if (i2 > 0) {
            A0X(A0p(A0G()), scrapExtraEnd);
            this.A07.A02 = i2;
            this.A07.A00 = 0;
            this.A07.A04();
            A08(c04874k, this.A07, c04944r, false);
        }
        if (scrapExtraStart > 0) {
            A0W(A0p(A0F()), scrapExtraEnd2);
            this.A07.A02 = scrapExtraStart;
            this.A07.A00 = 0;
            this.A07.A04();
            A08(c04874k, this.A07, c04944r, false);
        }
        this.A07.A08 = null;
    }

    private void A0g(C04874k c04874k, C04944r c04944r, C4F c4f) {
        if (A0k(c04944r, c4f)) {
            return;
        }
        boolean A0j = A0j(c04874k, c04944r, c4f);
        String[] strArr = A0G;
        if (strArr[2].charAt(4) == strArr[4].charAt(4)) {
            throw new RuntimeException();
        }
        A0G[3] = "XDJ2jDWhUW9a7iN";
        if (A0j) {
            return;
        }
        c4f.A02();
        c4f.A01 = this.A0C ? c04944r.A03() - 1 : 0;
    }

    private final void A0h(boolean z) {
        A22(null);
        if (z == this.A0A) {
            return;
        }
        this.A0A = z;
        A0y();
    }

    private final boolean A0i() {
        return this.A04.A09() == 0 && this.A04.A06() == 0;
    }

    private boolean A0j(C04874k c04874k, C04944r c04944r, C4F c4f) {
        View A0P;
        int A0A;
        if (A0W() == 0) {
            return false;
        }
        View A0s = A0s();
        if (A0s != null && c4f.A06(A0s, c04944r)) {
            c4f.A05(A0s);
            return true;
        }
        if (this.A08 != this.A0C) {
            return false;
        }
        if (c4f.A02) {
            A0P = A0O(c04874k, c04944r);
        } else {
            A0P = A0P(c04874k, c04944r);
        }
        if (A0P == null) {
            return false;
        }
        c4f.A04(A0P);
        if (!c04944r.A07() && A26()) {
            if (this.A04.A0F(A0P) >= this.A04.A07() || this.A04.A0C(A0P) < this.A04.A0A()) {
                if (c4f.A02) {
                    A0A = this.A04.A07();
                } else {
                    A0A = this.A04.A0A();
                }
                c4f.A00 = A0A;
            }
        }
        return true;
    }

    private boolean A0k(C04944r c04944r, C4F c4f) {
        int i2;
        int startGap;
        if (c04944r.A07() || (i2 = this.A01) == -1) {
            return false;
        }
        if (i2 < 0 || i2 >= c04944r.A03()) {
            this.A01 = -1;
            this.A02 = Integer.MIN_VALUE;
            return false;
        }
        c4f.A01 = this.A01;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState == null || !linearLayoutManager$SavedState.A01()) {
            if (this.A02 == Integer.MIN_VALUE) {
                View A1q = A1q(this.A01);
                if (A1q != null) {
                    if (this.A04.A0D(A1q) > this.A04.A0B()) {
                        c4f.A02();
                        return true;
                    }
                    if (this.A04.A0F(A1q) - this.A04.A0A() < 0) {
                        c4f.A00 = this.A04.A0A();
                        c4f.A02 = false;
                        return true;
                    }
                    int endGap = this.A04.A07() - this.A04.A0C(A1q);
                    if (endGap < 0) {
                        c4f.A00 = this.A04.A07();
                        c4f.A02 = true;
                        return true;
                    }
                    if (c4f.A02) {
                        int startGap2 = this.A04.A0C(A1q);
                        C4M c4m = this.A04;
                        String[] strArr = A0G;
                        String str = strArr[2];
                        String str2 = strArr[4];
                        int endGap2 = str.charAt(4);
                        if (endGap2 == str2.charAt(4)) {
                            throw new RuntimeException();
                        }
                        A0G[3] = "ZbIhQvVoqDIGDPkO0OlvW9zioDplzu";
                        startGap = startGap2 + c4m.A05();
                    } else {
                        startGap = this.A04.A0F(A1q);
                    }
                    c4f.A00 = startGap;
                } else {
                    if (A0W() > 0) {
                        View child = A0t(0);
                        int endGap3 = A0p(child);
                        boolean z = this.A01 < endGap3;
                        boolean z2 = this.A05;
                        int endGap4 = A0G[1].charAt(30);
                        if (endGap4 != 111) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0G;
                        strArr2[2] = "1tNDA9T9nSDYektAgKE77gOe81bMFJSk";
                        strArr2[4] = "TZYqXNdWGZVKxzfIQyf7YZEk7yb7IRTm";
                        c4f.A02 = z == z2;
                    }
                    c4f.A02();
                }
                return true;
            }
            c4f.A02 = this.A05;
            if (this.A05) {
                c4f.A00 = this.A04.A07() - this.A02;
            } else {
                c4f.A00 = this.A04.A0A() + this.A02;
            }
            return true;
        }
        c4f.A02 = this.A03.A02;
        if (c4f.A02) {
            c4f.A00 = this.A04.A07() - this.A03.A00;
        } else {
            c4f.A00 = this.A04.A0A() + this.A03.A00;
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public int A1h(int i2, C04874k c04874k, C04944r c04944r) {
        if (this.A00 == 1) {
            return 0;
        }
        return A04(i2, c04874k, c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public int A1i(int i2, C04874k c04874k, C04944r c04944r) {
        if (this.A00 == 0) {
            return 0;
        }
        int A04 = A04(i2, c04874k, c04944r);
        String[] strArr = A0G;
        if (strArr[6].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        A0G[3] = "CDnF1shpb";
        return A04;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final int A1j(C04944r c04944r) {
        return A09(c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final int A1k(C04944r c04944r) {
        return A0A(c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final int A1l(C04944r c04944r) {
        return A0B(c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final int A1m(C04944r c04944r) {
        return A09(c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final int A1n(C04944r c04944r) {
        return A0A(c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final int A1o(C04944r c04944r) {
        return A0B(c04944r);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final Parcelable A1p() {
        if (this.A03 != null) {
            return new WrappedParcelable(new LinearLayoutManager$SavedState(this.A03));
        }
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = new LinearLayoutManager$SavedState();
        if (A0W() > 0) {
            A2D();
            boolean didLayoutFromEnd = this.A08 ^ this.A05;
            linearLayoutManager$SavedState.A02 = didLayoutFromEnd;
            if (didLayoutFromEnd) {
                View refChild = A0F();
                linearLayoutManager$SavedState.A00 = this.A04.A07() - this.A04.A0C(refChild);
                linearLayoutManager$SavedState.A01 = A0p(refChild);
            } else {
                View A0G2 = A0G();
                linearLayoutManager$SavedState.A01 = A0p(A0G2);
                linearLayoutManager$SavedState.A00 = this.A04.A0F(A0G2) - this.A04.A0A();
            }
        } else {
            linearLayoutManager$SavedState.A00();
        }
        return new WrappedParcelable(linearLayoutManager$SavedState);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final View A1q(int i2) {
        int firstChild = A0W();
        if (firstChild == 0) {
            return null;
        }
        int childCount = i2 - A0p(A0t(0));
        if (childCount >= 0 && childCount < firstChild) {
            View A0t = A0t(childCount);
            if (A0p(A0t) == i2) {
                return A0t;
            }
        }
        return super.A1q(i2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public View A1r(View view, int i2, C04874k c04874k, C04944r c04944r) {
        int A2B;
        View A0M;
        View nextCandidate;
        A0U();
        if (A0W() == 0 || (A2B = A2B(i2)) == Integer.MIN_VALUE) {
            return null;
        }
        A2D();
        A2D();
        int layoutDir = this.A04.A0B();
        A0Y(A2B, (int) (layoutDir * 0.33333334f), false, c04944r);
        this.A07.A07 = Integer.MIN_VALUE;
        this.A07.A0B = false;
        A08(c04874k, this.A07, c04944r, true);
        if (A2B == -1) {
            A0M = A0N(c04874k, c04944r);
        } else {
            A0M = A0M(c04874k, c04944r);
        }
        if (A2B == -1) {
            nextCandidate = A0G();
        } else {
            nextCandidate = A0F();
        }
        boolean hasFocusable = nextCandidate.hasFocusable();
        if (A0G[0].length() == 7) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[2] = "JGtMOr7ZHjmwUVfbInfaZmEhr0nxGN38";
        strArr[4] = "jCrgpf8bwQbyd1C9u6FfAt5OnK6gBhSa";
        if (hasFocusable) {
            if (A0M == null) {
                return null;
            }
            return nextCandidate;
        }
        return A0M;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public C04814d A1s() {
        return new C04814d(-2, -2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public void A1t(int i2) {
        this.A01 = i2;
        this.A02 = Integer.MIN_VALUE;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.A00();
        }
        A0y();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final void A1u(int i2, int i3, C04944r c04944r, InterfaceC04784a interfaceC04784a) {
        if (this.A00 != 0) {
            i2 = i3;
        }
        int delta = A0W();
        if (delta == 0 || i2 == 0) {
            return;
        }
        A2D();
        int i4 = i2 > 0 ? 1 : -1;
        int delta2 = Math.abs(i2);
        A0Y(i4, delta2, true, c04944r);
        A2I(c04944r, this.A07, interfaceC04784a);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final void A1v(int i2, InterfaceC04784a interfaceC04784a) {
        boolean z;
        int direction;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null && linearLayoutManager$SavedState.A01()) {
            z = this.A03.A02;
            direction = this.A03.A01;
        } else {
            A0U();
            z = this.A05;
            int i3 = this.A01;
            String[] strArr = A0G;
            if (strArr[6].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            A0G[1] = "j12HxmlCdcFNOCf90EDMVBFIs8rsuaoM";
            if (i3 == -1) {
                direction = z ? i2 - 1 : 0;
            } else {
                direction = this.A01;
            }
        }
        int i4 = z ? -1 : 1;
        for (int i5 = 0; i5 < this.A06 && direction >= 0 && direction < i2; i5++) {
            interfaceC04784a.A3O(direction, 0);
            direction += i4;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final void A1w(Parcelable parcelable) {
        if (!(parcelable instanceof WrappedParcelable)) {
            return;
        }
        ClassLoader classLoader = getClass().getClassLoader();
        if (A0G[1].charAt(30) == 'o') {
            A0G[1] = "tHEWx5U9TGfOm0s3U2zrO5nR7UMaVIoI";
            if (classLoader == null) {
                return;
            }
            if (A0G[5].length() == 31) {
                A0G[3] = "tm";
                Parcelable state = ((WrappedParcelable) parcelable).unwrap(classLoader);
                if (state instanceof LinearLayoutManager$SavedState) {
                    this.A03 = (LinearLayoutManager$SavedState) state;
                    A0y();
                    return;
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final void A1x(AccessibilityEvent accessibilityEvent) {
        super.A1x(accessibilityEvent);
        if (A0W() > 0) {
            accessibilityEvent.setFromIndex(A28());
            int A29 = A29();
            if (A0G[3].length() == 28) {
                throw new RuntimeException();
            }
            A0G[3] = "9E5bhv9RVKulu";
            accessibilityEvent.setToIndex(A29);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
    
        if (r9.A02 == Integer.MIN_VALUE) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ae, code lost:
    
        r1 = A1q(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b2, code lost:
    
        if (r1 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b6, code lost:
    
        if (r9.A05 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b8, code lost:
    
        r8 = r9.A04.A07() - r9.A04.A0C(r1);
        r5 = com.facebook.ads.redexgen.X.ZC.A0G;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d6, code lost:
    
        if (r5[2].charAt(4) == r5[4].charAt(4)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d8, code lost:
    
        com.facebook.ads.redexgen.X.ZC.A0G[5] = "r3FnQil1r32czyLALUutLd0XCkxYZ4G";
        r8 = r8 - r9.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e2, code lost:
    
        if (r8 <= 0) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e4, code lost:
    
        r6 = r6 + r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0208, code lost:
    
        r7 = r7 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x020b, code lost:
    
        r5 = com.facebook.ads.redexgen.X.ZC.A0G;
        r5[2] = "sdmiyO1ExKOYMO2wbr6XNnW0K6t4WoaH";
        r5[4] = "ty9AfnxQn4ghzZPCSImQPyrccPhuEwJu";
        r8 = r8 - r9.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x021c, code lost:
    
        r8 = r9.A02 - (r9.A04.A0F(r1) - r9.A04.A0A());
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x023a, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A1y(com.facebook.ads.redexgen.X.C04874k r10, com.facebook.ads.redexgen.X.C04944r r11) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.ZC.A1y(com.facebook.ads.redexgen.X.4k, com.facebook.ads.redexgen.X.4r):void");
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public void A1z(C04944r c04944r) {
        super.A1z(c04944r);
        this.A03 = null;
        this.A01 = -1;
        this.A02 = Integer.MIN_VALUE;
        this.A0D.A03();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final void A20(ED ed, C04874k c04874k) {
        super.A20(ed, c04874k);
        if (this.A09) {
            A1I(c04874k);
            c04874k.A0P();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public void A21(ED ed, C04944r c04944r, int i2) {
        ZB linearSmoothScroller = new ZB(ed.getContext());
        linearSmoothScroller.A0A(i2);
        A1L(linearSmoothScroller);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final void A22(String str) {
        if (this.A03 == null) {
            super.A22(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final boolean A23() {
        if (A0Y() != 1073741824 && A0i() != 1073741824) {
            boolean A1W = A1W();
            if (A0G[0].length() == 7) {
                throw new RuntimeException();
            }
            A0G[0] = "ZYU5Lu8KJdo1W8";
            if (A1W) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final boolean A24() {
        return this.A00 == 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public final boolean A25() {
        return this.A00 == 1;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC04804c
    public boolean A26() {
        return this.A03 == null && this.A08 == this.A0C;
    }

    public final int A27() {
        View child = A0J(0, A0W(), true, false);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A28() {
        View child = A0J(0, A0W(), false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A29() {
        View child = A0J(A0W() - 1, -1, false, true);
        if (child == null) {
            return -1;
        }
        return A0p(child);
    }

    public final int A2A() {
        return this.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (A2J() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if (r3 == 1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001c, code lost:
    
        if (r3 == 1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A2B(int r8) {
        /*
            r7 = this;
            r6 = -1
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = 1
            switch(r8) {
                case 1: goto L8;
                case 2: goto L31;
                case 17: goto L3e;
                case 33: goto L46;
                case 66: goto L4e;
                case 130: goto L54;
                default: goto L7;
            }
        L7:
            return r5
        L8:
            int r3 = r7.A00
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            r0 = 6
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L1f
            if (r3 != r4) goto L29
        L1e:
            return r6
        L1f:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            java.lang.String r1 = "tdW2fzf"
            r0 = 3
            r2[r0] = r1
            if (r3 != r4) goto L29
            goto L1e
        L29:
            boolean r0 = r7.A2J()
            if (r0 == 0) goto L30
            return r4
        L30:
            return r6
        L31:
            int r0 = r7.A00
            if (r0 != r4) goto L36
            return r4
        L36:
            boolean r0 = r7.A2J()
            if (r0 == 0) goto L3d
            return r6
        L3d:
            return r4
        L3e:
            int r0 = r7.A00
            if (r0 != 0) goto L43
        L42:
            return r6
        L43:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L42
        L46:
            int r0 = r7.A00
            if (r0 != r4) goto L4b
        L4a:
            return r6
        L4b:
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L4a
        L4e:
            int r0 = r7.A00
            if (r0 != 0) goto L53
            r5 = 1
        L53:
            return r5
        L54:
            int r3 = r7.A00
            java.lang.String[] r1 = com.facebook.ads.redexgen.X.ZC.A0G
            r0 = 1
            r1 = r1[r0]
            r0 = 30
            char r1 = r1.charAt(r0)
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto L6b
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L6b:
            java.lang.String[] r2 = com.facebook.ads.redexgen.X.ZC.A0G
            java.lang.String r1 = "6DQtaB3lJkGKNvmH8s9QQc68TsOBLDE"
            r0 = 3
            r2[r0] = r1
            if (r3 != r4) goto L75
            r5 = 1
        L75:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.ZC.A2B(int):int");
    }

    public View A2C(C04874k c04874k, C04944r c04944r, int i2, int i3, int i4) {
        A2D();
        View view = null;
        View view2 = null;
        int A0A = this.A04.A0A();
        int boundsEnd = this.A04.A07();
        int boundsStart = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View outOfBoundsMatch = A0t(i2);
            int A0p = A0p(outOfBoundsMatch);
            if (A0p >= 0 && A0p < i4) {
                if (((C04814d) outOfBoundsMatch.getLayoutParams()).A02()) {
                    if (view == null) {
                        view = outOfBoundsMatch;
                    }
                } else if (this.A04.A0F(outOfBoundsMatch) >= boundsEnd || this.A04.A0C(outOfBoundsMatch) < A0A) {
                    if (view2 == null) {
                        view2 = outOfBoundsMatch;
                    }
                } else {
                    return outOfBoundsMatch;
                }
            }
            i2 += boundsStart;
        }
        return view2 != null ? view2 : view;
    }

    public final void A2D() {
        if (this.A07 == null) {
            this.A07 = A0S();
        }
        if (this.A04 == null) {
            this.A04 = C4M.A02(this, this.A00);
        }
    }

    public final void A2E(int i2) {
        if (i2 != 0 && i2 != 1) {
            throw new IllegalArgumentException(A0T(0, 20, 1) + i2);
        }
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[1] = "wMuOUB68W5cmyVCUMue198JFnL9Wkeot";
        A22(null);
        if (i2 == this.A00) {
            return;
        }
        this.A00 = i2;
        this.A04 = null;
        A0y();
    }

    public final void A2F(int i2, int i3) {
        this.A01 = i2;
        this.A02 = i3;
        LinearLayoutManager$SavedState linearLayoutManager$SavedState = this.A03;
        if (linearLayoutManager$SavedState != null) {
            linearLayoutManager$SavedState.A00();
        }
        A0y();
        if (A0G[1].charAt(30) != 'o') {
            throw new RuntimeException();
        }
        A0G[3] = "tDl3kZGUKMTs";
    }

    public void A2G(C04874k c04874k, C04944r c04944r, C4F c4f, int i2) {
    }

    public void A2H(C04874k c04874k, C04944r c04944r, C4H c4h, C4G c4g) {
        int A0g;
        int right;
        int i2;
        int i3;
        View A03 = c4h.A03(c04874k);
        if (A03 == null) {
            c4g.A01 = true;
            return;
        }
        C04814d c04814d = (C04814d) A03.getLayoutParams();
        if (c4h.A08 == null) {
            if (this.A05 == (c4h.A05 == -1)) {
                A17(A03);
            } else {
                A19(A03, 0);
            }
        } else {
            boolean z = this.A05;
            int bottom = c4h.A05;
            if (z == (bottom == -1)) {
                A16(A03);
            } else {
                A18(A03, 0);
            }
        }
        A1A(A03, 0, 0);
        c4g.A00 = this.A04.A0D(A03);
        if (this.A00 == 1) {
            if (A2J()) {
                i3 = A0h() - A0f();
                i2 = i3 - this.A04.A0E(A03);
            } else {
                i2 = A0e();
                i3 = this.A04.A0E(A03) + i2;
            }
            if (c4h.A05 == -1) {
                right = c4h.A06;
                A0g = c4h.A06 - c4g.A00;
            } else {
                A0g = c4h.A06;
                right = c4h.A06 + c4g.A00;
            }
        } else {
            A0g = A0g();
            right = this.A04.A0E(A03) + A0g;
            int bottom2 = c4h.A05;
            if (bottom2 == -1) {
                i3 = c4h.A06;
                int i4 = c4h.A06;
                int bottom3 = c4g.A00;
                i2 = i4 - bottom3;
            } else {
                i2 = c4h.A06;
                int i5 = c4h.A06;
                int bottom4 = c4g.A00;
                i3 = i5 + bottom4;
            }
        }
        A1B(A03, i2, A0g, i3, right);
        if (c04814d.A02() || c04814d.A01()) {
            c4g.A03 = true;
        }
        c4g.A02 = A03.hasFocusable();
    }

    public void A2I(C04944r c04944r, C4H c4h, InterfaceC04784a interfaceC04784a) {
        int i2 = c4h.A01;
        if (i2 >= 0) {
            int pos = c04944r.A03();
            if (i2 < pos) {
                int pos2 = c4h.A07;
                interfaceC04784a.A3O(i2, Math.max(0, pos2));
            }
        }
    }

    public final boolean A2J() {
        return A0a() == 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04914o
    public final PointF A4L(int i2) {
        if (A0W() == 0) {
            return null;
        }
        int i3 = (i2 < A0p(A0t(0))) != this.A05 ? -1 : 1;
        int i4 = this.A00;
        int firstChildPos = A0G[0].length();
        if (firstChildPos == 7) {
            throw new RuntimeException();
        }
        A0G[5] = "5EjIyJt0kzQOvAP28HqeuGPqaebz9kN";
        if (i4 == 0) {
            return new PointF(i3, 0.0f);
        }
        return new PointF(0.0f, i3);
    }
}
