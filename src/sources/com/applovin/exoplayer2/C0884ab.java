package com.applovin.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.InterfaceC1211g;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.AbstractC0994u;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.ab */
/* loaded from: classes.dex */
public final class C0884ab implements InterfaceC1211g {

    /* renamed from: cb */
    public final C0885ac f1584cb;

    /* renamed from: dZ */
    public final String f1585dZ;

    /* renamed from: ea */
    public final f f1586ea;

    /* renamed from: eb */
    public final e f1587eb;

    /* renamed from: ec */
    public final c f1588ec;

    /* renamed from: dY */
    public static final C0884ab f1583dY = new b().m2456bV();

    /* renamed from: br */
    public static final InterfaceC1211g.a<C0884ab> f1582br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ab$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.InterfaceC1211g.a
        public final InterfaceC1211g fromBundle(Bundle bundle) {
            C0884ab m2452d;
            m2452d = C0884ab.m2452d(bundle);
            return m2452d;
        }
    };

    /* renamed from: a */
    public static C0884ab m2451a(Uri uri) {
        return new b().m2455b(uri).m2456bV();
    }

    /* renamed from: com.applovin.exoplayer2.ab$b */
    public static final class b {

        /* renamed from: cb */
        private C0885ac f1591cb;

        /* renamed from: dZ */
        private String f1592dZ;

        /* renamed from: ef */
        private Uri f1593ef;

        /* renamed from: eg */
        private String f1594eg;

        /* renamed from: eh */
        private long f1595eh;

        /* renamed from: ei */
        private long f1596ei;

        /* renamed from: ej */
        private boolean f1597ej;

        /* renamed from: ek */
        private boolean f1598ek;

        /* renamed from: el */
        private boolean f1599el;

        /* renamed from: em */
        private d.a f1600em;

        /* renamed from: en */
        private List<Object> f1601en;

        /* renamed from: eo */
        private String f1602eo;

        /* renamed from: ep */
        private List<Object> f1603ep;

        /* renamed from: eq */
        private a f1604eq;

        /* renamed from: er */
        private Object f1605er;

        /* renamed from: es */
        private e.a f1606es;

        public b() {
            this.f1596ei = Long.MIN_VALUE;
            this.f1600em = new d.a();
            this.f1601en = Collections.emptyList();
            this.f1603ep = Collections.emptyList();
            this.f1606es = new e.a();
        }

        private b(C0884ab c0884ab) {
            this();
            d.a aVar;
            this.f1596ei = c0884ab.f1588ec.f1609eu;
            this.f1597ej = c0884ab.f1588ec.f1610ev;
            this.f1598ek = c0884ab.f1588ec.f1611ew;
            this.f1595eh = c0884ab.f1588ec.f1608et;
            this.f1599el = c0884ab.f1588ec.f1612ex;
            this.f1592dZ = c0884ab.f1585dZ;
            this.f1591cb = c0884ab.f1584cb;
            this.f1606es = c0884ab.f1587eb.m2476bZ();
            f fVar = c0884ab.f1586ea;
            if (fVar != null) {
                this.f1602eo = fVar.f1645eo;
                this.f1594eg = fVar.f1643eg;
                this.f1593ef = fVar.f1642ef;
                this.f1601en = fVar.f1644en;
                this.f1603ep = fVar.f1646ep;
                this.f1605er = fVar.f1648er;
                if (fVar.f1641eL != null) {
                    aVar = fVar.f1641eL.m2464bX();
                } else {
                    aVar = new d.a();
                }
                this.f1600em = aVar;
                this.f1604eq = fVar.f1647eq;
            }
        }

        /* renamed from: n */
        public b m2458n(String str) {
            this.f1592dZ = (String) C1383a.checkNotNull(str);
            return this;
        }

        /* renamed from: b */
        public b m2455b(Uri uri) {
            this.f1593ef = uri;
            return this;
        }

        /* renamed from: o */
        public b m2459o(String str) {
            this.f1602eo = str;
            return this;
        }

        /* renamed from: e */
        public b m2457e(Object obj) {
            this.f1605er = obj;
            return this;
        }

        /* renamed from: bV */
        public C0884ab m2456bV() {
            f fVar;
            C1383a.checkState(this.f1600em.f1628ez == null || this.f1600em.f1627ey != null);
            Uri uri = this.f1593ef;
            if (uri != null) {
                fVar = new f(uri, this.f1594eg, this.f1600em.f1627ey != null ? this.f1600em.m2473bY() : null, this.f1604eq, this.f1601en, this.f1602eo, this.f1603ep, this.f1605er);
            } else {
                fVar = null;
            }
            String str = this.f1592dZ;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            c cVar = new c(this.f1595eh, this.f1596ei, this.f1597ej, this.f1598ek, this.f1599el);
            e m2482ca = this.f1606es.m2482ca();
            C0885ac c0885ac = this.f1591cb;
            if (c0885ac == null) {
                c0885ac = C0885ac.f1650eM;
            }
            return new C0884ab(str2, cVar, fVar, m2482ca, c0885ac);
        }
    }

    /* renamed from: com.applovin.exoplayer2.ab$d */
    public static final class d {

        /* renamed from: eA */
        public final AbstractC0994u<String, String> f1613eA;

        /* renamed from: eB */
        public final boolean f1614eB;

        /* renamed from: eC */
        public final boolean f1615eC;

        /* renamed from: eD */
        public final boolean f1616eD;

        /* renamed from: eE */
        public final AbstractC0992s<Integer> f1617eE;

        /* renamed from: eF */
        private final byte[] f1618eF;

        /* renamed from: ey */
        public final UUID f1619ey;

        /* renamed from: ez */
        public final Uri f1620ez;

        /* renamed from: com.applovin.exoplayer2.ab$d$a */
        public static final class a {

            /* renamed from: eB */
            private boolean f1621eB;

            /* renamed from: eC */
            private boolean f1622eC;

            /* renamed from: eD */
            private boolean f1623eD;

            /* renamed from: eE */
            private AbstractC0992s<Integer> f1624eE;

            /* renamed from: eF */
            private byte[] f1625eF;

            /* renamed from: eG */
            private AbstractC0994u<String, String> f1626eG;

            /* renamed from: ey */
            private UUID f1627ey;

            /* renamed from: ez */
            private Uri f1628ez;

            @Deprecated
            private a() {
                this.f1626eG = AbstractC0994u.m3537gi();
                this.f1624eE = AbstractC0992s.m3514ga();
            }

            private a(d dVar) {
                this.f1627ey = dVar.f1619ey;
                this.f1628ez = dVar.f1620ez;
                this.f1626eG = dVar.f1613eA;
                this.f1621eB = dVar.f1614eB;
                this.f1622eC = dVar.f1615eC;
                this.f1623eD = dVar.f1616eD;
                this.f1624eE = dVar.f1617eE;
                this.f1625eF = dVar.f1618eF;
            }

            /* renamed from: bY */
            public d m2473bY() {
                return new d(this);
            }
        }

        private d(a aVar) {
            C1383a.checkState((aVar.f1623eD && aVar.f1628ez == null) ? false : true);
            this.f1619ey = (UUID) C1383a.checkNotNull(aVar.f1627ey);
            this.f1620ez = aVar.f1628ez;
            this.f1613eA = aVar.f1626eG;
            this.f1614eB = aVar.f1621eB;
            this.f1616eD = aVar.f1623eD;
            this.f1615eC = aVar.f1622eC;
            this.f1617eE = aVar.f1624eE;
            this.f1618eF = aVar.f1625eF != null ? Arrays.copyOf(aVar.f1625eF, aVar.f1625eF.length) : null;
        }

        /* renamed from: bW */
        public byte[] m2463bW() {
            byte[] bArr = this.f1618eF;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        /* renamed from: bX */
        public a m2464bX() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f1619ey.equals(dVar.f1619ey) && C1392ai.m5926r(this.f1620ez, dVar.f1620ez) && C1392ai.m5926r(this.f1613eA, dVar.f1613eA) && this.f1614eB == dVar.f1614eB && this.f1616eD == dVar.f1616eD && this.f1615eC == dVar.f1615eC && this.f1617eE.equals(dVar.f1617eE) && Arrays.equals(this.f1618eF, dVar.f1618eF);
        }

        public int hashCode() {
            int hashCode = this.f1619ey.hashCode() * 31;
            Uri uri = this.f1620ez;
            return ((((((((((((hashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f1613eA.hashCode()) * 31) + (this.f1614eB ? 1 : 0)) * 31) + (this.f1616eD ? 1 : 0)) * 31) + (this.f1615eC ? 1 : 0)) * 31) + this.f1617eE.hashCode()) * 31) + Arrays.hashCode(this.f1618eF);
        }
    }

    /* renamed from: com.applovin.exoplayer2.ab$a */
    public static final class a {

        /* renamed from: ed */
        public final Uri f1589ed;

        /* renamed from: ee */
        public final Object f1590ee;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f1589ed.equals(aVar.f1589ed) && C1392ai.m5926r(this.f1590ee, aVar.f1590ee);
        }

        public int hashCode() {
            int hashCode = this.f1589ed.hashCode() * 31;
            Object obj = this.f1590ee;
            return hashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* renamed from: com.applovin.exoplayer2.ab$f */
    public static final class f {

        /* renamed from: eL */
        public final d f1641eL;

        /* renamed from: ef */
        public final Uri f1642ef;

        /* renamed from: eg */
        public final String f1643eg;

        /* renamed from: en */
        public final List<Object> f1644en;

        /* renamed from: eo */
        public final String f1645eo;

        /* renamed from: ep */
        public final List<Object> f1646ep;

        /* renamed from: eq */
        public final a f1647eq;

        /* renamed from: er */
        public final Object f1648er;

        private f(Uri uri, String str, d dVar, a aVar, List<Object> list, String str2, List<Object> list2, Object obj) {
            this.f1642ef = uri;
            this.f1643eg = str;
            this.f1641eL = dVar;
            this.f1647eq = aVar;
            this.f1644en = list;
            this.f1645eo = str2;
            this.f1646ep = list2;
            this.f1648er = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f1642ef.equals(fVar.f1642ef) && C1392ai.m5926r(this.f1643eg, fVar.f1643eg) && C1392ai.m5926r(this.f1641eL, fVar.f1641eL) && C1392ai.m5926r(this.f1647eq, fVar.f1647eq) && this.f1644en.equals(fVar.f1644en) && C1392ai.m5926r(this.f1645eo, fVar.f1645eo) && this.f1646ep.equals(fVar.f1646ep) && C1392ai.m5926r(this.f1648er, fVar.f1648er);
        }

        public int hashCode() {
            int hashCode = this.f1642ef.hashCode() * 31;
            String str = this.f1643eg;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            d dVar = this.f1641eL;
            int hashCode3 = (hashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
            a aVar = this.f1647eq;
            int hashCode4 = (((hashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31) + this.f1644en.hashCode()) * 31;
            String str2 = this.f1645eo;
            int hashCode5 = (((hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f1646ep.hashCode()) * 31;
            Object obj = this.f1648er;
            return hashCode5 + (obj != null ? obj.hashCode() : 0);
        }
    }

    /* renamed from: com.applovin.exoplayer2.ab$e */
    public static final class e implements InterfaceC1211g {

        /* renamed from: aE */
        public final float f1631aE;

        /* renamed from: aF */
        public final float f1632aF;

        /* renamed from: eI */
        public final long f1633eI;

        /* renamed from: eJ */
        public final long f1634eJ;

        /* renamed from: eK */
        public final long f1635eK;

        /* renamed from: eH */
        public static final e f1630eH = new a().m2482ca();

        /* renamed from: br */
        public static final InterfaceC1211g.a<e> f1629br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ab$e$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                C0884ab.e m2474f;
                m2474f = C0884ab.e.m2474f(bundle);
                return m2474f;
            }
        };

        /* renamed from: com.applovin.exoplayer2.ab$e$a */
        public static final class a {

            /* renamed from: aE */
            private float f1636aE;

            /* renamed from: aF */
            private float f1637aF;

            /* renamed from: eI */
            private long f1638eI;

            /* renamed from: eJ */
            private long f1639eJ;

            /* renamed from: eK */
            private long f1640eK;

            public a() {
                this.f1638eI = C7963C.TIME_UNSET;
                this.f1639eJ = C7963C.TIME_UNSET;
                this.f1640eK = C7963C.TIME_UNSET;
                this.f1637aF = -3.4028235E38f;
                this.f1636aE = -3.4028235E38f;
            }

            private a(e eVar) {
                this.f1638eI = eVar.f1633eI;
                this.f1639eJ = eVar.f1634eJ;
                this.f1640eK = eVar.f1635eK;
                this.f1637aF = eVar.f1632aF;
                this.f1636aE = eVar.f1631aE;
            }

            /* renamed from: ca */
            public e m2482ca() {
                return new e(this);
            }
        }

        private e(a aVar) {
            this(aVar.f1638eI, aVar.f1639eJ, aVar.f1640eK, aVar.f1637aF, aVar.f1636aE);
        }

        @Deprecated
        public e(long j2, long j3, long j4, float f2, float f3) {
            this.f1633eI = j2;
            this.f1634eJ = j3;
            this.f1635eK = j4;
            this.f1632aF = f2;
            this.f1631aE = f3;
        }

        /* renamed from: bZ */
        public a m2476bZ() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f1633eI == eVar.f1633eI && this.f1634eJ == eVar.f1634eJ && this.f1635eK == eVar.f1635eK && this.f1632aF == eVar.f1632aF && this.f1631aE == eVar.f1631aE;
        }

        public int hashCode() {
            long j2 = this.f1633eI;
            long j3 = this.f1634eJ;
            int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f1635eK;
            int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            float f2 = this.f1632aF;
            int floatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.f1631aE;
            return floatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f */
        public static /* synthetic */ e m2474f(Bundle bundle) {
            return new e(bundle.getLong(m2475t(0), C7963C.TIME_UNSET), bundle.getLong(m2475t(1), C7963C.TIME_UNSET), bundle.getLong(m2475t(2), C7963C.TIME_UNSET), bundle.getFloat(m2475t(3), -3.4028235E38f), bundle.getFloat(m2475t(4), -3.4028235E38f));
        }

        /* renamed from: t */
        private static String m2475t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    /* renamed from: com.applovin.exoplayer2.ab$c */
    public static final class c implements InterfaceC1211g {

        /* renamed from: br */
        public static final InterfaceC1211g.a<c> f1607br = new InterfaceC1211g.a() { // from class: com.applovin.exoplayer2.ab$c$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.InterfaceC1211g.a
            public final InterfaceC1211g fromBundle(Bundle bundle) {
                C0884ab.c m2460e;
                m2460e = C0884ab.c.m2460e(bundle);
                return m2460e;
            }
        };

        /* renamed from: et */
        public final long f1608et;

        /* renamed from: eu */
        public final long f1609eu;

        /* renamed from: ev */
        public final boolean f1610ev;

        /* renamed from: ew */
        public final boolean f1611ew;

        /* renamed from: ex */
        public final boolean f1612ex;

        private c(long j2, long j3, boolean z, boolean z2, boolean z3) {
            this.f1608et = j2;
            this.f1609eu = j3;
            this.f1610ev = z;
            this.f1611ew = z2;
            this.f1612ex = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f1608et == cVar.f1608et && this.f1609eu == cVar.f1609eu && this.f1610ev == cVar.f1610ev && this.f1611ew == cVar.f1611ew && this.f1612ex == cVar.f1612ex;
        }

        public int hashCode() {
            long j2 = this.f1608et;
            int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
            long j3 = this.f1609eu;
            return ((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f1610ev ? 1 : 0)) * 31) + (this.f1611ew ? 1 : 0)) * 31) + (this.f1612ex ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static /* synthetic */ c m2460e(Bundle bundle) {
            return new c(bundle.getLong(m2461t(0), 0L), bundle.getLong(m2461t(1), Long.MIN_VALUE), bundle.getBoolean(m2461t(2), false), bundle.getBoolean(m2461t(3), false), bundle.getBoolean(m2461t(4), false));
        }

        /* renamed from: t */
        private static String m2461t(int i2) {
            return Integer.toString(i2, 36);
        }
    }

    private C0884ab(String str, c cVar, f fVar, e eVar, C0885ac c0885ac) {
        this.f1585dZ = str;
        this.f1586ea = fVar;
        this.f1587eb = eVar;
        this.f1584cb = c0885ac;
        this.f1588ec = cVar;
    }

    /* renamed from: bU */
    public b m2454bU() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0884ab)) {
            return false;
        }
        C0884ab c0884ab = (C0884ab) obj;
        return C1392ai.m5926r(this.f1585dZ, c0884ab.f1585dZ) && this.f1588ec.equals(c0884ab.f1588ec) && C1392ai.m5926r(this.f1586ea, c0884ab.f1586ea) && C1392ai.m5926r(this.f1587eb, c0884ab.f1587eb) && C1392ai.m5926r(this.f1584cb, c0884ab.f1584cb);
    }

    public int hashCode() {
        int hashCode = this.f1585dZ.hashCode() * 31;
        f fVar = this.f1586ea;
        return ((((((hashCode + (fVar != null ? fVar.hashCode() : 0)) * 31) + this.f1587eb.hashCode()) * 31) + this.f1588ec.hashCode()) * 31) + this.f1584cb.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static C0884ab m2452d(Bundle bundle) {
        e fromBundle;
        C0885ac fromBundle2;
        c fromBundle3;
        String str = (String) C1383a.checkNotNull(bundle.getString(m2453t(0), ""));
        Bundle bundle2 = bundle.getBundle(m2453t(1));
        if (bundle2 == null) {
            fromBundle = e.f1630eH;
        } else {
            fromBundle = e.f1629br.fromBundle(bundle2);
        }
        e eVar = fromBundle;
        Bundle bundle3 = bundle.getBundle(m2453t(2));
        if (bundle3 == null) {
            fromBundle2 = C0885ac.f1650eM;
        } else {
            fromBundle2 = C0885ac.f1649br.fromBundle(bundle3);
        }
        C0885ac c0885ac = fromBundle2;
        Bundle bundle4 = bundle.getBundle(m2453t(3));
        if (bundle4 == null) {
            fromBundle3 = new c(0L, Long.MIN_VALUE, false, false, false);
        } else {
            fromBundle3 = c.f1607br.fromBundle(bundle4);
        }
        return new C0884ab(str, fromBundle3, null, eVar, c0885ac);
    }

    /* renamed from: t */
    private static String m2453t(int i2) {
        return Integer.toString(i2, 36);
    }
}
