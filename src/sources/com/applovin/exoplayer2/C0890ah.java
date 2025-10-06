package com.applovin.exoplayer2;

import android.os.Handler;
import com.applovin.exoplayer2.p022a.C0881a;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p048h.C1271j;
import com.applovin.exoplayer2.p048h.C1272k;
import com.applovin.exoplayer2.p048h.C1273l;
import com.applovin.exoplayer2.p048h.C1274m;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1278q;
import com.applovin.exoplayer2.p048h.InterfaceC1287z;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.applovin.exoplayer2.ah */
/* loaded from: classes.dex */
final class C0890ah {

    /* renamed from: fW */
    private final d f1755fW;

    /* renamed from: fX */
    private final InterfaceC1278q.a f1756fX;

    /* renamed from: fY */
    private final InterfaceC1070g.a f1757fY;

    /* renamed from: fZ */
    private final HashMap<c, b> f1758fZ;

    /* renamed from: ga */
    private final Set<c> f1759ga;

    /* renamed from: gb */
    private boolean f1760gb;

    /* renamed from: gc */
    private InterfaceC1355aa f1761gc;

    /* renamed from: C */
    private InterfaceC1287z f1751C = new InterfaceC1287z.a(0);

    /* renamed from: fU */
    private final IdentityHashMap<InterfaceC1275n, c> f1753fU = new IdentityHashMap<>();

    /* renamed from: fV */
    private final Map<Object, c> f1754fV = new HashMap();

    /* renamed from: cM */
    private final List<c> f1752cM = new ArrayList();

    /* renamed from: com.applovin.exoplayer2.ah$d */
    public interface d {
        /* renamed from: bi */
        void mo2643bi();
    }

    public C0890ah(d dVar, C0881a c0881a, Handler handler) {
        this.f1755fW = dVar;
        InterfaceC1278q.a aVar = new InterfaceC1278q.a();
        this.f1756fX = aVar;
        InterfaceC1070g.a aVar2 = new InterfaceC1070g.a();
        this.f1757fY = aVar2;
        this.f1758fZ = new HashMap<>();
        this.f1759ga = new HashSet();
        if (c0881a != null) {
            aVar.m5011a(handler, c0881a);
            aVar2.m3750a(handler, c0881a);
        }
    }

    /* renamed from: a */
    public AbstractC0935ba m2632a(List<c> list, InterfaceC1287z interfaceC1287z) {
        m2625d(0, this.f1752cM.size());
        return m2631a(this.f1752cM.size(), list, interfaceC1287z);
    }

    /* renamed from: a */
    public AbstractC0935ba m2631a(int i2, List<c> list, InterfaceC1287z interfaceC1287z) {
        if (!list.isEmpty()) {
            this.f1751C = interfaceC1287z;
            for (int i3 = i2; i3 < list.size() + i2; i3++) {
                c cVar = list.get(i3 - i2);
                if (i3 > 0) {
                    c cVar2 = this.f1752cM.get(i3 - 1);
                    cVar.m2642U(cVar2.f1772gk + cVar2.f1770gi.m4994bf().mo2748cP());
                } else {
                    cVar.m2642U(0);
                }
                m2627e(i3, cVar.f1770gi.m4994bf().mo2748cP());
                this.f1752cM.add(i3, cVar);
                this.f1754fV.put(cVar.f1769ch, cVar);
                if (this.f1760gb) {
                    m2623c(cVar);
                    if (this.f1753fU.isEmpty()) {
                        this.f1759ga.add(cVar);
                    } else {
                        m2622b(cVar);
                    }
                }
            }
        }
        return m2639cy();
    }

    /* renamed from: c */
    public AbstractC0935ba m2636c(int i2, int i3, InterfaceC1287z interfaceC1287z) {
        C1383a.checkArgument(i2 >= 0 && i2 <= i3 && i3 <= m2638cx());
        this.f1751C = interfaceC1287z;
        m2625d(i2, i3);
        return m2639cy();
    }

