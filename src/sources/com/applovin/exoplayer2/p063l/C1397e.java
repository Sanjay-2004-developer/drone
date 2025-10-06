package com.applovin.exoplayer2.p063l;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.l.e */
/* loaded from: classes.dex */
public final class C1397e {
    private static final byte[] abK = {0, 0, 0, 1};
    private static final String[] abL = {"", "A", "B", "C"};

    /* renamed from: H */
    public static Pair<Integer, Integer> m5940H(byte[] bArr) {
        C1417y c1417y = new C1417y(bArr);
        c1417y.m6077fx(9);
        int m6098po = c1417y.m6098po();
        c1417y.m6077fx(20);
        return Pair.create(Integer.valueOf(c1417y.m6085pD()), Integer.valueOf(m6098po));
    }

    /* renamed from: as */
    public static List<byte[]> m5941as(boolean z) {
        return Collections.singletonList(z ? new byte[]{1} : new byte[]{0});
    }

    /* renamed from: m */
    public static boolean m5944m(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }

    /* renamed from: i */
    public static String m5943i(int i2, int i3, int i4) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    /* renamed from: c */
    public static String m5942c(C1418z c1418z) {
        c1418z.m6115bR(24);
        int m6114bQ = c1418z.m6114bQ(2);
        boolean m6117ik = c1418z.m6117ik();
        int m6114bQ2 = c1418z.m6114bQ(5);
        int i2 = 0;
        for (int i3 = 0; i3 < 32; i3++) {
            if (c1418z.m6117ik()) {
                i2 |= 1 << i3;
            }
        }
        int i4 = 6;
        int[] iArr = new int[6];
        for (int i5 = 0; i5 < 6; i5++) {
            iArr[i5] = c1418z.m6114bQ(8);
        }
        int m6114bQ3 = c1418z.m6114bQ(8);
        Object[] objArr = new Object[5];
        objArr[0] = abL[m6114bQ];
        objArr[1] = Integer.valueOf(m6114bQ2);
        objArr[2] = Integer.valueOf(i2);
        objArr[3] = Character.valueOf(m6117ik ? 'H' : 'L');
        objArr[4] = Integer.valueOf(m6114bQ3);
        StringBuilder sb = new StringBuilder(C1392ai.m5859a("hvc1.%s%d.%X.%c%d", objArr));
        while (i4 > 0 && iArr[i4 - 1] == 0) {
            i4--;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i6])));
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static byte[] m5945m(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = abK;
        byte[] bArr3 = new byte[bArr2.length + i3];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i2, bArr3, bArr2.length, i3);
        return bArr3;
    }
}
