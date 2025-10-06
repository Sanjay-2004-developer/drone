package com.applovin.exoplayer2;

import android.util.Pair;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.p048h.InterfaceC1287z;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.a */
/* loaded from: classes.dex */
public abstract class AbstractC0880a extends AbstractC0935ba {

    /* renamed from: B */
    private final int f1552B;

    /* renamed from: C */
    private final InterfaceC1287z f1553C;

    /* renamed from: D */
    private final boolean f1554D;

    /* renamed from: c */
    protected abstract int mo2221c(int i2);

    /* renamed from: d */
    protected abstract int mo2224d(int i2);

    /* renamed from: d */
    protected abstract int mo2225d(Object obj);

    /* renamed from: e */
    protected abstract AbstractC0935ba mo2227e(int i2);

    /* renamed from: f */
    protected abstract int mo2228f(int i2);

    /* renamed from: g */
    protected abstract int mo2229g(int i2);

    /* renamed from: h */
    protected abstract Object mo2230h(int i2);

    /* renamed from: a */
    public static Object m2211a(Object obj) {
        return ((Pair) obj).first;
    }

    /* renamed from: b */
    public static Object m2214b(Object obj) {
        return ((Pair) obj).second;
    }

    /* renamed from: a */
    public static Object m2212a(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    public AbstractC0880a(boolean z, InterfaceC1287z interfaceC1287z) {
        this.f1554D = z;
        this.f1553C = interfaceC1287z;
        this.f1552B = interfaceC1287z.mo5137lG();
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: a */
    public int mo2215a(int i2, int i3, boolean z) {
        if (this.f1554D) {
            if (i3 == 1) {
                i3 = 2;
            }
            z = false;
        }
        int mo2224d = mo2224d(i2);
        int mo2229g = mo2229g(mo2224d);
        int mo2215a = mo2227e(mo2224d).mo2215a(i2 - mo2229g, i3 != 2 ? i3 : 0, z);
        if (mo2215a != -1) {
            return mo2229g + mo2215a;
        }
        int m2210a = m2210a(mo2224d, z);
        while (m2210a != -1 && mo2227e(m2210a).isEmpty()) {
            m2210a = m2210a(m2210a, z);
        }
        if (m2210a != -1) {
            return mo2229g(m2210a) + mo2227e(m2210a).mo2226d(z);
        }
        if (i3 == 2) {
            return mo2226d(z);
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: b */
    public int mo2219b(int i2, int i3, boolean z) {
        if (this.f1554D) {
            if (i3 == 1) {
                i3 = 2;
            }
            z = false;
        }
        int mo2224d = mo2224d(i2);
        int mo2229g = mo2229g(mo2224d);
        int mo2219b = mo2227e(mo2224d).mo2219b(i2 - mo2229g, i3 != 2 ? i3 : 0, z);
        if (mo2219b != -1) {
            return mo2229g + mo2219b;
        }
        int m2213b = m2213b(mo2224d, z);
        while (m2213b != -1 && mo2227e(m2213b).isEmpty()) {
            m2213b = m2213b(m2213b, z);
        }
        if (m2213b != -1) {
            return mo2229g(m2213b) + mo2227e(m2213b).mo2223c(z);
        }
        if (i3 == 2) {
            return mo2223c(z);
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: c */
    public int mo2223c(boolean z) {
        int i2 = this.f1552B;
        if (i2 == 0) {
            return -1;
        }
        if (this.f1554D) {
            z = false;
        }
        int mo5138lH = z ? this.f1553C.mo5138lH() : i2 - 1;
        while (mo2227e(mo5138lH).isEmpty()) {
            mo5138lH = m2213b(mo5138lH, z);
            if (mo5138lH == -1) {
                return -1;
            }
        }
        return mo2229g(mo5138lH) + mo2227e(mo5138lH).mo2223c(z);
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: d */
    public int mo2226d(boolean z) {
        if (this.f1552B == 0) {
            return -1;
        }
        if (this.f1554D) {
            z = false;
        }
        int mo5139lI = z ? this.f1553C.mo5139lI() : 0;
        while (mo2227e(mo5139lI).isEmpty()) {
            mo5139lI = m2210a(mo5139lI, z);
            if (mo5139lI == -1) {
                return -1;
            }
        }
        return mo2229g(mo5139lI) + mo2227e(mo5139lI).mo2226d(z);
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: a */
    public final AbstractC0935ba.c mo2218a(int i2, AbstractC0935ba.c cVar, long j2) {
        int mo2224d = mo2224d(i2);
        int mo2229g = mo2229g(mo2224d);
        int mo2228f = mo2228f(mo2224d);
        mo2227e(mo2224d).mo2218a(i2 - mo2229g, cVar, j2);
        Object mo2230h = mo2230h(mo2224d);
        if (!AbstractC0935ba.c.f2237iF.equals(cVar.f2240ch)) {
            mo2230h = m2212a(mo2230h, cVar.f2240ch);
        }
        cVar.f2240ch = mo2230h;
        cVar.f2253iQ += mo2228f;
        cVar.f2254iR += mo2228f;
        return cVar;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: a */
    public final AbstractC0935ba.a mo2217a(Object obj, AbstractC0935ba.a aVar) {
        Object m2211a = m2211a(obj);
        Object m2214b = m2214b(obj);
        int mo2225d = mo2225d(m2211a);
        int mo2229g = mo2229g(mo2225d);
        mo2227e(mo2225d).mo2217a(m2214b, aVar);
        aVar.f2225cN += mo2229g;
        aVar.f2226ch = obj;
        return aVar;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: a */
    public final AbstractC0935ba.a mo2216a(int i2, AbstractC0935ba.a aVar, boolean z) {
        int mo2221c = mo2221c(i2);
        int mo2229g = mo2229g(mo2221c);
        mo2227e(mo2221c).mo2216a(i2 - mo2228f(mo2221c), aVar, z);
        aVar.f2225cN += mo2229g;
        if (z) {
            aVar.f2226ch = m2212a(mo2230h(mo2221c), C1383a.checkNotNull(aVar.f2226ch));
        }
        return aVar;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: c */
    public final int mo2222c(Object obj) {
        int mo2222c;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object m2211a = m2211a(obj);
        Object m2214b = m2214b(obj);
        int mo2225d = mo2225d(m2211a);
        if (mo2225d == -1 || (mo2222c = mo2227e(mo2225d).mo2222c(m2214b)) == -1) {
            return -1;
        }
        return mo2228f(mo2225d) + mo2222c;
    }

    @Override // com.applovin.exoplayer2.AbstractC0935ba
    /* renamed from: b */
    public final Object mo2220b(int i2) {
        int mo2221c = mo2221c(i2);
        return m2212a(mo2230h(mo2221c), mo2227e(mo2221c).mo2220b(i2 - mo2228f(mo2221c)));
    }

    /* renamed from: a */
    private int m2210a(int i2, boolean z) {
        if (z) {
            return this.f1553C.mo5135dV(i2);
        }
        if (i2 < this.f1552B - 1) {
            return i2 + 1;
        }
        return -1;
    }

    /* renamed from: b */
    private int m2213b(int i2, boolean z) {
        if (z) {
            return this.f1553C.mo5136dW(i2);
        }
        if (i2 > 0) {
            return i2 - 1;
        }
        return -1;
    }
}
