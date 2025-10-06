package com.applovin.exoplayer2.p064m;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p063l.C1397e;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p063l.C1418z;
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.m.f */
/* loaded from: classes.dex */
public final class C1434f {

    /* renamed from: dB */
    public final List<byte[]> f5136dB;

    /* renamed from: dw */
    public final String f5137dw;

    /* renamed from: wo */
    public final int f5138wo;

    /* renamed from: av */
    public static C1434f m6187av(C1417y c1417y) throws C0891ai {
        try {
            c1417y.m6078fz(21);
            int m6098po = c1417y.m6098po() & 3;
            int m6098po2 = c1417y.m6098po();
            int m6080il = c1417y.m6080il();
            int i2 = 0;
            for (int i3 = 0; i3 < m6098po2; i3++) {
                c1417y.m6078fz(1);
                int m6099pp = c1417y.m6099pp();
                for (int i4 = 0; i4 < m6099pp; i4++) {
                    int m6099pp2 = c1417y.m6099pp();
                    i2 += m6099pp2 + 4;
                    c1417y.m6078fz(m6099pp2);
                }
            }
            c1417y.m6077fx(m6080il);
            byte[] bArr = new byte[i2];
            String str = null;
            int i5 = 0;
            for (int i6 = 0; i6 < m6098po2; i6++) {
                int m6098po3 = c1417y.m6098po() & 127;
                int m6099pp3 = c1417y.m6099pp();
                for (int i7 = 0; i7 < m6099pp3; i7++) {
                    int m6099pp4 = c1417y.m6099pp();
                    System.arraycopy(C1414v.abK, 0, bArr, i5, C1414v.abK.length);
                    int length = i5 + C1414v.abK.length;
                    System.arraycopy(c1417y.m6079hO(), c1417y.m6080il(), bArr, length, m6099pp4);
                    if (m6098po3 == 33 && i7 == 0) {
                        str = C1397e.m5942c(new C1418z(bArr, length, length + m6099pp4));
                    }
                    i5 = length + m6099pp4;
                    c1417y.m6078fz(m6099pp4);
                }
            }
            return new C1434f(i2 == 0 ? null : Collections.singletonList(bArr), m6098po + 1, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw C0891ai.m2645c("Error parsing HEVC config", e2);
        }
    }

    private C1434f(List<byte[]> list, int i2, String str) {
        this.f5136dB = list;
        this.f5138wo = i2;
        this.f5137dw = str;
    }
}
