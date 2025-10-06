package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.4j, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public class C4j {
    public static String[] A02 = {"hO0SXlIn7n5HXEBLx", "jESNVpuYnHPlnh4DZ", "CDLwN7DwmtArlNd144q1QIOvLDqs4yZF", "JntNhgZ58kYFXbwiJ6hzeVdvPNGn00kF", "yTsWpbzmHeCmcQEDkb0QkT5J3TV6CkfD", "Lh9pded4Clz2", "gnDNjs3GBImfOnnM5uEQWokXBd1c", "C4tnEN178k9sL9bIxtVolUttiI5dEdE5"};
    public SparseArray<C04864i> A00 = new SparseArray<>();
    public int A01 = 0;

    private final long A00(long j2, long j3) {
        if (j2 == 0) {
            return j3;
        }
        long j4 = j2 / 4;
        String[] strArr = A02;
        if (strArr[3].charAt(9) != strArr[7].charAt(9)) {
            throw new RuntimeException();
        }
        A02[4] = "GTVZcsVJP0WVKaHbsMtSVk9gu6Gyk4Ss";
        return (j4 * 3) + (j3 / 4);
    }

    private C04864i A01(int i2) {
        C04864i c04864i = this.A00.get(i2);
        if (c04864i == null) {
            C04864i c04864i2 = new C04864i();
            this.A00.put(i2, c04864i2);
            return c04864i2;
        }
        return c04864i;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0007 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A02() {
        /*
            r2 = this;
            r1 = 0
        L1:
            android.util.SparseArray<com.facebook.ads.redexgen.X.4i> r0 = r2.A00
            int r0 = r0.size()
            if (r1 >= r0) goto L19
            android.util.SparseArray<com.facebook.ads.redexgen.X.4i> r0 = r2.A00
            java.lang.Object r0 = r0.valueAt(r1)
            com.facebook.ads.redexgen.X.4i r0 = (com.facebook.ads.redexgen.X.C04864i) r0
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r0.A03
            r0.clear()
            int r1 = r1 + 1
            goto L1
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.C4j.A02():void");
    }

    public final AbstractC04974u A03(int i2) {
        C04864i c04864i = this.A00.get(i2);
        if (c04864i != null && !c04864i.A03.isEmpty()) {
            ArrayList<AbstractC04974u> arrayList = c04864i.A03;
            if (A02[4].charAt(1) != 'T') {
                throw new RuntimeException();
            }
            A02[6] = "6zOEmNGiTAHU1v9SGa3";
            return arrayList.remove(arrayList.size() - 1);
        }
        return null;
    }

    public final void A04() {
        this.A01--;
    }

    public final void A05(int i2, long j2) {
        C04864i A01 = A01(i2);
        A01.A01 = A00(A01.A01, j2);
    }

    public final void A06(int i2, long j2) {
        C04864i A01 = A01(i2);
        A01.A02 = A00(A01.A02, j2);
    }

    public final void A07(C4Q c4q) {
        this.A01++;
    }

    public final void A08(C4Q c4q, C4Q c4q2, boolean z) {
        if (c4q != null) {
            A04();
        }
        if (!z && this.A01 == 0) {
            A02();
        }
        if (c4q2 != null) {
            A07(c4q2);
        }
    }

    public final void A09(AbstractC04974u abstractC04974u) {
        int A0H = abstractC04974u.A0H();
        ArrayList<AbstractC04974u> arrayList = A01(A0H).A03;
        int i2 = this.A00.get(A0H).A00;
        int viewType = arrayList.size();
        if (i2 <= viewType) {
            return;
        }
        abstractC04974u.A0Q();
        String[] strArr = A02;
        String str = strArr[3];
        String str2 = strArr[7];
        int charAt = str.charAt(9);
        int viewType2 = str2.charAt(9);
        if (charAt != viewType2) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[1] = "TnDeXYrDbfmyODeGX";
        strArr2[5] = "ziritv0xfrad";
        arrayList.add(abstractC04974u);
    }

    public final boolean A0A(int i2, long j2, long j3) {
        long j4 = A01(i2).A01;
        return j4 == 0 || j2 + j4 < j3;
    }

    public final boolean A0B(int i2, long j2, long j3) {
        long j4 = A01(i2).A02;
        return j4 == 0 || j2 + j4 < j3;
    }
}
