package com.facebook.ads.redexgen.p284X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* renamed from: com.facebook.ads.redexgen.X.4D */
/* loaded from: assets/audience_network.dex */
public final class RunnableC35674D implements Runnable {
    public static Comparator<C35664C> A04;
    public static byte[] A05;
    public static String[] A06 = {"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
    public static final ThreadLocal<RunnableC35674D> A07;
    public long A00;
    public long A01;
    public ArrayList<C4149ED> A02 = new ArrayList<>();
    public ArrayList<C35664C> A03 = new ArrayList<>();

    public static String A01(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] - i4) - 8);
        }
        return new String(copyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{97, 101, 47, 93, 116, -126, -125, 116, 115, 47, 95, -127, 116, 117, 116, -125, 114, 119, 92, 96, 42, 90, 124, 111, 112, 111, 126, 109, 114};
    }

    static {
        A03();
        A07 = new ThreadLocal<>();
        A04 = new Comparator<C35664C>() { // from class: com.facebook.ads.redexgen.X.4B
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.Comparator
            /* renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final int compare(C35664C c35664c, C35664C c35664c2) {
                if ((c35664c.A03 == null) != (c35664c2.A03 == null)) {
                    return c35664c.A03 == null ? 1 : -1;
                }
                if (c35664c.A04 != c35664c2.A04) {
                    return c35664c.A04 ? -1 : 1;
                }
                int i2 = c35664c2.A02 - c35664c.A02;
                if (i2 != 0) {
                    return i2;
                }
                int i3 = c35664c.A00;
                int deltaViewVelocity = c35664c2.A00;
                int i4 = i3 - deltaViewVelocity;
                if (i4 != 0) {
                    return i4;
                }
                return 0;
            }
        };
    }

    private AbstractC36094u A00(C4149ED c4149ed, int i2, long j2) {
        if (A08(c4149ed, i2)) {
            return null;
        }
        C35994k c35994k = c4149ed.A0r;
        try {
            c4149ed.A1L();
            AbstractC36094u A0I = c35994k.A0I(i2, false, j2);
            if (A0I != null) {
                if (A0I.A0a() && !A0I.A0b()) {
                    c35994k.A0X(A0I.A0H);
                } else {
                    c35994k.A0d(A0I, false);
                }
            }
            return A0I;
        } finally {
            c4149ed.A1r(false);
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:22:0x0078 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A02() {
        /*
            r10 = this;
            java.util.ArrayList<com.facebook.ads.redexgen.X.ED> r0 = r10.A02
            int r9 = r0.size()
            r4 = 0
            r3 = 0
        L8:
            r2 = 0
            if (r3 >= r9) goto L26
            java.util.ArrayList<com.facebook.ads.redexgen.X.ED> r0 = r10.A02
            java.lang.Object r1 = r0.get(r3)
            com.facebook.ads.redexgen.X.ED r1 = (com.facebook.ads.redexgen.p284X.C4149ED) r1
            int r0 = r1.getWindowVisibility()
            if (r0 != 0) goto L23
            com.facebook.ads.redexgen.X.ZD r0 = r1.A02
            r0.A04(r1, r2)
            com.facebook.ads.redexgen.X.ZD r0 = r1.A02
            int r0 = r0.A00
            int r4 = r4 + r0
        L23:
            int r3 = r3 + 1
            goto L8
        L26:
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r0 = r10.A03
            r0.ensureCapacity(r4)
            r8 = 0
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.RunnableC35674D.A06
            r0 = 3
            r1 = r2[r0]
            r0 = 7
            r0 = r2[r0]
            int r1 = r1.length()
            int r0 = r0.length()
            if (r1 == r0) goto L44
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L44:
            java.lang.String[] r2 = com.facebook.ads.redexgen.p284X.RunnableC35674D.A06
            java.lang.String r1 = "OH"
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "7S"
            r0 = 7
            r2[r0] = r1
            r7 = 0
        L51:
            if (r7 >= r9) goto Lb3
            java.util.ArrayList<com.facebook.ads.redexgen.X.ED> r0 = r10.A02
            java.lang.Object r6 = r0.get(r7)
            com.facebook.ads.redexgen.X.ED r6 = (com.facebook.ads.redexgen.p284X.C4149ED) r6
            int r0 = r6.getWindowVisibility()
            if (r0 == 0) goto L64
        L61:
            int r7 = r7 + 1
            goto L51
        L64:
            com.facebook.ads.redexgen.X.ZD r5 = r6.A02
            int r0 = r5.A01
            int r4 = java.lang.Math.abs(r0)
            int r0 = r5.A02
            int r0 = java.lang.Math.abs(r0)
            int r4 = r4 + r0
            r3 = 0
        L74:
            int r0 = r5.A00
            int r0 = r0 * 2
            if (r3 >= r0) goto L61
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r0 = r10.A03
            int r0 = r0.size()
            if (r8 < r0) goto Laa
            com.facebook.ads.redexgen.X.4C r0 = new com.facebook.ads.redexgen.X.4C
            r0.<init>()
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r1 = r10.A03
            r1.add(r0)
        L8c:
            int[] r2 = r5.A03
            int r1 = r3 + 1
            r2 = r2[r1]
            if (r2 > r4) goto La8
            r1 = 1
        L95:
            r0.A04 = r1
            r0.A02 = r4
            r0.A00 = r2
            r0.A03 = r6
            int[] r1 = r5.A03
            r1 = r1[r3]
            r0.A01 = r1
            int r8 = r8 + 1
            int r3 = r3 + 2
            goto L74
        La8:
            r1 = 0
            goto L95
        Laa:
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r0 = r10.A03
            java.lang.Object r0 = r0.get(r8)
            com.facebook.ads.redexgen.X.4C r0 = (com.facebook.ads.redexgen.p284X.C35664C) r0
            goto L8c
        Lb3:
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r1 = r10.A03
            java.util.Comparator<com.facebook.ads.redexgen.X.4C> r0 = com.facebook.ads.redexgen.p284X.RunnableC35674D.A04
            java.util.Collections.sort(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.RunnableC35674D.A02():void");
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0007 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A04(long r4) {
        /*
            r3 = this;
            r2 = 0
        L1:
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r0 = r3.A03
            int r0 = r0.size()
            if (r2 >= r0) goto L15
            java.util.ArrayList<com.facebook.ads.redexgen.X.4C> r0 = r3.A03
            java.lang.Object r1 = r0.get(r2)
            com.facebook.ads.redexgen.X.4C r1 = (com.facebook.ads.redexgen.p284X.C35664C) r1
            com.facebook.ads.redexgen.X.ED r0 = r1.A03
            if (r0 != 0) goto L16
        L15:
            return
        L16:
            r3.A06(r1, r4)
            r1.A00()
            int r2 = r2 + 1
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.RunnableC35674D.A04(long):void");
    }

    private final void A05(long j2) {
        A02();
        A04(j2);
    }

    private void A06(C35664C c35664c, long j2) {
        AbstractC36094u A00 = A00(c35664c.A03, c35664c.A01, c35664c.A04 ? Long.MAX_VALUE : j2);
        if (A00 != null && A00.A09 != null && A00.A0a() && !A00.A0b()) {
            A07(A00.A09.get(), j2);
        }
    }

    private void A07(C4149ED c4149ed, long j2) {
        if (c4149ed == null) {
            return;
        }
        if (c4149ed.A0C) {
            C355440 c355440 = c4149ed.A01;
            if (A06[5].length() != 17) {
                A06[6] = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW";
                if (c355440.A06() != 0) {
                    c4149ed.A1O();
                }
            }
            throw new RuntimeException();
        }
        C5435ZD c5435zd = c4149ed.A02;
        c5435zd.A04(c4149ed, true);
        if (c5435zd.A00 != 0) {
            try {
                C34722e.A01(A01(0, 18, 7));
                c4149ed.A0s.A05(c4149ed.A04);
                int i2 = 0;
                while (true) {
                    int i3 = c5435zd.A00 * 2;
                    int i4 = A06[6].charAt(8);
                    if (i4 == 73) {
                        break;
                    }
                    String[] strArr = A06;
                    strArr[3] = "nG";
                    strArr[7] = "TD";
                    if (i2 < i3) {
                        A00(c4149ed, c5435zd.A03[i2], j2);
                        i2 += 2;
                    } else {
                        return;
                    }
                }
                throw new RuntimeException();
            } finally {
                C34722e.A00();
            }
        }
    }

    public static boolean A08(C4149ED c4149ed, int i2) {
        int A062 = c4149ed.A01.A06();
        for (int i3 = 0; i3 < A062; i3++) {
            AbstractC36094u A0F = C4149ED.A0F(c4149ed.A01.A0A(i3));
            int childCount = A0F.A03;
            if (childCount == i2 && !A0F.A0b()) {
                return true;
            }
        }
        return false;
    }

    public final void A09(C4149ED c4149ed) {
        this.A02.add(c4149ed);
    }

    public final void A0A(C4149ED c4149ed) {
        this.A02.remove(c4149ed);
    }

    public final void A0B(C4149ED c4149ed, int i2, int i3) {
        if (c4149ed.isAttachedToWindow() && this.A01 == 0) {
            this.A01 = c4149ed.getNanoTime();
            c4149ed.post(this);
        }
        c4149ed.A02.A03(i2, i3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C34722e.A01(A01(18, 11, 2));
            if (this.A02.isEmpty()) {
                return;
            }
            int size = this.A02.size();
            long j2 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C4149ED c4149ed = this.A02.get(i2);
                if (c4149ed.getWindowVisibility() == 0) {
                    j2 = Math.max(c4149ed.getDrawingTime(), j2);
                }
            }
            if (j2 == 0) {
                this.A01 = 0L;
                if (A06[5].length() == 17) {
                    throw new RuntimeException();
                }
                A06[5] = "H4nD1dOrFb1";
                C34722e.A00();
                return;
            }
            A05(TimeUnit.MILLISECONDS.toNanos(j2) + this.A00);
        } finally {
            this.A01 = 0L;
            C34722e.A00();
        }
    }
}
