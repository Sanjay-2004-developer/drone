package com.applovin.exoplayer2.p064m;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p063l.C1397e;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.m.a */
/* loaded from: classes.dex */
public final class C1420a {
    public final float acy;

    /* renamed from: dB */
    public final List<byte[]> f5119dB;

    /* renamed from: dE */
    public final int f5120dE;

    /* renamed from: dw */
    public final String f5121dw;
    public final int height;

    /* renamed from: wo */
    public final int f5122wo;

    /* renamed from: as */
    public static C1420a m6130as(C1417y c1417y) throws C0891ai {
        String str;
        int i2;
        int i3;
        float f2;
        try {
            c1417y.m6078fz(4);
            int m6098po = (c1417y.m6098po() & 3) + 1;
            if (m6098po == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int m6098po2 = c1417y.m6098po() & 31;
            for (int i4 = 0; i4 < m6098po2; i4++) {
                arrayList.add(m6131at(c1417y));
            }
            int m6098po3 = c1417y.m6098po();
            for (int i5 = 0; i5 < m6098po3; i5++) {
                arrayList.add(m6131at(c1417y));
            }
            if (m6098po2 > 0) {
                C1414v.b m6035n = C1414v.m6035n((byte[]) arrayList.get(0), m6098po, ((byte[]) arrayList.get(0)).length);
                int i6 = m6035n.f5101dE;
                int i7 = m6035n.height;
                float f3 = m6035n.acy;
                str = C1397e.m5943i(m6035n.acv, m6035n.acw, m6035n.acx);
                i2 = i6;
                i3 = i7;
                f2 = f3;
            } else {
                str = null;
                i2 = -1;
                i3 = -1;
                f2 = 1.0f;
            }
            return new C1420a(arrayList, m6098po, i2, i3, f2, str);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw C0891ai.m2645c("Error parsing AVC config", e2);
        }
    }

    private C1420a(List<byte[]> list, int i2, int i3, int i4, float f2, String str) {
        this.f5119dB = list;
        this.f5122wo = i2;
        this.f5120dE = i3;
        this.height = i4;
        this.acy = f2;
        this.f5121dw = str;
    }

    /* renamed from: at */
    private static byte[] m6131at(C1417y c1417y) {
        int m6099pp = c1417y.m6099pp();
        int m6080il = c1417y.m6080il();
        c1417y.m6078fz(m6099pp);
        return C1397e.m5945m(c1417y.m6079hO(), m6080il, m6099pp);
    }
}
