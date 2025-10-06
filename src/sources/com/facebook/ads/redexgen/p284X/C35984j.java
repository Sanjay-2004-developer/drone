package com.facebook.ads.redexgen.p284X;

import android.util.SparseArray;
import java.util.ArrayList;

/* renamed from: com.facebook.ads.redexgen.X.4j */
/* loaded from: assets/audience_network.dex */
public class C35984j {
    public static String[] A02 = {"hO0SXlIn7n5HXEBLx", "jESNVpuYnHPlnh4DZ", "CDLwN7DwmtArlNd144q1QIOvLDqs4yZF", "JntNhgZ58kYFXbwiJ6hzeVdvPNGn00kF", "yTsWpbzmHeCmcQEDkb0QkT5J3TV6CkfD", "Lh9pded4Clz2", "gnDNjs3GBImfOnnM5uEQWokXBd1c", "C4tnEN178k9sL9bIxtVolUttiI5dEdE5"};
    public SparseArray<C35974i> A00 = new SparseArray<>();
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

    private C35974i A01(int i2) {
        C35974i c35974i = this.A00.get(i2);
        if (c35974i == null) {
            C35974i c35974i2 = new C35974i();
            this.A00.put(i2, c35974i2);
            return c35974i2;
        }
        return c35974i;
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
            com.facebook.ads.redexgen.X.4i r0 = (com.facebook.ads.redexgen.p284X.C35974i) r0
            java.util.ArrayList<com.facebook.ads.redexgen.X.4u> r0 = r0.A03
            r0.clear()
            int r1 = r1 + 1
            goto L1
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C35984j.A02():void");
    }

    public final AbstractC36094u A03(int i2) {
        C35974i c35974i = this.A00.get(i2);
        if (c35974i != null && !c35974i.A03.isEmpty()) {
            ArrayList<AbstractC36094u> arrayList = c35974i.A03;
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
        C35974i A01 = A01(i2);
        A01.A01 = A00(A01.A01, j2);
    }

    public final void A06(int i2, long j2) {
        C35974i A01 = A01(i2);
        A01.A02 = A00(A01.A02, j2);
    }

    public final void A07(AbstractC35794Q abstractC35794Q) {
        this.A01++;
    }

    public final void A08(AbstractC35794Q abstractC35794Q, AbstractC35794Q abstractC35794Q2, boolean z) {
        if (abstractC35794Q != null) {
            A04();
        }
        if (!z && this.A01 == 0) {
            A02();
        }
        if (abstractC35794Q2 != null) {
            A07(abstractC35794Q2);
        }
    }

    public final void A09(AbstractC36094u abstractC36094u) {
        int A0H = abstractC36094u.A0H();
        ArrayList<AbstractC36094u> arrayList = A01(A0H).A03;
        int i2 = this.A00.get(A0H).A00;
        int viewType = arrayList.size();
        if (i2 <= viewType) {
            return;
        }
        abstractC36094u.A0Q();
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
        arrayList.add(abstractC36094u);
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
