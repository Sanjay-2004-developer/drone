package com.applovin.exoplayer2.p061j;

import android.util.Pair;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0902at;
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p048h.C1258ac;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1413u;

/* renamed from: com.applovin.exoplayer2.j.f */
/* loaded from: classes.dex */
public abstract class AbstractC1347f extends AbstractC1351j {

    /* renamed from: UU */
    private a f4865UU;

    /* renamed from: a */
    protected abstract Pair<C0902at[], InterfaceC1345d[]> mo5561a(a aVar, int[][][] iArr, int[] iArr2, InterfaceC1277p.a aVar2, AbstractC0935ba abstractC0935ba) throws C1446p;

    /* renamed from: com.applovin.exoplayer2.j.f$a */
    public static final class a {

        /* renamed from: UV */
        private final int f4866UV;

        /* renamed from: UW */
        private final String[] f4867UW;

        /* renamed from: UX */
        private final int[] f4868UX;

        /* renamed from: UY */
        private final C1259ad[] f4869UY;

        /* renamed from: UZ */
        private final int[] f4870UZ;

        /* renamed from: Va */
        private final int[][][] f4871Va;

        /* renamed from: Vb */
        private final C1259ad f4872Vb;

        a(String[] strArr, int[] iArr, C1259ad[] c1259adArr, int[] iArr2, int[][][] iArr3, C1259ad c1259ad) {
            this.f4867UW = strArr;
            this.f4868UX = iArr;
            this.f4869UY = c1259adArr;
            this.f4871Va = iArr3;
            this.f4870UZ = iArr2;
            this.f4872Vb = c1259ad;
            this.f4866UV = iArr.length;
        }

        /* renamed from: np */
        public int m5626np() {
            return this.f4866UV;
        }

        /* renamed from: eS */
        public int m5624eS(int i2) {
            return this.f4868UX[i2];
        }

        /* renamed from: eT */
        public C1259ad m5625eT(int i2) {
            return this.f4869UY[i2];
        }
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1351j
    /* renamed from: J */
    public final void mo5622J(Object obj) {
        this.f4865UU = (a) obj;
    }

    @Override // com.applovin.exoplayer2.p061j.AbstractC1351j
    /* renamed from: a */
    public final C1352k mo5623a(InterfaceC0901as[] interfaceC0901asArr, C1259ad c1259ad, InterfaceC1277p.a aVar, AbstractC0935ba abstractC0935ba) throws C1446p {
        int[] m5620a;
        int[] iArr = new int[interfaceC0901asArr.length + 1];
        int length = interfaceC0901asArr.length + 1;
        C1258ac[][] c1258acArr = new C1258ac[length][];
        int[][][] iArr2 = new int[interfaceC0901asArr.length + 1][][];
        for (int i2 = 0; i2 < length; i2++) {
            c1258acArr[i2] = new C1258ac[c1259ad.f4129fR];
            iArr2[i2] = new int[c1259ad.f4129fR][];
        }
        int[] m5621a = m5621a(interfaceC0901asArr);
        for (int i3 = 0; i3 < c1259ad.f4129fR; i3++) {
            C1258ac m4933eb = c1259ad.m4933eb(i3);
            int m5619a = m5619a(interfaceC0901asArr, m4933eb, iArr, C1413u.m6017ba(m4933eb.m4928dZ(0).f5539dz) == 5);
            if (m5619a == interfaceC0901asArr.length) {
                m5620a = new int[m4933eb.f4124fR];
            } else {
                m5620a = m5620a(interfaceC0901asArr[m5619a], m4933eb);
            }
            int i4 = iArr[m5619a];
            c1258acArr[m5619a][i4] = m4933eb;
            iArr2[m5619a][i4] = m5620a;
            iArr[m5619a] = i4 + 1;
        }
        C1259ad[] c1259adArr = new C1259ad[interfaceC0901asArr.length];
        String[] strArr = new String[interfaceC0901asArr.length];
        int[] iArr3 = new int[interfaceC0901asArr.length];
        for (int i5 = 0; i5 < interfaceC0901asArr.length; i5++) {
            int i6 = iArr[i5];
            c1259adArr[i5] = new C1259ad((C1258ac[]) C1392ai.m5899e(c1258acArr[i5], i6));
            iArr2[i5] = (int[][]) C1392ai.m5899e(iArr2[i5], i6);
            strArr[i5] = interfaceC0901asArr[i5].getName();
            iArr3[i5] = interfaceC0901asArr[i5].mo2752M();
        }
        a aVar2 = new a(strArr, iArr3, c1259adArr, m5621a, iArr2, new C1259ad((C1258ac[]) C1392ai.m5899e(c1258acArr[interfaceC0901asArr.length], iArr[interfaceC0901asArr.length])));
        Pair<C0902at[], InterfaceC1345d[]> mo5561a = mo5561a(aVar2, iArr2, m5621a, aVar, abstractC0935ba);
        return new C1352k((C0902at[]) mo5561a.first, (InterfaceC1345d[]) mo5561a.second, aVar2);
    }

    /* renamed from: a */
    private static int m5619a(InterfaceC0901as[] interfaceC0901asArr, C1258ac c1258ac, int[] iArr, boolean z) throws C1446p {
        int length = interfaceC0901asArr.length;
        int i2 = 0;
        boolean z2 = true;
        for (int i3 = 0; i3 < interfaceC0901asArr.length; i3++) {
            InterfaceC0901as interfaceC0901as = interfaceC0901asArr[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < c1258ac.f4124fR; i5++) {
                i4 = Math.max(i4, InterfaceC0901as.CC.m2778af(interfaceC0901as.mo2775b(c1258ac.m4928dZ(i5))));
            }
            boolean z3 = iArr[i3] == 0;
            if (i4 > i2 || (i4 == i2 && z && !z2 && z3)) {
                length = i3;
                z2 = z3;
                i2 = i4;
            }
        }
        return length;
    }

    /* renamed from: a */
    private static int[] m5620a(InterfaceC0901as interfaceC0901as, C1258ac c1258ac) throws C1446p {
        int[] iArr = new int[c1258ac.f4124fR];
        for (int i2 = 0; i2 < c1258ac.f4124fR; i2++) {
            iArr[i2] = interfaceC0901as.mo2775b(c1258ac.m4928dZ(i2));
        }
        return iArr;
    }

    /* renamed from: a */
    private static int[] m5621a(InterfaceC0901as[] interfaceC0901asArr) throws C1446p {
        int length = interfaceC0901asArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = interfaceC0901asArr[i2].mo2774Z();
        }
        return iArr;
    }
}
