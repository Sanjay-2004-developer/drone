package com.facebook.ads.redexgen.p284X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import org.objectweb.asm.Opcodes;

/* renamed from: com.facebook.ads.redexgen.X.4c */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC35914c {
    public static byte[] A0I;
    public static String[] A0J = {"NGwI4w5wjKKwr8vIXUEBgcadgt82Mvhc", "UEWVJJvMFTFlt7hH7ERCIJOXwkHPD", "VrTEPZjwbsMyuvHOm", "2WwBzOWctlsBfaK16SO", "SN9IkStz5", "kDHla2kaeJhueA2usdy0jZceB2KGO", "Oz8ehwpCKAgd43CqPtwSSE9zN5", "pRsAYaXPUkY6EiG3qKZOmbtQ8"};
    public int A00;
    public C355440 A01;
    public AbstractC36044p A02;
    public C4149ED A03;
    public C36144z A04;
    public C36144z A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public boolean A0E;
    public boolean A0F;
    public final InterfaceC36124x A0G;
    public final InterfaceC36124x A0H;

    public static String A07(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A0I, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 75);
        }
        return new String(copyOfRange);
    }

    public static void A08() {
        byte[] bArr = {-2, 33, 33, 34, 33, -35, 19, 38, 34, 52, -35, 37, 30, 48, -35, 15, 34, 32, 54, 32, 41, 34, 47, 19, 38, 34, 52, -35, 30, 48, -35, 45, 30, 47, 34, 43, 49, -35, 31, 50, 49, -35, 51, 38, 34, 52, -35, 38, 48, -35, 43, 44, 49, -35, 30, -35, 47, 34, 30, 41, -35, 32, 37, 38, 41, 33, -21, -35, 18, 43, 35, 38, 41, 49, 34, 47, 34, 33, -35, 38, 43, 33, 34, 53, -9, -35, -5, 8, 8, 9, 14, -70, 7, 9, 16, -1, -70, -5, -70, -3, 2, 3, 6, -2, -70, 0, 12, 9, 7, -70, 8, 9, 8, -57, -1, 18, 3, 13, 14, 3, 8, 1, -70, 3, 8, -2, -1, 18, -44, -80, -61, -63, -41, -63, -54, -61, -48, -76, -57, -61, -43, 9, 31, 37, -48, 29, 37, 35, 36, -48, 31, 38, 21, 34, 34, 25, 20, 21, -48, 31, 30, -4, 17, 41, 31, 37, 36, -13, 24, 25, 28, 20, 34, 21, 30, -40, 2, 21, 19, 41, 19, 28, 21, 34, -48, 34, 21, 19, 41, 19, 28, 21, 34, -36, -48, 3, 36, 17, 36, 21, -48, 35, 36, 17, 36, 21, -39, -48, -78, -56, -50, 121, -58, -50, -52, -51, 121, -56, -49, -66, -53, -53, -62, -67, -66, 121, -52, -58, -56, -56, -51, -63, -84, -68, -53, -56, -59, -59, -83, -56, -87, -56, -52, -62, -51, -62, -56, -57, 121, -51, -56, 121, -52, -50, -55, -55, -56, -53, -51, 121, -52, -58, -56, -56, -51, -63, 121, -52, -68, -53, -56, -59, -59, -62, -57, -64};
        String[] strArr = A0J;
        if (strArr[2].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0J[6] = "kyP20liVKsmkdJ";
        A0I = bArr;
    }

    public abstract C35924d A1s();

    static {
        A08();
    }

    public AbstractC35914c() {
        C5426Z4 c5426z4 = new C5426Z4(this);
        this.A0G = c5426z4;
        C5425Z3 c5425z3 = new C5425Z3(this);
        this.A0H = c5425z3;
        this.A04 = new C36144z(c5426z4);
        this.A05 = new C36144z(c5425z3);
        this.A09 = false;
        this.A07 = false;
        this.A06 = false;
        this.A0F = true;
        this.A0E = true;
    }

    public static int A00(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        switch (mode) {
            case Integer.MIN_VALUE:
                int mode2 = Math.max(i3, i4);
                return Math.min(size, mode2);
            case 1073741824:
                return size;
            default:
                int mode3 = Math.max(i3, i4);
                return mode3;
        }
    }

    public static int A01(int i2, int i3, int i4, int i5, boolean z) {
        int max = Math.max(0, i2 - i4);
        int i6 = 0;
        int resultMode = 0;
        if (z) {
            if (i5 >= 0) {
                i6 = i5;
                String[] strArr = A0J;
                String str = strArr[5];
                String str2 = strArr[1];
                int resultSize = str.length();
                int size = str2.length();
                if (resultSize != size) {
                    throw new RuntimeException();
                }
                A0J[6] = "ru0BYCJI67FO4KgBABZqajada";
                resultMode = 1073741824;
            } else if (i5 == -1) {
                switch (i3) {
                    case Integer.MIN_VALUE:
                    case 1073741824:
                        i6 = max;
                        resultMode = i3;
                        break;
                    case 0:
                        i6 = 0;
                        int resultSize2 = A0J[3].length();
                        if (resultSize2 == 28) {
                            resultMode = 0;
                            break;
                        } else {
                            A0J[7] = "Nw";
                            resultMode = 0;
                            break;
                        }
                }
            } else if (i5 == -2) {
                i6 = 0;
                resultMode = 0;
            }
        } else if (i5 >= 0) {
            i6 = i5;
            resultMode = 1073741824;
        } else if (i5 == -1) {
            i6 = max;
            resultMode = i3;
        } else if (i5 == -2) {
            i6 = max;
            resultMode = (i3 == Integer.MIN_VALUE || i3 == 1073741824) ? Integer.MIN_VALUE : 0;
        }
        int size2 = View.MeasureSpec.makeMeasureSpec(i6, resultMode);
        return size2;
    }

    private final int A02(View view) {
        return ((C35924d) view.getLayoutParams()).A03.bottom;
    }

    private final int A03(View view) {
        return ((C35924d) view.getLayoutParams()).A03.left;
    }

    private final int A04(View view) {
        return ((C35924d) view.getLayoutParams()).A03.right;
    }

    private final int A05(View view) {
        return ((C35924d) view.getLayoutParams()).A03.top;
    }

    private final int A06(C35994k c35994k, C36064r c36064r) {
        return 0;
    }

    private final void A09(int i2) {
        A0C(i2, A0t(i2));
    }

    private final void A0A(int i2) {
        View child = A0t(i2);
        if (child != null) {
            this.A01.A0D(i2);
        }
    }

    private final void A0B(int i2, int i3) {
        View view = A0t(i2);
        if (view != null) {
            A09(i2);
            A0E(view, i3);
            return;
        }
        throw new IllegalArgumentException(A07(85, 44, 79) + i2 + this.A03.toString());
    }

    private void A0C(int i2, View view) {
        this.A01.A0C(i2);
    }

    private final void A0D(View view) {
        this.A01.A0F(view);
    }

    private final void A0E(View view, int i2) {
        A0F(view, i2, (C35924d) view.getLayoutParams());
    }

    private final void A0F(View view, int i2, C35924d c35924d) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (A0F.A0c()) {
            this.A03.A0t.A09(A0F);
        } else {
            C361752 c361752 = this.A03.A0t;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[0] = "mtQ3Ck4zhf6OC1ISSa3eadAcnNcPftbe";
            c361752.A0A(A0F);
        }
        this.A01.A0H(view, i2, c35924d, A0F.A0c());
    }

    private void A0G(View view, int i2, boolean z) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (z || A0F.A0c()) {
            this.A03.A0t.A09(A0F);
        } else {
            this.A03.A0t.A0A(A0F);
        }
        C35924d c35924d = (C35924d) view.getLayoutParams();
        if (A0F.A0i() || A0F.A0d()) {
            if (A0F.A0d()) {
                A0F.A0S();
            } else {
                A0F.A0O();
            }
            this.A01.A0H(view, i2, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            C4149ED c4149ed = this.A03;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[7] = "5ABI9jSeQ";
            if (parent == c4149ed) {
                int A07 = this.A01.A07(view);
                if (i2 == -1) {
                    i2 = this.A01.A05();
                }
                if (A07 != -1) {
                    if (A07 != i2) {
                        this.A03.A06.A0B(A07, i2);
                    }
                } else {
                    throw new IllegalStateException(A07(0, 85, 114) + this.A03.indexOfChild(view) + this.A03.A1I());
                }
            } else {
                this.A01.A0I(view, i2, false);
                c35924d.A01 = true;
                AbstractC36044p abstractC36044p = this.A02;
                if (abstractC36044p != null && abstractC36044p.A0F()) {
                    this.A02.A0C(view);
                }
            }
        }
        if (c35924d.A02) {
            A0F.A0H.invalidate();
            c35924d.A02 = false;
        }
    }

    private final void A0H(View view, Rect rect) {
        C4149ED.A0o(view, rect);
    }

    private void A0J(C35994k c35994k, int i2, View view) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (A0F.A0h()) {
            return;
        }
        if (A0F.A0b() && !A0F.A0c() && !this.A03.A04.A0A()) {
            A0A(i2);
            c35994k.A0b(A0F);
        } else {
            A09(i2);
            c35994k.A0W(view);
            this.A03.A0t.A0C(A0F);
        }
    }

    private final void A0K(C35994k c35994k, C36064r c36064r, AccessibilityEvent accessibilityEvent) {
        C4149ED c4149ed = this.A03;
        if (c4149ed == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (A0J[6].length() == 1) {
            throw new RuntimeException();
        }
        String[] strArr = A0J;
        strArr[2] = "A1LbQwkKC8kdEmdjm";
        strArr[4] = "mpAFCzQjd";
        if (!c4149ed.canScrollVertically(1) && !this.A03.canScrollVertically(-1) && !this.A03.canScrollHorizontally(-1) && !this.A03.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        if (A0J[7].length() != 8) {
            A0J[0] = "LKoEdNrfwYhRE769hHSL4lsoF7TmWWKx";
            if (this.A03.A04 == null) {
                return;
            }
        } else if (this.A03.A04 == null) {
            return;
        }
        accessibilityEvent.setItemCount(this.A03.A04.A0D());
    }

    private final void A0L(C35994k c35994k, C36064r c36064r, C35343g c35343g) {
        if (this.A03.canScrollVertically(-1) || this.A03.canScrollHorizontally(-1)) {
            c35343g.A0N(8192);
            c35343g.A0R(true);
        }
        if (this.A03.canScrollVertically(1) || this.A03.canScrollHorizontally(1)) {
            c35343g.A0N(4096);
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0J;
            strArr2[2] = "WKK7ZU1nOyoZ4isR3";
            strArr2[4] = "S1xUaVTVF";
            c35343g.A0R(true);
        }
        C35313d collectionInfo = C35313d.A00(A0r(c35994k, c36064r), A0q(c35994k, c36064r), A0P(c35994k, c36064r), A06(c35994k, c36064r));
        c35343g.A0P(collectionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(AbstractC36044p abstractC36044p) {
        if (this.A02 == abstractC36044p) {
            this.A02 = null;
        }
    }

    private final boolean A0N() {
        AbstractC36044p abstractC36044p = this.A02;
        return abstractC36044p != null && abstractC36044p.A0F();
    }

    public static boolean A0O(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i2 != i4) {
            return false;
        }
        switch (mode) {
            case Integer.MIN_VALUE:
                if (size >= i2) {
                }
                break;
            case 0:
                break;
            case 1073741824:
                if (size == i2) {
                }
                break;
        }
        return false;
    }

    private final boolean A0P(C35994k c35994k, C36064r c36064r) {
        return false;
    }

    private final boolean A0Q(C35994k c35994k, C36064r c36064r, int i2, Bundle bundle) {
        C4149ED c4149ed = this.A03;
        if (c4149ed == null) {
            return false;
        }
        int i3 = 0;
        int i4 = 0;
        switch (i2) {
            case 4096:
                if (c4149ed.canScrollVertically(1)) {
                    i3 = (A0X() - A0g()) - A0d();
                }
                if (this.A03.canScrollHorizontally(1)) {
                    i4 = (A0h() - A0e()) - A0f();
                    break;
                }
                break;
            case 8192:
                if (c4149ed.canScrollVertically(-1)) {
                    i3 = -((A0X() - A0g()) - A0d());
                }
                if (this.A03.canScrollHorizontally(-1)) {
                    i4 = -((A0h() - A0e()) - A0f());
                    break;
                }
                break;
        }
        if (i3 == 0 && i4 == 0) {
            return false;
        }
        C4149ED c4149ed2 = this.A03;
        if (A0J[7].length() == 8) {
            throw new RuntimeException();
        }
        A0J[7] = "6TTpYbQ6a4";
        c4149ed2.scrollBy(i4, i3);
        return true;
    }

    private final boolean A0R(C35994k c35994k, C36064r c36064r, View view, int i2, Bundle bundle) {
        return false;
    }

    private boolean A0S(C4149ED c4149ed, int i2, int i3) {
        View focusedChild = c4149ed.getFocusedChild();
        if (focusedChild == null) {
            return false;
        }
        int parentBottom = A0e();
        int parentRight = A0g();
        int parentTop = A0h();
        int parentTop2 = parentTop - A0f();
        int parentLeft = A0X();
        int parentLeft2 = parentLeft - A0d();
        Rect rect = this.A03.A0p;
        A0H(focusedChild, rect);
        if (rect.left - i2 >= parentTop2 || rect.right - i2 <= parentBottom || rect.top - i3 >= parentLeft2 || rect.bottom - i3 <= parentRight) {
            return false;
        }
        if (A0J[3].length() == 28) {
            throw new RuntimeException();
        }
        A0J[0] = "D1nd79aIos3YYe4Hq7EzCaafqnQh2NEe";
        return true;
    }

    @Deprecated
    private final boolean A0T(C4149ED c4149ed, View view, View view2) {
        return A0N() || c4149ed.A1v();
    }

    private int[] A0U(View view, Rect rect) {
        int[] iArr = new int[2];
        int offScreenRight = A0e();
        int offScreenTop = A0g();
        int dy = A0h() - A0f();
        int offScreenLeft = A0X() - A0d();
        int childBottom = (view.getLeft() + rect.left) - view.getScrollX();
        int childRight = (view.getTop() + rect.top) - view.getScrollY();
        int childTop = rect.width() + childBottom;
        int parentLeft = rect.height();
        int childLeft = Math.min(0, childBottom - offScreenRight);
        int parentBottom = Math.min(0, childRight - offScreenTop);
        int parentTop = Math.max(0, childTop - dy);
        int parentLeft2 = Math.max(0, (parentLeft + childRight) - offScreenLeft);
        if (A0a() == 1) {
            if (parentTop == 0) {
                parentTop = Math.max(childLeft, childTop - dy);
            }
        } else {
            parentTop = childLeft != 0 ? childLeft : Math.min(childBottom - offScreenRight, parentTop);
        }
        if (parentBottom == 0) {
            parentBottom = Math.min(childRight - offScreenTop, parentLeft2);
        }
        iArr[0] = parentTop;
        iArr[1] = parentBottom;
        if (A0J[0].charAt(31) == 'p') {
            throw new RuntimeException();
        }
        A0J[0] = "97vXAXgJ0WxvI5IvBZpOR2Ky1DZNuVnu";
        return iArr;
    }

    public final int A0V() {
        return -1;
    }

    public final int A0W() {
        C355440 c355440 = this.A01;
        if (c355440 != null) {
            return c355440.A05();
        }
        return 0;
    }

    public final int A0X() {
        return this.A0A;
    }

    public final int A0Y() {
        return this.A0B;
    }

    public final int A0Z() {
        C4149ED c4149ed = this.A03;
        AbstractC35794Q a2 = c4149ed != null ? c4149ed.getAdapter() : null;
        if (a2 != null) {
            return a2.A0D();
        }
        return 0;
    }

    public final int A0a() {
        return C35103H.A01(this.A03);
    }

    public final int A0b() {
        return C35103H.A02(this.A03);
    }

    public final int A0c() {
        return C35103H.A03(this.A03);
    }

    public final int A0d() {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            return c4149ed.getPaddingBottom();
        }
        return 0;
    }

    public final int A0e() {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            return c4149ed.getPaddingLeft();
        }
        return 0;
    }

    public final int A0f() {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            return c4149ed.getPaddingRight();
        }
        return 0;
    }

    public final int A0g() {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            return c4149ed.getPaddingTop();
        }
        return 0;
    }

    public final int A0h() {
        return this.A0C;
    }

    public final int A0i() {
        return this.A0D;
    }

    public final int A0j(View view) {
        return view.getBottom() + A02(view);
    }

    public final int A0k(View view) {
        return view.getLeft() - A03(view);
    }

    public final int A0l(View view) {
        Rect rect = ((C35924d) view.getLayoutParams()).A03;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public final int A0m(View view) {
        Rect rect = ((C35924d) view.getLayoutParams()).A03;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public final int A0n(View view) {
        return view.getRight() + A04(view);
    }

    public final int A0o(View view) {
        return view.getTop() - A05(view);
    }

    public final int A0p(View view) {
        return ((C35924d) view.getLayoutParams()).A00();
    }

    public int A0q(C35994k c35994k, C36064r c36064r) {
        C4149ED c4149ed = this.A03;
        if (c4149ed == null || c4149ed.A04 == null || !A24()) {
            return 1;
        }
        return this.A03.A04.A0D();
    }

    public int A0r(C35994k c35994k, C36064r c36064r) {
        C4149ED c4149ed = this.A03;
        if (c4149ed == null || c4149ed.A04 == null || !A25()) {
            return 1;
        }
        return this.A03.A04.A0D();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View A0s() {
        /*
            r6 = this;
            com.facebook.ads.redexgen.X.ED r0 = r6.A03
            r5 = 0
            if (r0 != 0) goto L6
            return r5
        L6:
            android.view.View r3 = r0.getFocusedChild()
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC35914c.A0J
            r0 = 5
            r1 = r2[r0]
            r0 = 1
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L22
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L22:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC35914c.A0J
            java.lang.String r1 = "iiKud1wfkCloFGZ1U"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L4c
            com.facebook.ads.redexgen.X.40 r4 = r6.A01
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC35914c.A0J
            r0 = 5
            r1 = r2[r0]
            r0 = 1
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L4d
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC35914c.A0J
            java.lang.String r1 = "7ET4ZuKdeEmot2qkcvXky1gJdqYIXUUX"
            r0 = 0
            r2[r0] = r1
            boolean r0 = r4.A0K(r3)
            if (r0 == 0) goto L5b
        L4c:
            return r5
        L4d:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.AbstractC35914c.A0J
            java.lang.String r1 = "xPYIlKgRfeB9qWlMIQGlIgoODb"
            r0 = 7
            r2[r0] = r1
            boolean r0 = r4.A0K(r3)
            if (r0 == 0) goto L5b
            goto L4c
        L5b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.AbstractC35914c.A0s():android.view.View");
    }

    public final View A0t(int i2) {
        C355440 c355440 = this.A01;
        if (c355440 != null) {
            return c355440.A09(i2);
        }
        return null;
    }

    public final View A0u(View view, int i2) {
        return null;
    }

    public C35924d A0v(Context context, AttributeSet attributeSet) {
        return new C35924d(context, attributeSet);
    }

    public C35924d A0w(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C35924d) {
            return new C35924d((C35924d) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C35924d((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C35924d(layoutParams);
    }

    public final void A0x() {
        AbstractC36044p abstractC36044p = this.A02;
        if (abstractC36044p != null) {
            abstractC36044p.A09();
        }
    }

    public final void A0y() {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            c4149ed.requestLayout();
        }
    }

    public final void A0z(int i2) {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            c4149ed.A1U(i2);
        }
    }

    public final void A10(int i2) {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            c4149ed.A1V(i2);
        }
    }

    public final void A11(int i2, int i3) {
        this.A0C = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        this.A0D = mode;
        if (mode == 0 && !C4149ED.A1B) {
            this.A0C = 0;
        }
        this.A0A = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        this.A0B = mode2;
        if (mode2 == 0 && !C4149ED.A1B) {
            this.A0A = 0;
        }
    }

    public final void A12(int i2, int i3) {
        int A0W = A0W();
        if (A0W == 0) {
            this.A03.A1b(i2, i3);
            return;
        }
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxX = Integer.MIN_VALUE;
        for (int i6 = 0; i6 < A0W; i6++) {
            View A0t = A0t(i6);
            Rect rect = this.A03.A0p;
            A0H(A0t, rect);
            int count = rect.left;
            if (count < i4) {
                i4 = rect.left;
            }
            int count2 = rect.right;
            if (count2 > maxY) {
                maxY = rect.right;
            }
            int count3 = rect.top;
            if (count3 < i5) {
                i5 = rect.top;
            }
            int count4 = rect.bottom;
            if (count4 > maxX) {
                maxX = rect.bottom;
            }
        }
        this.A03.A0p.set(i4, i5, maxY, maxX);
        String[] strArr = A0J;
        String str = strArr[2];
        String str2 = strArr[4];
        int minX = str.length();
        int count5 = str2.length();
        if (minX == count5) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0J;
        strArr2[2] = "hT857kPIBtMq0qM94";
        strArr2[4] = "qfhhOTku3";
        A15(this.A03.A0p, i2, i3);
    }

    public final void A13(int i2, int i3) {
        this.A03.setMeasuredDimension(i2, i3);
    }

    public final void A14(int i2, C35994k c35994k) {
        View view = A0t(i2);
        A0A(i2);
        c35994k.A0X(view);
    }

    public void A15(Rect rect, int i2, int i3) {
        int usedHeight = rect.width() + A0e() + A0f();
        int height = rect.height();
        int usedWidth = A0g();
        int i4 = height + usedWidth;
        int usedWidth2 = A0d();
        int width = i4 + usedWidth2;
        int usedWidth3 = A0c();
        int usedHeight2 = A00(i2, usedHeight, usedWidth3);
        int usedWidth4 = A0b();
        A13(usedHeight2, A00(i3, width, usedWidth4));
    }

    public final void A16(View view) {
        A18(view, -1);
    }

    public final void A17(View view) {
        A19(view, -1);
    }

    public final void A18(View view, int i2) {
        A0G(view, i2, true);
    }

    public final void A19(View view, int i2) {
        A0G(view, i2, false);
    }

    public final void A1A(View view, int i2, int i3) {
        C35924d c35924d = (C35924d) view.getLayoutParams();
        Rect A1D = this.A03.A1D(view);
        int i4 = i2 + A1D.left + A1D.right;
        int i5 = i3 + A1D.top + A1D.bottom;
        int A01 = A01(A0h(), A0i(), A0e() + A0f() + c35924d.leftMargin + c35924d.rightMargin + i4, c35924d.width, A24());
        int A0X = A0X();
        int A0Y = A0Y();
        int widthSpec = A0g();
        int A012 = A01(A0X, A0Y, widthSpec + A0d() + c35924d.topMargin + c35924d.bottomMargin + i5, c35924d.height, A25());
        if (A1a(view, A01, A012, c35924d)) {
            view.measure(A01, A012);
        }
    }

    public final void A1B(View view, int i2, int i3, int i4, int i5) {
        C35924d c35924d = (C35924d) view.getLayoutParams();
        Rect rect = c35924d.A03;
        view.layout(rect.left + i2 + c35924d.leftMargin, rect.top + i3 + c35924d.topMargin, (i4 - rect.right) - c35924d.rightMargin, (i5 - rect.bottom) - c35924d.bottomMargin);
    }

    public final void A1C(View view, C35343g c35343g) {
        AbstractC36094u A0F = C4149ED.A0F(view);
        if (A0F != null && !A0F.A0c() && !this.A01.A0K(A0F.A0H)) {
            A1K(this.A03.A0r, this.A03.A0s, view, c35343g);
        }
    }

    public final void A1D(View view, C35994k c35994k) {
        A0D(view);
        c35994k.A0X(view);
    }

    public final void A1E(View view, boolean z, Rect rect) {
        Matrix matrix;
        if (z) {
            Rect rect2 = ((C35924d) view.getLayoutParams()).A03;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (this.A03 != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.A03.A0q;
            rectF.set(rect);
            matrix.mapRect(rectF);
            int floor = (int) Math.floor(rectF.left);
            int floor2 = (int) Math.floor(rectF.top);
            float f2 = rectF.right;
            String[] strArr = A0J;
            if (strArr[5].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0J[7] = "WbBFuKAltYM";
            rect.set(floor, floor2, (int) Math.ceil(f2), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public final void A1F(C35343g c35343g) {
        A0L(this.A03.A0r, this.A03.A0s, c35343g);
    }

    public final void A1G(C35994k c35994k) {
        int A0E = c35994k.A0E();
        for (int i2 = A0E - 1; i2 >= 0; i2--) {
            View A0F = c35994k.A0F(i2);
            AbstractC36094u A0F2 = C4149ED.A0F(A0F);
            if (!A0F2.A0h()) {
                A0F2.A0Z(false);
                if (A0F2.A0e()) {
                    this.A03.removeDetachedView(A0F, false);
                }
                if (this.A03.A05 != null) {
                    this.A03.A05.A0K(A0F2);
                }
                A0F2.A0Z(true);
                c35994k.A0V(A0F);
            }
        }
        c35994k.A0L();
        if (A0E > 0) {
            this.A03.invalidate();
        }
    }

    public final void A1H(C35994k c35994k) {
        int childCount = A0W();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            A0J(c35994k, i2, A0t(i2));
        }
    }

    public final void A1I(C35994k c35994k) {
        for (int A0W = A0W() - 1; A0W >= 0; A0W--) {
            if (!C4149ED.A0F(A0t(A0W)).A0h()) {
                A14(A0W, c35994k);
            }
        }
    }

    public void A1J(C35994k c35994k, C36064r c36064r, int i2, int i3) {
        this.A03.A1b(i2, i3);
    }

    public void A1K(C35994k c35994k, C36064r c36064r, View view, C35343g c35343g) {
        int A0p = A25() ? A0p(view) : 0;
        int A0p2 = A24() ? A0p(view) : 0;
        String[] strArr = A0J;
        if (strArr[5].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A0J[3] = "h476R5jl";
        C35323e itemInfo = C35323e.A00(A0p, 1, A0p2, 1, false, false);
        c35343g.A0Q(itemInfo);
    }

    public final void A1L(AbstractC36044p abstractC36044p) {
        AbstractC36044p abstractC36044p2 = this.A02;
        if (abstractC36044p2 != null && abstractC36044p != abstractC36044p2 && abstractC36044p2.A0F()) {
            this.A02.A09();
        }
        this.A02 = abstractC36044p;
        abstractC36044p.A0D(this.A03, this);
    }

    public void A1M(C4149ED c4149ed) {
    }

    public final void A1N(C4149ED c4149ed) {
        this.A07 = true;
    }

    public final void A1O(C4149ED c4149ed) {
        A11(View.MeasureSpec.makeMeasureSpec(c4149ed.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(c4149ed.getHeight(), 1073741824));
    }

    public final void A1P(C4149ED c4149ed) {
        if (c4149ed == null) {
            this.A03 = null;
            this.A01 = null;
            this.A0C = 0;
            this.A0A = 0;
        } else {
            this.A03 = c4149ed;
            this.A01 = c4149ed.A01;
            this.A0C = c4149ed.getWidth();
            this.A0A = c4149ed.getHeight();
        }
        this.A0D = 1073741824;
        this.A0B = 1073741824;
    }

    public void A1Q(C4149ED c4149ed, int i2, int i3) {
    }

    public void A1R(C4149ED c4149ed, int i2, int i3) {
    }

    public void A1S(C4149ED c4149ed, int i2, int i3, int i4) {
    }

    public void A1T(C4149ED c4149ed, int i2, int i3, Object obj) {
    }

    public final void A1U(C4149ED c4149ed, C35994k c35994k) {
        this.A07 = false;
        A20(c4149ed, c35994k);
    }

    public final void A1V(boolean z) {
        this.A06 = z;
    }

    public final boolean A1W() {
        int A0W = A0W();
        for (int i2 = 0; i2 < A0W; i2++) {
            ViewGroup.LayoutParams layoutParams = A0t(i2).getLayoutParams();
            int childCount = layoutParams.width;
            if (childCount < 0) {
                int childCount2 = layoutParams.height;
                if (childCount2 < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A1X() {
        C4149ED c4149ed = this.A03;
        return c4149ed != null && c4149ed.A0B;
    }

    public final boolean A1Y() {
        return this.A0E;
    }

    public final boolean A1Z(int i2, Bundle bundle) {
        return A0Q(this.A03.A0r, this.A03.A0s, i2, bundle);
    }

    public final boolean A1a(View view, int i2, int i3, C35924d c35924d) {
        return (!view.isLayoutRequested() && this.A0F && A0O(view.getWidth(), i2, c35924d.width) && A0O(view.getHeight(), i3, c35924d.height)) ? false : true;
    }

    public final boolean A1b(View view, int i2, Bundle bundle) {
        return A0R(this.A03.A0r, this.A03.A0s, view, i2, bundle);
    }

    public boolean A1c(C35924d c35924d) {
        return c35924d != null;
    }

    public final boolean A1d(C4149ED c4149ed, View view, Rect rect, boolean z) {
        return A1e(c4149ed, view, rect, z, false);
    }

    public final boolean A1e(C4149ED c4149ed, View view, Rect rect, boolean z, boolean z2) {
        int[] scrollAmount = A0U(view, rect);
        int i2 = scrollAmount[0];
        int i3 = scrollAmount[1];
        if ((z2 && !A0S(c4149ed, i2, i3)) || (i2 == 0 && i3 == 0)) {
            return false;
        }
        if (z) {
            c4149ed.scrollBy(i2, i3);
        } else {
            c4149ed.A1f(i2, i3);
        }
        return true;
    }

    public final boolean A1f(C4149ED c4149ed, C36064r c36064r, View view, View view2) {
        return A0T(c4149ed, view, view2);
    }

    public final boolean A1g(C4149ED c4149ed, ArrayList<View> views, int i2, int i3) {
        return false;
    }

    public int A1h(int i2, C35994k c35994k, C36064r c36064r) {
        return 0;
    }

    public int A1i(int i2, C35994k c35994k, C36064r c36064r) {
        return 0;
    }

    public int A1j(C36064r c36064r) {
        return 0;
    }

    public int A1k(C36064r c36064r) {
        return 0;
    }

    public int A1l(C36064r c36064r) {
        return 0;
    }

    public int A1m(C36064r c36064r) {
        return 0;
    }

    public int A1n(C36064r c36064r) {
        return 0;
    }

    public int A1o(C36064r c36064r) {
        return 0;
    }

    public Parcelable A1p() {
        return null;
    }

    public View A1q(int i2) {
        int A0W = A0W();
        for (int i3 = 0; i3 < A0W; i3++) {
            View child = A0t(i3);
            AbstractC36094u A0F = C4149ED.A0F(child);
            if (A0F != null) {
                int childCount = A0F.A0I();
                if (childCount == i2 && !A0F.A0h() && (this.A03.A0s.A07() || !A0F.A0c())) {
                    return child;
                }
            }
        }
        return null;
    }

    public View A1r(View view, int i2, C35994k c35994k, C36064r c36064r) {
        return null;
    }

    public void A1t(int i2) {
    }

    public void A1u(int i2, int i3, C36064r c36064r, InterfaceC35894a interfaceC35894a) {
    }

    public void A1v(int i2, InterfaceC35894a interfaceC35894a) {
    }

    public void A1w(Parcelable parcelable) {
    }

    public void A1x(AccessibilityEvent accessibilityEvent) {
        A0K(this.A03.A0r, this.A03.A0s, accessibilityEvent);
    }

    public void A1y(C35994k c35994k, C36064r c36064r) {
        Log.e(A07(129, 12, 19), A07(Opcodes.F2D, 67, 101));
    }

    public void A1z(C36064r c36064r) {
    }

    public void A20(C4149ED c4149ed, C35994k c35994k) {
    }

    public void A21(C4149ED c4149ed, C36064r c36064r, int i2) {
        Log.e(A07(129, 12, 19), A07(208, 68, 14));
    }

    public void A22(String str) {
        C4149ED c4149ed = this.A03;
        if (c4149ed != null) {
            c4149ed.A1q(str);
        }
    }

    public boolean A23() {
        return false;
    }

    public boolean A24() {
        return false;
    }

    public boolean A25() {
        return false;
    }

    public boolean A26() {
        return false;
    }
}
