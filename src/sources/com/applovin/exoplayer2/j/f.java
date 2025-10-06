package com.applovin.exoplayer2.j;

import android.util.Pair;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.at;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.h.ac;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.u;

/* loaded from: classes.dex */
public abstract class f extends j {
    private a UU;

    protected abstract Pair<at[], d[]> a(a aVar, int[][][] iArr, int[] iArr2, p.a aVar2, ba baVar) throws com.applovin.exoplayer2.p;

    public static final class a {
        private final int UV;
        private final String[] UW;
        private final int[] UX;
        private final ad[] UY;
        private final int[] UZ;
        private final int[][][] Va;
        private final ad Vb;

        a(String[] strArr, int[] iArr, ad[] adVarArr, int[] iArr2, int[][][] iArr3, ad adVar) {
            this.UW = strArr;
            this.UX = iArr;
            this.UY = adVarArr;
            this.Va = iArr3;
            this.UZ = iArr2;
            this.Vb = adVar;
            this.UV = iArr.length;
        }

        public int np() {
            return this.UV;
        }

        public int eS(int i2) {
            return this.UX[i2];
        }

        public ad eT(int i2) {
            return this.UY[i2];
        }
    }

    @Override // com.applovin.exoplayer2.j.j
    public final void J(Object obj) {
        this.UU = (a) obj;
    }

    @Override // com.applovin.exoplayer2.j.j
    public final k a(as[] asVarArr, ad adVar, p.a aVar, ba baVar) throws com.applovin.exoplayer2.p {
        int[] a2;
        int[] iArr = new int[asVarArr.length + 1];
        int length = asVarArr.length + 1;
        ac[][] acVarArr = new ac[length][];
        int[][][] iArr2 = new int[asVarArr.length + 1][][];
        for (int i2 = 0; i2 < length; i2++) {
            acVarArr[i2] = new ac[adVar.fR];
            iArr2[i2] = new int[adVar.fR][];
        }
        int[] a3 = a(asVarArr);
        for (int i3 = 0; i3 < adVar.fR; i3++) {
            ac eb = adVar.eb(i3);
            int a4 = a(asVarArr, eb, iArr, u.ba(eb.dZ(0).dz) == 5);
            if (a4 == asVarArr.length) {
                a2 = new int[eb.fR];
            } else {
                a2 = a(asVarArr[a4], eb);
            }
            int i4 = iArr[a4];
            acVarArr[a4][i4] = eb;
            iArr2[a4][i4] = a2;
            iArr[a4] = i4 + 1;
        }
        ad[] adVarArr = new ad[asVarArr.length];
        String[] strArr = new String[asVarArr.length];
        int[] iArr3 = new int[asVarArr.length];
        for (int i5 = 0; i5 < asVarArr.length; i5++) {
            int i6 = iArr[i5];
            adVarArr[i5] = new ad((ac[]) ai.e(acVarArr[i5], i6));
            iArr2[i5] = (int[][]) ai.e(iArr2[i5], i6);
            strArr[i5] = asVarArr[i5].getName();
            iArr3[i5] = asVarArr[i5].M();
        }
        a aVar2 = new a(strArr, iArr3, adVarArr, a3, iArr2, new ad((ac[]) ai.e(acVarArr[asVarArr.length], iArr[asVarArr.length])));
        Pair<at[], d[]> a5 = a(aVar2, iArr2, a3, aVar, baVar);
        return new k((at[]) a5.first, (d[]) a5.second, aVar2);
    }

    private static int a(as[] asVarArr, ac acVar, int[] iArr, boolean z) throws com.applovin.exoplayer2.p {
        int length = asVarArr.length;
        int i2 = 0;
        boolean z2 = true;
        for (int i3 = 0; i3 < asVarArr.length; i3++) {
            as asVar = asVarArr[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < acVar.fR; i5++) {
                i4 = Math.max(i4, as.CC.af(asVar.b(acVar.dZ(i5))));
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

    private static int[] a(as asVar, ac acVar) throws com.applovin.exoplayer2.p {
        int[] iArr = new int[acVar.fR];
        for (int i2 = 0; i2 < acVar.fR; i2++) {
            iArr[i2] = asVar.b(acVar.dZ(i2));
        }
        return iArr;
    }

    private static int[] a(as[] asVarArr) throws com.applovin.exoplayer2.p {
        int length = asVarArr.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = asVarArr[i2].Z();
        }
        return iArr;
    }
}
