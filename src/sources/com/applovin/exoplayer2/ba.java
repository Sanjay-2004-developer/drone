package com.applovin.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.g;
import com.applovin.exoplayer2.h.a.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
public abstract class ba implements g {
    public static final ba iw = new ba() { // from class: com.applovin.exoplayer2.ba.1
        @Override // com.applovin.exoplayer2.ba
        public int c(Object obj) {
            return -1;
        }

        @Override // com.applovin.exoplayer2.ba
        public int cP() {
            return 0;
        }

        @Override // com.applovin.exoplayer2.ba
        public int cQ() {
            return 0;
        }

        @Override // com.applovin.exoplayer2.ba
        public c a(int i2, c cVar, long j2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.exoplayer2.ba
        public a a(int i2, a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.exoplayer2.ba
        public Object b(int i2) {
            throw new IndexOutOfBoundsException();
        }
    };
    public static final g.a<ba> br = new g.a() { // from class: com.applovin.exoplayer2.ba$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            ba q2;
            q2 = ba.q(bundle);
            return q2;
        }
    };

    public abstract a a(int i2, a aVar, boolean z);

    public abstract c a(int i2, c cVar, long j2);

    public abstract Object b(int i2);

    public abstract int c(Object obj);

    public abstract int cP();

    public abstract int cQ();

    public static final class c implements g {
        public ab.e eb;

        @Deprecated
        public Object er;
        public long fH;
        public Object iI;
        public long iJ;
        public long iK;
        public long iL;
        public boolean iM;
        public boolean iN;

        @Deprecated
        public boolean iO;
        public long iP;
        public int iQ;
        public int iR;
        public long iS;
        public boolean iz;
        public static final Object iF = new Object();
        private static final Object iG = new Object();
        private static final ab iH = new ab.b().n("com.applovin.exoplayer2.Timeline").b(Uri.EMPTY).bV();
        public static final g.a<c> br = new g.a() { // from class: com.applovin.exoplayer2.ba$c$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                ba.c s2;
                s2 = ba.c.s(bundle);
                return s2;
            }
        };
        public Object ch = iF;
        public ab gL = iH;

        public c a(Object obj, ab abVar, Object obj2, long j2, long j3, long j4, boolean z, boolean z2, ab.e eVar, long j5, long j6, int i2, int i3, long j7) {
            this.ch = obj;
            this.gL = abVar != null ? abVar : iH;
            this.er = (abVar == null || abVar.ea == null) ? null : abVar.ea.er;
            this.iI = obj2;
            this.iJ = j2;
            this.iK = j3;
            this.iL = j4;
            this.iM = z;
            this.iN = z2;
            this.iO = eVar != null;
            this.eb = eVar;
            this.iP = j5;
            this.fH = j6;
            this.iQ = i2;
            this.iR = i3;
            this.iS = j7;
            this.iz = false;
            return this;
        }

        public long dj() {
            return h.f(this.iP);
        }

        public long dk() {
            return this.iP;
        }

        public long dl() {
            return h.f(this.fH);
        }

        public long dm() {
            return com.applovin.exoplayer2.l.ai.bv(this.iL);
        }

        public boolean dn() {
            com.applovin.exoplayer2.l.a.checkState(this.iO == (this.eb != null));
            return this.eb != null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !getClass().equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return com.applovin.exoplayer2.l.ai.r(this.ch, cVar.ch) && com.applovin.exoplayer2.l.ai.r(this.gL, cVar.gL) && com.applovin.exoplayer2.l.ai.r(this.iI, cVar.iI) && com.applovin.exoplayer2.l.ai.r(this.eb, cVar.eb) && this.iJ == cVar.iJ && this.iK == cVar.iK && this.iL == cVar.iL && this.iM == cVar.iM && this.iN == cVar.iN && this.iz == cVar.iz && this.iP == cVar.iP && this.fH == cVar.fH && this.iQ == cVar.iQ && this.iR == cVar.iR && this.iS == cVar.iS;
        }

        public int hashCode() {
            int hashCode = (((217 + this.ch.hashCode()) * 31) + this.gL.hashCode()) * 31;
            Object obj = this.iI;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            ab.e eVar = this.eb;
            int hashCode3 = (hashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31;
            long j2 = this.iJ;
            int i2 = (hashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.iK;
            int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.iL;
            int i4 = (((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.iM ? 1 : 0)) * 31) + (this.iN ? 1 : 0)) * 31) + (this.iz ? 1 : 0)) * 31;
            long j5 = this.iP;
            int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.fH;
            int i6 = (((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.iQ) * 31) + this.iR) * 31;
            long j7 = this.iS;
            return i6 + ((int) (j7 ^ (j7 >>> 32)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c s(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(t(1));
            ab fromBundle = bundle2 != null ? ab.br.fromBundle(bundle2) : null;
            long j2 = bundle.getLong(t(2), C.TIME_UNSET);
            long j3 = bundle.getLong(t(3), C.TIME_UNSET);
            long j4 = bundle.getLong(t(4), C.TIME_UNSET);
            boolean z = bundle.getBoolean(t(5), false);
            boolean z2 = bundle.getBoolean(t(6), false);
            Bundle bundle3 = bundle.getBundle(t(7));
            ab.e fromBundle2 = bundle3 != null ? ab.e.br.fromBundle(bundle3) : null;
            boolean z3 = bundle.getBoolean(t(8), false);
            long j5 = bundle.getLong(t(9), 0L);
            long j6 = bundle.getLong(t(10), C.TIME_UNSET);
            int i2 = bundle.getInt(t(11), 0);
            int i3 = bundle.getInt(t(12), 0);
            long j7 = bundle.getLong(t(13), 0L);
            c cVar = new c();
            cVar.a(iG, fromBundle, null, j2, j3, j4, z, z2, fromBundle2, j5, j6, i2, i3, j7);
            cVar.iz = z3;
            return cVar;
        }

        private static String t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    public static final class a implements g {
        public static final g.a<a> br = new g.a() { // from class: com.applovin.exoplayer2.ba$a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                ba.a r2;
                r2 = ba.a.r(bundle);
                return r2;
            }
        };
        public int cN;
        public Object ch;
        public long fH;
        private com.applovin.exoplayer2.h.a.a iA = com.applovin.exoplayer2.h.a.a.NI;
        public Object ix;
        public long iy;
        public boolean iz;

        public a a(Object obj, Object obj2, int i2, long j2, long j3) {
            return a(obj, obj2, i2, j2, j3, com.applovin.exoplayer2.h.a.a.NI, false);
        }

        public a a(Object obj, Object obj2, int i2, long j2, long j3, com.applovin.exoplayer2.h.a.a aVar, boolean z) {
            this.ix = obj;
            this.ch = obj2;
            this.cN = i2;
            this.fH = j2;
            this.iy = j3;
            this.iA = aVar;
            this.iz = z;
            return this;
        }

        public long dd() {
            return this.fH;
        }

        public long de() {
            return h.f(this.iy);
        }

        public long df() {
            return this.iy;
        }

        public int dg() {
            return this.iA.NK;
        }

        public int dh() {
            return this.iA.NO;
        }

        public long al(int i2) {
            return this.iA.ec(i2).rJ;
        }

        public int am(int i2) {
            return this.iA.ec(i2).lM();
        }

        public int h(int i2, int i3) {
            return this.iA.ec(i2).ed(i3);
        }

        public boolean an(int i2) {
            return !this.iA.ec(i2).lO();
        }

        public int A(long j2) {
            return this.iA.x(j2, this.fH);
        }

        public int B(long j2) {
            return this.iA.y(j2, this.fH);
        }

        public int ao(int i2) {
            return this.iA.ec(i2).NQ;
        }

        public long i(int i2, int i3) {
            a.C0041a ec = this.iA.ec(i2);
            return ec.NQ != -1 ? ec.tT[i3] : C.TIME_UNSET;
        }

        public long di() {
            return this.iA.NM;
        }

        public boolean ap(int i2) {
            return this.iA.ec(i2).NU;
        }

        public long aq(int i2) {
            return this.iA.ec(i2).NT;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !getClass().equals(obj.getClass())) {
                return false;
            }
            a aVar = (a) obj;
            return com.applovin.exoplayer2.l.ai.r(this.ix, aVar.ix) && com.applovin.exoplayer2.l.ai.r(this.ch, aVar.ch) && this.cN == aVar.cN && this.fH == aVar.fH && this.iy == aVar.iy && this.iz == aVar.iz && com.applovin.exoplayer2.l.ai.r(this.iA, aVar.iA);
        }

        public int hashCode() {
            Object obj = this.ix;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.ch;
            int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.cN) * 31;
            long j2 = this.fH;
            int i2 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.iy;
            return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.iz ? 1 : 0)) * 31) + this.iA.hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a r(Bundle bundle) {
            com.applovin.exoplayer2.h.a.a aVar;
            int i2 = bundle.getInt(t(0), 0);
            long j2 = bundle.getLong(t(1), C.TIME_UNSET);
            long j3 = bundle.getLong(t(2), 0L);
            boolean z = bundle.getBoolean(t(3));
            Bundle bundle2 = bundle.getBundle(t(4));
            if (bundle2 != null) {
                aVar = com.applovin.exoplayer2.h.a.a.br.fromBundle(bundle2);
            } else {
                aVar = com.applovin.exoplayer2.h.a.a.NI;
            }
            com.applovin.exoplayer2.h.a.a aVar2 = aVar;
            a aVar3 = new a();
            aVar3.a(null, null, i2, j2, j3, aVar2, z);
            return aVar3;
        }

        private static String t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    protected ba() {
    }

    public final boolean isEmpty() {
        return cP() == 0;
    }

    public int a(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == c(z)) {
                return -1;
            }
            return i2 + 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == c(z) ? d(z) : i2 + 1;
        }
        throw new IllegalStateException();
    }

    public int b(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == d(z)) {
                return -1;
            }
            return i2 - 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == d(z) ? c(z) : i2 - 1;
        }
        throw new IllegalStateException();
    }

    public int c(boolean z) {
        if (isEmpty()) {
            return -1;
        }
        return cP() - 1;
    }

    public int d(boolean z) {
        return isEmpty() ? -1 : 0;
    }

    public final c a(int i2, c cVar) {
        return a(i2, cVar, 0L);
    }

    public final int a(int i2, a aVar, c cVar, int i3, boolean z) {
        int i4 = a(i2, aVar).cN;
        if (a(i4, cVar).iR != i2) {
            return i2 + 1;
        }
        int a2 = a(i4, i3, z);
        if (a2 == -1) {
            return -1;
        }
        return a(a2, cVar).iQ;
    }

    public final boolean b(int i2, a aVar, c cVar, int i3, boolean z) {
        return a(i2, aVar, cVar, i3, z) == -1;
    }

    public final Pair<Object, Long> a(c cVar, a aVar, int i2, long j2) {
        return (Pair) com.applovin.exoplayer2.l.a.checkNotNull(a(cVar, aVar, i2, j2, 0L));
    }

    public final Pair<Object, Long> a(c cVar, a aVar, int i2, long j2, long j3) {
        com.applovin.exoplayer2.l.a.h(i2, 0, cP());
        a(i2, cVar, j3);
        if (j2 == C.TIME_UNSET) {
            j2 = cVar.dk();
            if (j2 == C.TIME_UNSET) {
                return null;
            }
        }
        int i3 = cVar.iQ;
        a(i3, aVar);
        while (i3 < cVar.iR && aVar.iy != j2) {
            int i4 = i3 + 1;
            if (a(i4, aVar).iy > j2) {
                break;
            }
            i3 = i4;
        }
        a(i3, aVar, true);
        long j4 = j2 - aVar.iy;
        if (aVar.fH != C.TIME_UNSET) {
            j4 = Math.min(j4, aVar.fH - 1);
        }
        return Pair.create(com.applovin.exoplayer2.l.a.checkNotNull(aVar.ch), Long.valueOf(Math.max(0L, j4)));
    }

    public a a(Object obj, a aVar) {
        return a(c(obj), aVar, true);
    }

    public final a a(int i2, a aVar) {
        return a(i2, aVar, false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba)) {
            return false;
        }
        ba baVar = (ba) obj;
        if (baVar.cP() != cP() || baVar.cQ() != cQ()) {
            return false;
        }
        c cVar = new c();
        a aVar = new a();
        c cVar2 = new c();
        a aVar2 = new a();
        for (int i2 = 0; i2 < cP(); i2++) {
            if (!a(i2, cVar).equals(baVar.a(i2, cVar2))) {
                return false;
            }
        }
        for (int i3 = 0; i3 < cQ(); i3++) {
            if (!a(i3, aVar, true).equals(baVar.a(i3, aVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        c cVar = new c();
        a aVar = new a();
        int cP = 217 + cP();
        for (int i2 = 0; i2 < cP(); i2++) {
            cP = (cP * 31) + a(i2, cVar).hashCode();
        }
        int cQ = (cP * 31) + cQ();
        for (int i3 = 0; i3 < cQ(); i3++) {
            cQ = (cQ * 31) + a(i3, aVar, true).hashCode();
        }
        return cQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ba q(Bundle bundle) {
        com.applovin.exoplayer2.common.a.s a2 = a(c.br, com.applovin.exoplayer2.l.b.a(bundle, t(0)));
        com.applovin.exoplayer2.common.a.s a3 = a(a.br, com.applovin.exoplayer2.l.b.a(bundle, t(1)));
        int[] intArray = bundle.getIntArray(t(2));
        if (intArray == null) {
            intArray = ak(a2.size());
        }
        return new b(a2, a3, intArray);
    }

    private static <T extends g> com.applovin.exoplayer2.common.a.s<T> a(g.a<T> aVar, IBinder iBinder) {
        if (iBinder == null) {
            return com.applovin.exoplayer2.common.a.s.ga();
        }
        s.a aVar2 = new s.a();
        com.applovin.exoplayer2.common.a.s<Bundle> a2 = f.a(iBinder);
        for (int i2 = 0; i2 < a2.size(); i2++) {
            aVar2.t(aVar.fromBundle(a2.get(i2)));
        }
        return aVar2.gd();
    }

    private static String t(int i2) {
        return Integer.toString(i2, 36);
    }

    private static int[] ak(int i2) {
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = i3;
        }
        return iArr;
    }

    public static final class b extends ba {
        private final com.applovin.exoplayer2.common.a.s<c> iB;
        private final com.applovin.exoplayer2.common.a.s<a> iC;
        private final int[] iD;
        private final int[] iE;

        public b(com.applovin.exoplayer2.common.a.s<c> sVar, com.applovin.exoplayer2.common.a.s<a> sVar2, int[] iArr) {
            com.applovin.exoplayer2.l.a.checkArgument(sVar.size() == iArr.length);
            this.iB = sVar;
            this.iC = sVar2;
            this.iD = iArr;
            this.iE = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                this.iE[iArr[i2]] = i2;
            }
        }

        @Override // com.applovin.exoplayer2.ba
        public int cP() {
            return this.iB.size();
        }

        @Override // com.applovin.exoplayer2.ba
        public c a(int i2, c cVar, long j2) {
            c cVar2 = this.iB.get(i2);
            cVar.a(cVar2.ch, cVar2.gL, cVar2.iI, cVar2.iJ, cVar2.iK, cVar2.iL, cVar2.iM, cVar2.iN, cVar2.eb, cVar2.iP, cVar2.fH, cVar2.iQ, cVar2.iR, cVar2.iS);
            cVar.iz = cVar2.iz;
            return cVar;
        }

        @Override // com.applovin.exoplayer2.ba
        public int a(int i2, int i3, boolean z) {
            if (i3 == 1) {
                return i2;
            }
            if (i2 != c(z)) {
                return z ? this.iD[this.iE[i2] + 1] : i2 + 1;
            }
            if (i3 == 2) {
                return d(z);
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.ba
        public int b(int i2, int i3, boolean z) {
            if (i3 == 1) {
                return i2;
            }
            if (i2 != d(z)) {
                return z ? this.iD[this.iE[i2] - 1] : i2 - 1;
            }
            if (i3 == 2) {
                return c(z);
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.ba
        public int c(boolean z) {
            if (isEmpty()) {
                return -1;
            }
            if (z) {
                return this.iD[cP() - 1];
            }
            return cP() - 1;
        }

        @Override // com.applovin.exoplayer2.ba
        public int d(boolean z) {
            if (isEmpty()) {
                return -1;
            }
            if (z) {
                return this.iD[0];
            }
            return 0;
        }

        @Override // com.applovin.exoplayer2.ba
        public int cQ() {
            return this.iC.size();
        }

        @Override // com.applovin.exoplayer2.ba
        public a a(int i2, a aVar, boolean z) {
            a aVar2 = this.iC.get(i2);
            aVar.a(aVar2.ix, aVar2.ch, aVar2.cN, aVar2.fH, aVar2.iy, aVar2.iA, aVar2.iz);
            return aVar;
        }

        @Override // com.applovin.exoplayer2.ba
        public int c(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.applovin.exoplayer2.ba
        public Object b(int i2) {
            throw new UnsupportedOperationException();
        }
    }
}
