package com.facebook.ads.redexgen.p284X;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.EE */
/* loaded from: assets/audience_network.dex */
public final class C4150EE extends AbstractC5419Yw {
    public static String[] A02 = {"C44Ajl3kvJruV1G0pt7gVRuztfjSJyFq", "J5x5lFquh7whloqA7FngbvBzLsCb", "NWBvU5bW0Pue", "3", "BTAVkHunqM91yRRN2KcoYuZCergWfboL", "2NY5ANPTvwBPWrnTgdotgLNYCmp8", "bg7eF9CjngMlwdFplTojabi", "lLeEucKPPYu6Z0yxrpg2o1MG4v3W39r2"};
    public AbstractC35754M A00;
    public AbstractC35754M A01;

    private int A00(AbstractC35914c abstractC35914c, View view, AbstractC35754M abstractC35754M) {
        int containerCenter;
        int A0F = abstractC35754M.A0F(view) + (abstractC35754M.A0D(view) / 2);
        if (abstractC35914c.A1X()) {
            int A0A = abstractC35754M.A0A();
            int childCenter = abstractC35754M.A0B();
            containerCenter = A0A + (childCenter / 2);
        } else {
            int childCenter2 = abstractC35754M.A06();
            containerCenter = childCenter2 / 2;
        }
        return A0F - containerCenter;
    }

    private View A01(AbstractC35914c abstractC35914c, AbstractC35754M abstractC35754M) {
        int childCenter;
        int A0W = abstractC35914c.A0W();
        if (A0W == 0) {
            return null;
        }
        View view = null;
        if (abstractC35914c.A1X()) {
            int A0A = abstractC35754M.A0A();
            int A0B = abstractC35754M.A0B();
            if (A02[3].length() != 1) {
                throw new RuntimeException();
            }
            A02[4] = "QSrTWOl4jyYASaYHeqwJw7nAVlZS9nVf";
            int childCount = A0B / 2;
            childCenter = A0A + childCount;
        } else {
            int childCount2 = abstractC35754M.A06();
            childCenter = childCount2 / 2;
        }
        int i2 = Integer.MAX_VALUE;
        for (int absClosest = 0; absClosest < A0W; absClosest++) {
            View A0t = abstractC35914c.A0t(absClosest);
            int A0F = abstractC35754M.A0F(A0t);
            int childCount3 = abstractC35754M.A0D(A0t);
            int childCount4 = Math.abs((A0F + (childCount3 / 2)) - childCenter);
            if (childCount4 < i2) {
                i2 = childCount4;
                view = A0t;
            }
        }
        return view;
    }