    /* renamed from: a */
    public AbstractC0935ba m2630a(int i2, int i3, int i4, InterfaceC1287z interfaceC1287z) {
        C1383a.checkArgument(i2 >= 0 && i2 <= i3 && i3 <= m2638cx() && i4 >= 0);
        this.f1751C = interfaceC1287z;
        if (i2 == i3 || i2 == i4) {
            return m2639cy();
        }
        int min = Math.min(i2, i4);
        int max = Math.max(((i3 - i2) + i4) - 1, i3 - 1);
        int i5 = this.f1752cM.get(min).f1772gk;
        C1392ai.m5866a(this.f1752cM, i2, i3, i4);
        while (min <= max) {
            c cVar = this.f1752cM.get(min);
            cVar.f1772gk = i5;
            i5 += cVar.f1770gi.m4994bf().mo2748cP();
            min++;
        }
        return m2639cy();
    }

    /* renamed from: cw */
    public boolean m2637cw() {
        return this.f1760gb;
    }

    /* renamed from: cx */
    public int m2638cx() {
        return this.f1752cM.size();
    }

    /* renamed from: b */
    public AbstractC0935ba m2635b(InterfaceC1287z interfaceC1287z) {
        int m2638cx = m2638cx();
        if (interfaceC1287z.mo5137lG() != m2638cx) {
            interfaceC1287z = interfaceC1287z.mo5140lJ().mo5133E(0, m2638cx);
        }
        this.f1751C = interfaceC1287z;
        return m2639cy();
    }

    /* renamed from: a */
    public void m2634a(InterfaceC1355aa interfaceC1355aa) {
        C1383a.checkState(!this.f1760gb);
        this.f1761gc = interfaceC1355aa;
        for (int i2 = 0; i2 < this.f1752cM.size(); i2++) {
            c cVar = this.f1752cM.get(i2);
            m2623c(cVar);
            this.f1759ga.add(cVar);
        }
        this.f1760gb = true;
    }

    /* renamed from: a */
    public InterfaceC1275n m2633a(InterfaceC1277p.a aVar, InterfaceC1357b interfaceC1357b, long j2) {
        Object m2628f = m2628f(aVar.f4206gM);
        InterfaceC1277p.a mo5001G = aVar.mo5001G(m2629g(aVar.f4206gM));
        c cVar = (c) C1383a.checkNotNull(this.f1754fV.get(m2628f));
        m2617a(cVar);
        cVar.f1771gj.add(mo5001G);
        C1272k mo4992a = cVar.f1770gi.mo4992a(mo5001G, interfaceC1357b, j2);
        this.f1753fU.put(mo4992a, cVar);
        m2624cz();
        return mo4992a;
    }

    /* renamed from: f */
    public void m2640f(InterfaceC1275n interfaceC1275n) {
        c cVar = (c) C1383a.checkNotNull(this.f1753fU.remove(interfaceC1275n));
        cVar.f1770gi.mo4995f(interfaceC1275n);
        cVar.f1771gj.remove(((C1272k) interfaceC1275n).f4181fE);
        if (!this.f1753fU.isEmpty()) {
            m2624cz();
        }
        m2626d(cVar);
    }

    public void release() {
        for (b bVar : this.f1758fZ.values()) {
            try {
                bVar.f1766gf.mo4891c(bVar.f1767gg);
            } catch (RuntimeException e2) {
                C1409q.m5997c("MediaSourceList", "Failed to release child source.", e2);
            }
            bVar.f1766gf.mo4887a(bVar.f1768gh);
            bVar.f1766gf.mo4895f(bVar.f1768gh);
        }
        this.f1758fZ.clear();
        this.f1759ga.clear();
        this.f1760gb = false;
    }

    /* renamed from: cy */
    public AbstractC0935ba m2639cy() {
        if (this.f1752cM.isEmpty()) {
            return AbstractC0935ba.f2223iw;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f1752cM.size(); i3++) {
            c cVar = this.f1752cM.get(i3);
            cVar.f1772gk = i2;
            i2 += cVar.f1770gi.m4994bf().mo2748cP();
        }
        return new C0898ap(this.f1752cM, this.f1751C);
    }

    /* renamed from: a */
    private void m2617a(c cVar) {
        this.f1759ga.add(cVar);
        b bVar = this.f1758fZ.get(cVar);
        if (bVar != null) {
            bVar.f1766gf.mo4885a(bVar.f1767gg);
        }
    }

