package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.1p */
/* loaded from: assets/audience_network.dex */
public final class C34211p {
    public static byte[] A00;
    public static String[] A01 = {"kdNZsDbIr2FjUgQ6", "G4tbE8YXKkBHtbRzjHgF1iVs8BhQX3ki", "rgsd1nh14jUfY0oEDkCzVbJlkUwrdBXO", "6d8i19T6TQ9xRiUYh6SOmARBfT83lkdi", "2FsjHYpAfMpiihTdUse", "xtyrzkpFCSmXtl0pVvZtRxgukiiALNOU", "PnjWz3Ubzat8tEiN6RTB47L4MZQANY1H", "IONaBzwOxfylvpW8Ch"};

    public static String A00(int i2, int i3, int i4) {
        byte[] copyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = copyOfRange.length;
            String[] strArr = A01;
            if (strArr[6].charAt(12) != strArr[5].charAt(12)) {
                break;
            }
            A01[2] = "wyIfRhN1EoOdsBbK5VRzuRP5Lc7uqmgb";
            if (i5 >= length) {
                return new String(copyOfRange);
            }
            byte b2 = (byte) ((copyOfRange[i5] - i4) - 100);
            if (A01[0].length() == 15) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[3] = "fUzr4JaNgjTtoWHz8k6HkVts9HpSP1Qi";
            strArr2[1] = "zuQx1GaumRIGoFj6MrcQJkCLkICnzrhi";
            copyOfRange[i5] = b2;
            i5++;
        }
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-88, -30, -18, -25, -26};
    }

    static {
        A01();
    }

    public static void A02(C5371YA c5371ya, AbstractC5510aS abstractC5510aS, boolean z, InterfaceC34191n interfaceC34191n) {
        if (!C4403IP.A1h(c5371ya)) {
            C37026Q c37026q = new C37026Q(c5371ya);
            C34051Z A06 = abstractC5510aS.A0v().A0D().A06();
            c37026q.A0d(new C4427In(abstractC5510aS.A11(), c5371ya.A09()));
            if (A06 == null) {
                interfaceC34191n.ACM(AdError.CACHE_ERROR);
                return;
            }
            if (A06.A0J()) {
                interfaceC34191n.ACN();
                if (A01[2].charAt(7) != '1') {
                    throw new RuntimeException();
                }
                A01[0] = "84TqyqDRqUmJCVM8";
                return;
            }
            C36986M c36986m = new C36986M(A06.A0E(), abstractC5510aS.A0R(), abstractC5510aS.A0O());
            c36986m.A04 = true;
            if (C4403IP.A1a(c5371ya)) {
                c36986m.A03 = A00(0, 5, 22);
            }
            switch (C34181m.A00[A06.A09().ordinal()]) {
                case 1:
                case 2:
                    c37026q.A0X(c36986m);
                    break;
            }
            c37026q.A0b(new C37006O(abstractC5510aS.A0z().A01(), -1, -1, abstractC5510aS.A0R(), abstractC5510aS.A0O()));
            c37026q.A0b(new C37006O(A06.A0D(), -1, -1, abstractC5510aS.A0R(), abstractC5510aS.A0O()));
            c37026q.A0W(new C5497aF(c5371ya, interfaceC34191n, c37026q, A06, z), new C36956J(abstractC5510aS.A0R(), abstractC5510aS.A0O()));
            return;
        }
        interfaceC34191n.ACN();
    }
}
