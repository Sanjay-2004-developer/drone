package com.facebook.ads.redexgen.p284X;

import android.util.SparseArray;

/* renamed from: com.facebook.ads.redexgen.X.W7 */
/* loaded from: assets/audience_network.dex */
public class C5244W7 implements InterfaceC4068Co {
    public static String[] A02 = {"KDcVXuz53RpoF9UEOZ96l2VZuhVX9ip0", "CKRJ1Pqx0SMvAzHTc14bPVY1Im6KLWKe", "CZRg2SIX1VWZgfyXTOdEl1", "FcRR7mDk42dnDG0ym1pZJ2", "QPo", "3iSkzhZlTwG2jcdx249ci8whKDsXKTKF", "nuc6nRuUqT3GqwIih", "HhkYvD09GQfRAuSaGWngxJEfFHmtitdD"};
    public final C4360Hg A00 = new C4360Hg(new byte[4]);
    public final /* synthetic */ C5242W5 A01;

    public C5244W7(C5242W5 c5242w5) {
        this.A01 = c5242w5;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4068Co
    public final void A4O(C4361Hh c4361Hh) {
        int i2;
        SparseArray sparseArray;
        SparseArray sparseArray2;
        int tableId = c4361Hh.A0E();
        if (tableId != 0) {
            return;
        }
        c4361Hh.A0Z(7);
        int A04 = c4361Hh.A04() / 4;
        for (int programNumber = 0; programNumber < A04; programNumber++) {
            c4361Hh.A0a(this.A00, 4);
            int A042 = this.A00.A04(16);
            this.A00.A08(3);
            if (A042 == 0) {
                this.A00.A08(13);
            } else {
                int i3 = this.A00.A04(13);
                sparseArray2 = this.A01.A06;
                sparseArray2.put(i3, new C5247WA(new C5243W6(this.A01, i3)));
                C5242W5.A01(this.A01);
            }
        }
        i2 = this.A01.A05;
        int programCount = A02[4].length();
        if (programCount == 11) {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[3] = "4awIAPS5zJKVkKN48BLjJX";
        strArr[2] = "yyhTqQNSKamLuuIUjTGErW";
        if (i2 != 2) {
            sparseArray = this.A01.A06;
            sparseArray.remove(0);
        }
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4068Co
    public final void A8g(C4373Ht c4373Ht, InterfaceC4005Bc interfaceC4005Bc, C4073Cu c4073Cu) {
    }
}