    /* renamed from: cz */
    private void m2624cz() {
        Iterator<c> it = this.f1759ga.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f1771gj.isEmpty()) {
                m2622b(next);
                it.remove();
            }
        }
    }

    /* renamed from: b */
    private void m2622b(c cVar) {
        b bVar = this.f1758fZ.get(cVar);
        if (bVar != null) {
            bVar.f1766gf.mo4889b(bVar.f1767gg);
        }
    }

    /* renamed from: d */
    private void m2625d(int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            c remove = this.f1752cM.remove(i4);
            this.f1754fV.remove(remove.f1769ch);
            m2627e(i4, -remove.f1770gi.m4994bf().mo2748cP());
            remove.f1773gl = true;
            if (this.f1760gb) {
                m2626d(remove);
            }
        }
    }

    /* renamed from: e */
    private void m2627e(int i2, int i3) {
        while (i2 < this.f1752cM.size()) {
            this.f1752cM.get(i2).f1772gk += i3;
            i2++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static InterfaceC1277p.a m2614a(c cVar, InterfaceC1277p.a aVar) {
        for (int i2 = 0; i2 < cVar.f1771gj.size(); i2++) {
            if (cVar.f1771gj.get(i2).f4204LL == aVar.f4204LL) {
                return aVar.mo5001G(m2616a(cVar, aVar.f4206gM));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static int m2613a(c cVar, int i2) {
        return i2 + cVar.f1772gk;
    }

    /* renamed from: c */
    private void m2623c(c cVar) {
        C1273l c1273l = cVar.f1770gi;
        InterfaceC1277p.b bVar = new InterfaceC1277p.b() { // from class: com.applovin.exoplayer2.ah$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p048h.InterfaceC1277p.b
            public final void onSourceInfoRefreshed(InterfaceC1277p interfaceC1277p, AbstractC0935ba abstractC0935ba) {
                C0890ah.this.m2618a(interfaceC1277p, abstractC0935ba);
            }
        };
        a aVar = new a(cVar);
        this.f1758fZ.put(cVar, new b(c1273l, bVar, aVar));
        c1273l.mo4884a(C1392ai.m5919pY(), aVar);
        c1273l.mo4888b(C1392ai.m5919pY(), aVar);
        c1273l.mo4886a(bVar, this.f1761gc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2618a(InterfaceC1277p interfaceC1277p, AbstractC0935ba abstractC0935ba) {
        this.f1755fW.mo2643bi();
    }

    /* renamed from: d */
    private void m2626d(c cVar) {
        if (cVar.f1773gl && cVar.f1771gj.isEmpty()) {
            b bVar = (b) C1383a.checkNotNull(this.f1758fZ.remove(cVar));
            bVar.f1766gf.mo4891c(bVar.f1767gg);
            bVar.f1766gf.mo4887a(bVar.f1768gh);
            bVar.f1766gf.mo4895f(bVar.f1768gh);
            this.f1759ga.remove(cVar);
        }
    }

    /* renamed from: f */
    private static Object m2628f(Object obj) {
        return C0898ap.m2211a(obj);
    }

    /* renamed from: g */
    private static Object m2629g(Object obj) {
        return C0898ap.m2214b(obj);
    }

    /* renamed from: a */
    private static Object m2616a(c cVar, Object obj) {
        return C0898ap.m2212a(cVar.f1769ch, obj);
    }

    /* renamed from: com.applovin.exoplayer2.ah$c */
    static final class c implements InterfaceC0889ag {

        /* renamed from: gi */
        public final C1273l f1770gi;

        /* renamed from: gk */
        public int f1772gk;

        /* renamed from: gl */
        public boolean f1773gl;

        /* renamed from: gj */
        public final List<InterfaceC1277p.a> f1771gj = new ArrayList();

        /* renamed from: ch */
        public final Object f1769ch = new Object();

        public c(InterfaceC1277p interfaceC1277p, boolean z) {
            this.f1770gi = new C1273l(interfaceC1277p, z);
        }

        /* renamed from: U */
        public void m2642U(int i2) {
            this.f1772gk = i2;
            this.f1773gl = false;
            this.f1771gj.clear();
        }

        @Override // com.applovin.exoplayer2.InterfaceC0889ag
        /* renamed from: be */
        public Object mo2611be() {
            return this.f1769ch;
        }

        @Override // com.applovin.exoplayer2.InterfaceC0889ag
        /* renamed from: bf */
        public AbstractC0935ba mo2612bf() {
            return this.f1770gi.m4994bf();
        }
    }

    /* renamed from: com.applovin.exoplayer2.ah$b */
    private static final class b {

        /* renamed from: gf */
        public final InterfaceC1277p f1766gf;

        /* renamed from: gg */
        public final InterfaceC1277p.b f1767gg;

        /* renamed from: gh */
        public final a f1768gh;

        public b(InterfaceC1277p interfaceC1277p, InterfaceC1277p.b bVar, a aVar) {
            this.f1766gf = interfaceC1277p;
            this.f1767gg = bVar;
            this.f1768gh = aVar;
        }
    }

    /* renamed from: com.applovin.exoplayer2.ah$a */
    private final class a implements InterfaceC1070g, InterfaceC1278q {

        /* renamed from: fX */
        private InterfaceC1278q.a f1762fX;

        /* renamed from: fY */
        private InterfaceC1070g.a f1763fY;

        /* renamed from: gd */
        private final c f1764gd;

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: g */
        public /* synthetic */ void mo2353g(int i2, InterfaceC1277p.a aVar) {
            InterfaceC1070g.CC.$default$g(this, i2, aVar);
        }

        public a(c cVar) {
            this.f1762fX = C0890ah.this.f1756fX;
            this.f1763fY = C0890ah.this.f1757fY;
            this.f1764gd = cVar;
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: a */
        public void mo2299a(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
            if (m2641e(i2, aVar)) {
                this.f1762fX.m5014a(c1271j, c1274m);
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: b */
        public void mo2327b(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
            if (m2641e(i2, aVar)) {
                this.f1762fX.m5019b(c1271j, c1274m);
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: c */
        public void mo2336c(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m) {
            if (m2641e(i2, aVar)) {
                this.f1762fX.m5022c(c1271j, c1274m);
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: a */
        public void mo2300a(int i2, InterfaceC1277p.a aVar, C1271j c1271j, C1274m c1274m, IOException iOException, boolean z) {
            if (m2641e(i2, aVar)) {
                this.f1762fX.m5015a(c1271j, c1274m, iOException, z);
            }
        }

        @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
        /* renamed from: a */
        public void mo2301a(int i2, InterfaceC1277p.a aVar, C1274m c1274m) {
            if (m2641e(i2, aVar)) {
                this.f1762fX.m5020b(c1274m);
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: a */
        public void mo2298a(int i2, InterfaceC1277p.a aVar, int i3) {
            if (m2641e(i2, aVar)) {
                this.f1763fY.m3752bF(i3);
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: a */
        public void mo2297a(int i2, InterfaceC1277p.a aVar) {
            if (m2641e(i2, aVar)) {
                this.f1763fY.m3754hG();
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: a */
        public void mo2302a(int i2, InterfaceC1277p.a aVar, Exception exc) {
            if (m2641e(i2, aVar)) {
                this.f1763fY.m3758j(exc);
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: b */
        public void mo2326b(int i2, InterfaceC1277p.a aVar) {
            if (m2641e(i2, aVar)) {
                this.f1763fY.m3755hH();
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: c */
        public void mo2335c(int i2, InterfaceC1277p.a aVar) {
            if (m2641e(i2, aVar)) {
                this.f1763fY.m3756hI();
            }
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
        /* renamed from: d */
        public void mo2342d(int i2, InterfaceC1277p.a aVar) {
            if (m2641e(i2, aVar)) {
                this.f1763fY.m3757hJ();
            }
        }

        /* renamed from: e */
        private boolean m2641e(int i2, InterfaceC1277p.a aVar) {
            InterfaceC1277p.a aVar2;
            if (aVar != null) {
                aVar2 = C0890ah.m2614a(this.f1764gd, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int m2613a = C0890ah.m2613a(this.f1764gd, i2);
            if (this.f1762fX.f4210cN != m2613a || !C1392ai.m5926r(this.f1762fX.f4211jj, aVar2)) {
                this.f1762fX = C0890ah.this.f1756fX.m5017b(m2613a, aVar2, 0L);
            }
            if (this.f1763fY.f2692cN == m2613a && C1392ai.m5926r(this.f1763fY.f2693jj, aVar2)) {
                return true;
            }
            this.f1763fY = C0890ah.this.f1757fY.m3753h(m2613a, aVar2);
            return true;
        }
    }
}
