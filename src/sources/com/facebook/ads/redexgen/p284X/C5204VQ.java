package com.facebook.ads.redexgen.p284X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.VQ */
/* loaded from: assets/audience_network.dex */
public final class C5204VQ implements InterfaceC4228FW {
    public static byte[] A04;
    public final int A00;
    public final List<C5205VR> A01;
    public final long[] A02;
    public final long[] A03;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < copyOfRange.length; i5++) {
            copyOfRange[i5] = (byte) ((copyOfRange[i5] ^ i4) ^ 44);
        }
        return new String(copyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{19};
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x0014 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C5204VQ(java.util.List<com.facebook.ads.redexgen.p284X.C5205VR> r8) {
        /*
            r7 = this;
            r7.<init>()
            r7.A01 = r8
            int r0 = r8.size()
            r7.A00 = r0
            int r0 = r0 * 2
            long[] r0 = new long[r0]
            r7.A02 = r0
            r6 = 0
        L12:
            int r0 = r7.A00
            if (r6 >= r0) goto L2f
            java.lang.Object r5 = r8.get(r6)
            com.facebook.ads.redexgen.X.VR r5 = (com.facebook.ads.redexgen.p284X.C5205VR) r5
            int r4 = r6 * 2
            long[] r2 = r7.A02
            long r0 = r5.A01
            r2[r4] = r0
            long[] r3 = r7.A02
            int r2 = r4 + 1
            long r0 = r5.A00
            r3[r2] = r0
            int r6 = r6 + 1
            goto L12
        L2f:
            long[] r1 = r7.A02
            int r0 = r1.length
            long[] r0 = java.util.Arrays.copyOf(r1, r0)
            r7.A03 = r0
            java.util.Arrays.sort(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.p284X.C5204VQ.<init>(java.util.List):void");
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final List<C4227FV> A6T(long j2) {
        ArrayList arrayList = null;
        C5205VR c5205vr = null;
        SpannableStringBuilder normalCueTextBuilder = null;
        for (int i2 = 0; i2 < this.A00; i2++) {
            long[] jArr = this.A02;
            if (jArr[i2 * 2] <= j2 && j2 < jArr[(i2 * 2) + 1]) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                C5205VR c5205vr2 = this.A01.get(i2);
                if (c5205vr2.A00()) {
                    if (c5205vr == null) {
                        c5205vr = c5205vr2;
                    } else {
                        String A00 = A00(0, 1, 53);
                        if (normalCueTextBuilder == null) {
                            normalCueTextBuilder = new SpannableStringBuilder();
                            normalCueTextBuilder.append(c5205vr.A0C).append((CharSequence) A00).append(c5205vr2.A0C);
                        } else {
                            normalCueTextBuilder.append((CharSequence) A00).append(c5205vr2.A0C);
                        }
                    }
                } else {
                    arrayList.add(c5205vr2);
                }
            }
        }
        if (normalCueTextBuilder != null) {
            arrayList.add(new C5205VR(normalCueTextBuilder));
        } else if (c5205vr != null) {
            arrayList.add(c5205vr);
        }
        if (arrayList != null) {
            return arrayList;
        }
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final long A6t(int i2) {
        boolean z = true;
        C4336HI.A03(i2 >= 0);
        if (i2 >= this.A03.length) {
            z = false;
        }
        C4336HI.A03(z);
        return this.A03[i2];
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A6u() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4228FW
    public final int A7L(long j2) {
        int A0A = C4377Hx.A0A(this.A03, j2, false, false);
        int index = this.A03.length;
        if (A0A < index) {
            return A0A;
        }
        return -1;
    }
}
