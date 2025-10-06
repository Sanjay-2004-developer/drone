package com.applovin.exoplayer2.p064m.p065a;

import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.applovin.exoplayer2.p064m.p065a.C1425e;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* renamed from: com.applovin.exoplayer2.m.a.f */
/* loaded from: classes.dex */
final class C1426f {
    /* renamed from: fV */
    private static int m6153fV(int i2) {
        return (-(i2 & 1)) ^ (i2 >> 1);
    }

    /* renamed from: m */
    public static C1425e m6154m(byte[] bArr, int i2) {
        ArrayList<C1425e.a> arrayList;
        C1417y c1417y = new C1417y(bArr);
        try {
            arrayList = m6149aw(c1417y) ? m6150ax(c1417y) : m6151ay(c1417y);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return new C1425e(arrayList.get(0), i2);
        }
        if (size != 2) {
            return null;
        }
        return new C1425e(arrayList.get(0), arrayList.get(1), i2);
    }

    /* renamed from: aw */
    private static boolean m6149aw(C1417y c1417y) {
        c1417y.m6078fz(4);
        int m6107px = c1417y.m6107px();
        c1417y.m6077fx(0);
        return m6107px == 1886547818;
    }

    /* renamed from: ax */
    private static ArrayList<C1425e.a> m6150ax(C1417y c1417y) {
        int m6107px;
        c1417y.m6078fz(8);
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        while (m6080il < m6094pk && (m6107px = c1417y.m6107px() + m6080il) > m6080il && m6107px <= m6094pk) {
            int m6107px2 = c1417y.m6107px();
            if (m6107px2 == 2037673328 || m6107px2 == 1836279920) {
                c1417y.m6074fA(m6107px);
                return m6151ay(c1417y);
            }
            c1417y.m6077fx(m6107px);
            m6080il = m6107px;
        }
        return null;
    }

    /* renamed from: ay */
    private static ArrayList<C1425e.a> m6151ay(C1417y c1417y) {
        if (c1417y.m6098po() != 0) {
            return null;
        }
        c1417y.m6078fz(7);
        int m6107px = c1417y.m6107px();
        if (m6107px == 1684433976) {
            C1417y c1417y2 = new C1417y();
            Inflater inflater = new Inflater(true);
            try {
                if (!C1392ai.m5869a(c1417y, c1417y2, inflater)) {
                    return null;
                }
                inflater.end();
                c1417y = c1417y2;
            } finally {
                inflater.end();
            }
        } else if (m6107px != 1918990112) {
            return null;
        }
        return m6152az(c1417y);
    }

    /* renamed from: az */
    private static ArrayList<C1425e.a> m6152az(C1417y c1417y) {
        ArrayList<C1425e.a> arrayList = new ArrayList<>();
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        while (m6080il < m6094pk) {
            int m6107px = c1417y.m6107px() + m6080il;
            if (m6107px <= m6080il || m6107px > m6094pk) {
                return null;
            }
            if (c1417y.m6107px() == 1835365224) {
                C1425e.a m6148aA = m6148aA(c1417y);
                if (m6148aA == null) {
                    return null;
                }
                arrayList.add(m6148aA);
            }
            c1417y.m6077fx(m6107px);
            m6080il = m6107px;
        }
        return arrayList;
    }

    /* renamed from: aA */
    private static C1425e.a m6148aA(C1417y c1417y) {
        int m6107px = c1417y.m6107px();
        if (m6107px > 10000) {
            return null;
        }
        float[] fArr = new float[m6107px];
        for (int i2 = 0; i2 < m6107px; i2++) {
            fArr[i2] = c1417y.m6088pG();
        }
        int m6107px2 = c1417y.m6107px();
        if (m6107px2 > 32000) {
            return null;
        }
        double d2 = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(m6107px * 2.0d) / log);
        C1416x c1416x = new C1416x(c1417y.m6079hO());
        int i3 = 8;
        c1416x.m6056fx(c1417y.m6080il() * 8);
        float[] fArr2 = new float[m6107px2 * 5];
        int i4 = 5;
        int[] iArr = new int[5];
        int i5 = 0;
        int i6 = 0;
        while (i5 < m6107px2) {
            int i7 = 0;
            while (i7 < i4) {
                int m6153fV = iArr[i7] + m6153fV(c1416x.m6054bQ(ceil));
                if (m6153fV >= m6107px || m6153fV < 0) {
                    return null;
                }
                fArr2[i6] = fArr[m6153fV];
                iArr[i7] = m6153fV;
                i7++;
                i6++;
                i4 = 5;
            }
            i5++;
            i4 = 5;
        }
        c1416x.m6056fx((c1416x.m6060il() + 7) & (-8));
        int i8 = 32;
        int m6054bQ = c1416x.m6054bQ(32);
        C1425e.b[] bVarArr = new C1425e.b[m6054bQ];
        int i9 = 0;
        while (i9 < m6054bQ) {
            int m6054bQ2 = c1416x.m6054bQ(i3);
            int m6054bQ3 = c1416x.m6054bQ(i3);
            int m6054bQ4 = c1416x.m6054bQ(i8);
            if (m6054bQ4 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(m6107px2 * d2) / log);
            float[] fArr3 = new float[m6054bQ4 * 3];
            float[] fArr4 = new float[m6054bQ4 * 2];
            int i10 = 0;
            for (int i11 = 0; i11 < m6054bQ4; i11++) {
                i10 += m6153fV(c1416x.m6054bQ(ceil2));
                if (i10 < 0 || i10 >= m6107px2) {
                    return null;
                }
                int i12 = i11 * 3;
                int i13 = i10 * 5;
                fArr3[i12] = fArr2[i13];
                fArr3[i12 + 1] = fArr2[i13 + 1];
                fArr3[i12 + 2] = fArr2[i13 + 2];
                int i14 = i11 * 2;
                fArr4[i14] = fArr2[i13 + 3];
                fArr4[i14 + 1] = fArr2[i13 + 4];
            }
            bVarArr[i9] = new C1425e.b(m6054bQ2, fArr3, fArr4, m6054bQ3);
            i9++;
            i8 = 32;
            d2 = 2.0d;
            i3 = 8;
        }
        return new C1425e.a(bVarArr);
    }
}