    private View A02(AbstractC35914c abstractC35914c, AbstractC35754M abstractC35754M) {
        int A0W = abstractC35914c.A0W();
        if (A0W == 0) {
            return null;
        }
        View closestChild = null;
        int childStart = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < A0W; i2++) {
            View A0t = abstractC35914c.A0t(i2);
            int childCount = abstractC35754M.A0F(A0t);
            if (childCount < childStart) {
                childStart = childCount;
                if (A02[3].length() != 1) {
                    throw new RuntimeException();
                }
                A02[3] = "0";
                closestChild = A0t;
            }
        }
        return closestChild;
    }

    private AbstractC35754M A03(AbstractC35914c abstractC35914c) {
        AbstractC35754M abstractC35754M = this.A00;
        if (abstractC35754M == null || abstractC35754M.A02 != abstractC35914c) {
            this.A00 = AbstractC35754M.A00(abstractC35914c);
        }
        return this.A00;
    }

    private AbstractC35754M A04(AbstractC35914c abstractC35914c) {
        AbstractC35754M abstractC35754M = this.A01;
        if (abstractC35754M == null || abstractC35754M.A02 != abstractC35914c) {
            this.A01 = AbstractC35754M.A01(abstractC35914c);
        }
        return this.A01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        if (r4 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r4.x < 0.0f) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
    
        if (r4.y >= 0.0f) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
    
        if (r4 != null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.ads.redexgen.p284X.AbstractC5419Yw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A0C(com.facebook.ads.redexgen.p284X.AbstractC35914c r10, int r11, int r12) {
        /*
            r9 = this;
            int r8 = r10.A0Z()
            r4 = -1
            if (r8 != 0) goto L8
            return r4
        L8:
            r1 = 0
            boolean r0 = r10.A25()
            if (r0 == 0) goto L1a
            com.facebook.ads.redexgen.X.4M r0 = r9.A04(r10)
            android.view.View r1 = r9.A02(r10, r0)
        L17:
            if (r1 != 0) goto L42
            return r4
        L1a:
            boolean r0 = r10.A24()
            if (r0 == 0) goto L17
            com.facebook.ads.redexgen.X.4M r3 = r9.A03(r10)
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C4150EE.A02
            r0 = 3
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 1
            if (r1 == r0) goto L36
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L36:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4150EE.A02
            java.lang.String r1 = "gb7KateBwDTMhlVKT6fWGE4qrSBelOuo"
            r0 = 4
            r2[r0] = r1
            android.view.View r1 = r9.A02(r10, r3)
            goto L17
        L42:
            int r3 = r10.A0p(r1)
            if (r3 != r4) goto L49
            return r4
        L49:
            boolean r0 = r10.A24()
            r7 = 0
            if (r0 == 0) goto La1
            if (r11 <= 0) goto L9f
            r6 = 1
        L53:
            r5 = 0
            boolean r0 = r10 instanceof com.facebook.ads.redexgen.p284X.InterfaceC36034o
            if (r0 == 0) goto L89
            com.facebook.ads.redexgen.X.4o r10 = (com.facebook.ads.redexgen.p284X.InterfaceC36034o) r10
            int r0 = r8 + (-1)
            android.graphics.PointF r4 = r10.A4L(r0)
            java.lang.String[] r1 = com.facebook.ads.redexgen.p284X.C4150EE.A02
            r0 = 3
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 1
            if (r1 == r0) goto L95
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4150EE.A02
            java.lang.String r1 = "yuw4mNpzW34AqVSRehlxNeo"
            r0 = 6
            r2[r0] = r1
            java.lang.String r1 = "wkUUhZpWZ02e"
            r0 = 2
            r2[r0] = r1
            if (r4 == 0) goto L89
        L7a:
            float r0 = r4.x
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L87
            float r0 = r4.y
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L88
        L87:
            r7 = 1
        L88:
            r5 = r7
        L89:
            if (r5 == 0) goto L90
            if (r6 == 0) goto L8f
            int r3 = r3 + (-1)
        L8f:
            return r3
        L90:
            if (r6 == 0) goto L8f
            int r3 = r3 + 1
            goto L8f
        L95:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.C4150EE.A02
            java.lang.String r1 = "mSLQWLSJnMsLfeZB8hd0gvJZQvTgwPgU"
            r0 = 0
            r2[r0] = r1
            if (r4 == 0) goto L89
            goto L7a
        L9f:
            r6 = 0
            goto L53
        La1:
            if (r12 <= 0) goto La5
            r6 = 1
            goto L53
        La5:
            r6 = 0
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C4150EE.A0C(com.facebook.ads.redexgen.X.4c, int, int):int");
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5419Yw
    public final View A0D(AbstractC35914c abstractC35914c) {
        if (abstractC35914c.A25()) {
            return A01(abstractC35914c, A04(abstractC35914c));
        }
        if (abstractC35914c.A24()) {
            return A01(abstractC35914c, A03(abstractC35914c));
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5419Yw
    public final C5433ZB A0E(AbstractC35914c abstractC35914c) {
        if (!(abstractC35914c instanceof InterfaceC36034o)) {
            return null;
        }
        return new C4151EF(this, super.A00.getContext());
    }

    @Override // com.facebook.ads.redexgen.p284X.AbstractC5419Yw
    public final int[] A0H(AbstractC35914c abstractC35914c, View view) {
        int[] iArr = new int[2];
        if (abstractC35914c.A24()) {
            iArr[0] = A00(abstractC35914c, view, A03(abstractC35914c));
        } else {
            iArr[0] = 0;
        }
        boolean A25 = abstractC35914c.A25();
        String[] strArr = A02;
        if (strArr[1].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        A02[0] = "E62MX6H1I4NpqQbgkpQnwXfK7jhgOp7C";
        if (A25) {
            iArr[1] = A00(abstractC35914c, view, A04(abstractC35914c));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }
}
