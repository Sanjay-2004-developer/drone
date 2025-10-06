package com.applovin.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p048h.p049a.C1255a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1394b;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.ba */
/* loaded from: classes.dex */
public abstract class AbstractC0935ba implements InterfaceC1211g {

    /* renamed from: iw */
    public static final AbstractC0935ba f2223iw = new AbstractC0935ba() { // from class: com.applovin.exoplayer2.ba.1
        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: c */
        public int mo2222c(Object obj) {
            return -1;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: cP */
        public int mo2748cP() {
            return 0;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: cQ */
        public int mo2749cQ() {
            return 0;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public c mo2218a(int i2, c cVar, long j2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public a mo2216a(int i2, a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: b */
        public Object mo2220b(int i2) {
            throw new IndexOutOfBoundsException();
        }
    };

    /* renamed from: br */
    public static final InterfaceC1211g.a<AbstractC0935ba> f2222br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ba$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            AbstractC0935ba m3198q;
            m3198q = AbstractC0935ba.m3198q(bundle);
            return m3198q;
        }
    };

    /* renamed from: a */
    public abstract a mo2216a(int i2, a aVar, boolean z);

    /* renamed from: a */
    public abstract c mo2218a(int i2, c cVar, long j2);

    /* renamed from: b */
    public abstract Object mo2220b(int i2);

    /* renamed from: c */
    public abstract int mo2222c(Object obj);

    /* renamed from: cP */
    public abstract int mo2748cP();

    /* renamed from: cQ */
    public abstract int mo2749cQ();

    /* renamed from: com.applovin.exoplayer2.ba$c */
    public static final class c implements InterfaceC1211g {

        /* renamed from: eb */
        public C0884ab.e f2241eb;

        /* renamed from: er */
        @Deprecated
        public Object f2242er;

        /* renamed from: fH */
        public long f2243fH;

        /* renamed from: iI */
        public Object f2245iI;

        /* renamed from: iJ */
        public long f2246iJ;

        /* renamed from: iK */
        public long f2247iK;

        /* renamed from: iL */
        public long f2248iL;

        /* renamed from: iM */
        public boolean f2249iM;

        /* renamed from: iN */
        public boolean f2250iN;

        /* renamed from: iO */
        @Deprecated
        public boolean f2251iO;

        /* renamed from: iP */
        public long f2252iP;

        /* renamed from: iQ */
        public int f2253iQ;

        /* renamed from: iR */
        public int f2254iR;

        /* renamed from: iS */
        public long f2255iS;

        /* renamed from: iz */
        public boolean f2256iz;

        /* renamed from: iF */
        public static final Object f2237iF = new Object();

        /* renamed from: iG */
        private static final Object f2238iG = new Object();

        /* renamed from: iH */
        private static final C0884ab f2239iH = new C0884ab.b().m2458n("com.applovin.exoplayer2.Timeline").m2455b(Uri.EMPTY).m2456bV();

        /* renamed from: br */
        public static final InterfaceC1211g.a<c> f2236br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ba$c$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                AbstractC0935ba.c m3227s;
                m3227s = AbstractC0935ba.c.m3227s(bundle);
                return m3227s;
            }
        };

        /* renamed from: ch */
        public Object f2240ch = f2237iF;

        /* renamed from: gL */
        public C0884ab f2244gL = f2239iH;

        /* renamed from: a */
        public c m3229a(Object obj, C0884ab c0884ab, Object obj2, long j2, long j3, long j4, boolean z, boolean z2, C0884ab.e eVar, long j5, long j6, int i2, int i3, long j7) {
            this.f2240ch = obj;
            this.f2244gL = c0884ab != null ? c0884ab : f2239iH;
            this.f2242er = (c0884ab == null || c0884ab.f1586ea == null) ? null : c0884ab.f1586ea.f1648er;
            this.f2245iI = obj2;
            this.f2246iJ = j2;
            this.f2247iK = j3;
            this.f2248iL = j4;
            this.f2249iM = z;
            this.f2250iN = z2;
            this.f2251iO = eVar != null;
            this.f2241eb = eVar;
            this.f2252iP = j5;
            this.f2243fH = j6;
            this.f2253iQ = i2;
            this.f2254iR = i3;
            this.f2255iS = j7;
            this.f2256iz = false;
            return this;
        }

        /* renamed from: dj */
        public long m3230dj() {
            return C1253h.m4879f(this.f2252iP);
        }

        /* renamed from: dk */
        public long m3231dk() {
            return this.f2252iP;
        }

        /* renamed from: dl */
        public long m3232dl() {
            return C1253h.m4879f(this.f2243fH);
        }

        /* renamed from: dm */
        public long m3233dm() {
            return C1392ai.m5891bv(this.f2248iL);
        }

        /* renamed from: dn */
        public boolean m3234dn() {
            C1383a.checkState(this.f2251iO == (this.f2241eb != null));
            return this.f2241eb != null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !getClass().equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return C1392ai.m5926r(this.f2240ch, cVar.f2240ch) && C1392ai.m5926r(this.f2244gL, cVar.f2244gL) && C1392ai.m5926r(this.f2245iI, cVar.f2245iI) && C1392ai.m5926r(this.f2241eb, cVar.f2241eb) && this.f2246iJ == cVar.f2246iJ && this.f2247iK == cVar.f2247iK && this.f2248iL == cVar.f2248iL && this.f2249iM == cVar.f2249iM && this.f2250iN == cVar.f2250iN && this.f2256iz == cVar.f2256iz && this.f2252iP == cVar.f2252iP && this.f2243fH == cVar.f2243fH && this.f2253iQ == cVar.f2253iQ && this.f2254iR == cVar.f2254iR && this.f2255iS == cVar.f2255iS;
        }

        public int hashCode() {
            int hashCode = (((217 + this.f2240ch.hashCode()) * 31) + this.f2244gL.hashCode()) * 31;
            Object obj = this.f2245iI;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C0884ab.e eVar = this.f2241eb;
            int hashCode3 = (hashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31;
            long j2 = this.f2246iJ;
            int i2 = (hashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f2247iK;
            int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f2248iL;
            int i4 = (((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f2249iM ? 1 : 0)) * 31) + (this.f2250iN ? 1 : 0)) * 31) + (this.f2256iz ? 1 : 0)) * 31;
            long j5 = this.f2252iP;
            int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.f2243fH;
            int i6 = (((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.f2253iQ) * 31) + this.f2254iR) * 31;
            long j7 = this.f2255iS;
            return i6 + ((int) (j7 ^ (j7 >>> 32)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: s */
        public static c m3227s(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(m3228t(1));
            C0884ab fromBundle = bundle2 != null ? C0884ab.f1582br.fromBundle(bundle2) : null;
            long j2 = bundle.getLong(m3228t(2), C7963C.TIME_UNSET);
            long j3 = bundle.getLong(m3228t(3), C7963C.TIME_UNSET);
            long j4 = bundle.getLong(m3228t(4), C7963C.TIME_UNSET);
            boolean z = bundle.getBoolean(m3228t(5), false);
            boolean z2 = bundle.getBoolean(m3228t(6), false);
            Bundle bundle3 = bundle.getBundle(m3228t(7));
            C0884ab.e fromBundle2 = bundle3 != null ? C0884ab.e.f1629br.fromBundle(bundle3) : null;
            boolean z3 = bundle.getBoolean(m3228t(8), false);
            long j5 = bundle.getLong(m3228t(9), 0L);
            long j6 = bundle.getLong(m3228t(10), C7963C.TIME_UNSET);
            int i2 = bundle.getInt(m3228t(11), 0);
            int i3 = bundle.getInt(m3228t(12), 0);
            long j7 = bundle.getLong(m3228t(13), 0L);
            c cVar = new c();
            cVar.m3229a(f2238iG, fromBundle, null, j2, j3, j4, z, z2, fromBundle2, j5, j6, i2, i3, j7);
            cVar.f2256iz = z3;
            return cVar;
        }

        /* renamed from: t */
        private static String m3228t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    /* renamed from: com.applovin.exoplayer2.ba$a */
    public static final class a implements InterfaceC1211g {

        /* renamed from: br */
        public static final InterfaceC1211g.a<a> f2224br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ba$a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                AbstractC0935ba.a m3207r;
                m3207r = AbstractC0935ba.a.m3207r(bundle);
                return m3207r;
            }
        };

        /* renamed from: cN */
        public int f2225cN;

        /* renamed from: ch */
        public Object f2226ch;

        /* renamed from: fH */
        public long f2227fH;

        /* renamed from: iA */
        private C1255a f2228iA = C1255a.f4086NI;

        /* renamed from: ix */
        public Object f2229ix;

        /* renamed from: iy */
        public long f2230iy;

        /* renamed from: iz */
        public boolean f2231iz;

        /* renamed from: a */
        public a m3211a(Object obj, Object obj2, int i2, long j2, long j3) {
            return m3212a(obj, obj2, i2, j2, j3, C1255a.f4086NI, false);
        }

        /* renamed from: a */
        public a m3212a(Object obj, Object obj2, int i2, long j2, long j3, C1255a c1255a, boolean z) {
            this.f2229ix = obj;
            this.f2226ch = obj2;
            this.f2225cN = i2;
            this.f2227fH = j2;
            this.f2230iy = j3;
            this.f2228iA = c1255a;
            this.f2231iz = z;
            return this;
        }

        /* renamed from: dd */
        public long m3219dd() {
            return this.f2227fH;
        }

        /* renamed from: de */
        public long m3220de() {
            return C1253h.m4879f(this.f2230iy);
        }

        /* renamed from: df */
        public long m3221df() {
            return this.f2230iy;
        }

        /* renamed from: dg */
        public int m3222dg() {
            return this.f2228iA.f4089NK;
        }

        /* renamed from: dh */
        public int m3223dh() {
            return this.f2228iA.f4092NO;
        }

        /* renamed from: al */
        public long m3213al(int i2) {
            return this.f2228iA.m4905ec(i2).f4101rJ;
        }

        /* renamed from: am */
        public int m3214am(int i2) {
            return this.f2228iA.m4905ec(i2).m4914lM();
        }

        /* renamed from: h */
        public int m3225h(int i2, int i3) {
            return this.f2228iA.m4905ec(i2).m4912ed(i3);
        }

        /* renamed from: an */
        public boolean m3215an(int i2) {
            return !this.f2228iA.m4905ec(i2).m4916lO();
        }

        /* renamed from: A */
        public int m3209A(long j2) {
            return this.f2228iA.m4906x(j2, this.f2227fH);
        }

        /* renamed from: B */
        public int m3210B(long j2) {
            return this.f2228iA.m4907y(j2, this.f2227fH);
        }

        /* renamed from: ao */
        public int m3216ao(int i2) {
            return this.f2228iA.m4905ec(i2).f4096NQ;
        }

        /* renamed from: i */
        public long m3226i(int i2, int i3) {
            C1255a.a m4905ec = this.f2228iA.m4905ec(i2);
            return m4905ec.f4096NQ != -1 ? m4905ec.f4102tT[i3] : C7963C.TIME_UNSET;
        }

        /* renamed from: di */
        public long m3224di() {
            return this.f2228iA.f4090NM;
        }

        /* renamed from: ap */
        public boolean m3217ap(int i2) {
            return this.f2228iA.m4905ec(i2).f4100NU;
        }

        /* renamed from: aq */
        public long m3218aq(int i2) {
            return this.f2228iA.m4905ec(i2).f4099NT;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !getClass().equals(obj.getClass())) {
                return false;
            }
            a aVar = (a) obj;
            return C1392ai.m5926r(this.f2229ix, aVar.f2229ix) && C1392ai.m5926r(this.f2226ch, aVar.f2226ch) && this.f2225cN == aVar.f2225cN && this.f2227fH == aVar.f2227fH && this.f2230iy == aVar.f2230iy && this.f2231iz == aVar.f2231iz && C1392ai.m5926r(this.f2228iA, aVar.f2228iA);
        }

        public int hashCode() {
            Object obj = this.f2229ix;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f2226ch;
            int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f2225cN) * 31;
            long j2 = this.f2227fH;
            int i2 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f2230iy;
            return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f2231iz ? 1 : 0)) * 31) + this.f2228iA.hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: r */
        public static a m3207r(Bundle bundle) {
            C1255a c1255a;
            int i2 = bundle.getInt(m3208t(0), 0);
            long j2 = bundle.getLong(m3208t(1), C7963C.TIME_UNSET);
            long j3 = bundle.getLong(m3208t(2), 0L);
            boolean z = bundle.getBoolean(m3208t(3));
            Bundle bundle2 = bundle.getBundle(m3208t(4));
            if (bundle2 != null) {
                c1255a = C1255a.f4088br.fromBundle(bundle2);
            } else {
                c1255a = C1255a.f4086NI;
            }
            C1255a c1255a2 = c1255a;
            a aVar = new a();
            aVar.m3212a(null, null, i2, j2, j3, c1255a2, z);
            return aVar;
        }

        /* renamed from: t */
        private static String m3208t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    protected AbstractC0935ba() {
    }

    public final boolean isEmpty() {
        return mo2748cP() == 0;
    }

    /* renamed from: a */
    public int mo2215a(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == mo2223c(z)) {
                return -1;
            }
            return i2 + 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == mo2223c(z) ? mo2226d(z) : i2 + 1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public int mo2219b(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == mo2226d(z)) {
                return -1;
            }
            return i2 - 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == mo2226d(z) ? mo2223c(z) : i2 - 1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: c */
    public int mo2223c(boolean z) {
        if (isEmpty()) {
            return -1;
        }
        return mo2748cP() - 1;
    }

    /* renamed from: d */
    public int mo2226d(boolean z) {
        return isEmpty() ? -1 : 0;
    }

    /* renamed from: a */
    public final c m3204a(int i2, c cVar) {
        return mo2218a(i2, cVar, 0L);
    }

    /* renamed from: a */
    public final int m3200a(int i2, a aVar, c cVar, int i3, boolean z) {
        int i4 = m3203a(i2, aVar).f2225cN;
        if (m3204a(i4, cVar).f2254iR != i2) {
            return i2 + 1;
        }
        int mo2215a = mo2215a(i4, i3, z);
        if (mo2215a == -1) {
            return -1;
        }
        return m3204a(mo2215a, cVar).f2253iQ;
    }

    /* renamed from: b */
    public final boolean m3205b(int i2, a aVar, c cVar, int i3, boolean z) {
        return m3200a(i2, aVar, cVar, i3, z) == -1;
    }

    /* renamed from: a */
    public final Pair<Object, Long> m3201a(c cVar, a aVar, int i2, long j2) {
        return (Pair) C1383a.checkNotNull(m3202a(cVar, aVar, i2, j2, 0L));
    }

    /* renamed from: a */
    public final Pair<Object, Long> m3202a(c cVar, a aVar, int i2, long j2, long j3) {
        C1383a.m5794h(i2, 0, mo2748cP());
        mo2218a(i2, cVar, j3);
        if (j2 == C7963C.TIME_UNSET) {
            j2 = cVar.m3231dk();
            if (j2 == C7963C.TIME_UNSET) {
                return null;
            }
        }
        int i3 = cVar.f2253iQ;
        m3203a(i3, aVar);
        while (i3 < cVar.f2254iR && aVar.f2230iy != j2) {
            int i4 = i3 + 1;
            if (m3203a(i4, aVar).f2230iy > j2) {
                break;
            }
            i3 = i4;
        }
        mo2216a(i3, aVar, true);
        long j4 = j2 - aVar.f2230iy;
        if (aVar.f2227fH != C7963C.TIME_UNSET) {
            j4 = Math.min(j4, aVar.f2227fH - 1);
        }
        return Pair.create(C1383a.checkNotNull(aVar.f2226ch), Long.valueOf(Math.max(0L, j4)));
    }

    /* renamed from: a */
    public a mo2217a(Object obj, a aVar) {
        return mo2216a(mo2222c(obj), aVar, true);
    }

    /* renamed from: a */
    public final a m3203a(int i2, a aVar) {
        return mo2216a(i2, aVar, false);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0935ba)) {
            return false;
        }
        AbstractC0935ba abstractC0935ba = (AbstractC0935ba) obj;
        if (abstractC0935ba.mo2748cP() != mo2748cP() || abstractC0935ba.mo2749cQ() != mo2749cQ()) {
            return false;
        }
        c cVar = new c();
        a aVar = new a();
        c cVar2 = new c();
        a aVar2 = new a();
        for (int i2 = 0; i2 < mo2748cP(); i2++) {
            if (!m3204a(i2, cVar).equals(abstractC0935ba.m3204a(i2, cVar2))) {
                return false;
            }
        }
        for (int i3 = 0; i3 < mo2749cQ(); i3++) {
            if (!mo2216a(i3, aVar, true).equals(abstractC0935ba.mo2216a(i3, aVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        c cVar = new c();
        a aVar = new a();
        int mo2748cP = 217 + mo2748cP();
        for (int i2 = 0; i2 < mo2748cP(); i2++) {
            mo2748cP = (mo2748cP * 31) + m3204a(i2, cVar).hashCode();
        }
        int mo2749cQ = (mo2748cP * 31) + mo2749cQ();
        for (int i3 = 0; i3 < mo2749cQ(); i3++) {
            mo2749cQ = (mo2749cQ * 31) + mo2216a(i3, aVar, true).hashCode();
        }
        return mo2749cQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static AbstractC0935ba m3198q(Bundle bundle) {
        AbstractC0992s m3196a = m3196a(c.f2236br, C1394b.m5933a(bundle, m3199t(0)));
        AbstractC0992s m3196a2 = m3196a(a.f2224br, C1394b.m5933a(bundle, m3199t(1)));
        int[] intArray = bundle.getIntArray(m3199t(2));
        if (intArray == null) {
            intArray = m3197ak(m3196a.size());
        }
        return new b(m3196a, m3196a2, intArray);
    }

    /* renamed from: a */
    private static <T extends InterfaceC1211g> AbstractC0992s<T> m3196a(InterfaceC1211g.a<T> aVar, IBinder iBinder) {
        if (iBinder == null) {
            return AbstractC0992s.m3514ga();
        }
        AbstractC0992s.a aVar2 = new AbstractC0992s.a();
        AbstractC0992s<Bundle> m4528a = BinderC1197f.m4528a(iBinder);
        for (int i2 = 0; i2 < m4528a.size(); i2++) {
            aVar2.mo3504t(aVar.fromBundle(m4528a.get(i2)));
        }
        return aVar2.m3522gd();
    }

    /* renamed from: t */
    private static String m3199t(int i2) {
        return Integer.toString(i2, 36);
    }

    /* renamed from: ak */
    private static int[] m3197ak(int i2) {
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = i3;
        }
        return iArr;
    }

    /* renamed from: com.applovin.exoplayer2.ba$b */
    public static final class b extends AbstractC0935ba {

        /* renamed from: iB */
        private final AbstractC0992s<c> f2232iB;

        /* renamed from: iC */
        private final AbstractC0992s<a> f2233iC;

        /* renamed from: iD */
        private final int[] f2234iD;

        /* renamed from: iE */
        private final int[] f2235iE;

        public b(AbstractC0992s<c> abstractC0992s, AbstractC0992s<a> abstractC0992s2, int[] iArr) {
            C1383a.checkArgument(abstractC0992s.size() == iArr.length);
            this.f2232iB = abstractC0992s;
            this.f2233iC = abstractC0992s2;
            this.f2234iD = iArr;
            this.f2235iE = new int[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                this.f2235iE[iArr[i2]] = i2;
            }
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: cP */
        public int mo2748cP() {
            return this.f2232iB.size();
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public c mo2218a(int i2, c cVar, long j2) {
            c cVar2 = this.f2232iB.get(i2);
            cVar.m3229a(cVar2.f2240ch, cVar2.f2244gL, cVar2.f2245iI, cVar2.f2246iJ, cVar2.f2247iK, cVar2.f2248iL, cVar2.f2249iM, cVar2.f2250iN, cVar2.f2241eb, cVar2.f2252iP, cVar2.f2243fH, cVar2.f2253iQ, cVar2.f2254iR, cVar2.f2255iS);
            cVar.f2256iz = cVar2.f2256iz;
            return cVar;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public int mo2215a(int i2, int i3, boolean z) {
            if (i3 == 1) {
                return i2;
            }
            if (i2 != mo2223c(z)) {
                return z ? this.f2234iD[this.f2235iE[i2] + 1] : i2 + 1;
            }
            if (i3 == 2) {
                return mo2226d(z);
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: b */
        public int mo2219b(int i2, int i3, boolean z) {
            if (i3 == 1) {
                return i2;
            }
            if (i2 != mo2226d(z)) {
                return z ? this.f2234iD[this.f2235iE[i2] - 1] : i2 - 1;
            }
            if (i3 == 2) {
                return mo2223c(z);
            }
            return -1;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: c */
        public int mo2223c(boolean z) {
            if (isEmpty()) {
                return -1;
            }
            if (z) {
                return this.f2234iD[mo2748cP() - 1];
            }
            return mo2748cP() - 1;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: d */
        public int mo2226d(boolean z) {
            if (isEmpty()) {
                return -1;
            }
            if (z) {
                return this.f2234iD[0];
            }
            return 0;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: cQ */
        public int mo2749cQ() {
            return this.f2233iC.size();
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: a */
        public a mo2216a(int i2, a aVar, boolean z) {
            a aVar2 = this.f2233iC.get(i2);
            aVar.m3212a(aVar2.f2229ix, aVar2.f2226ch, aVar2.f2225cN, aVar2.f2227fH, aVar2.f2230iy, aVar2.f2228iA, aVar2.f2231iz);
            return aVar;
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: c */
        public int mo2222c(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.applovin.exoplayer2.AbstractC0935ba
        /* renamed from: b */
        public Object mo2220b(int i2) {
            throw new UnsupportedOperationException();
        }
    }
}
