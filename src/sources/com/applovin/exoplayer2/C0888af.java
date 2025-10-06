package com.applovin.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p022a.C0881a;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p061j.AbstractC1351j;
import com.applovin.exoplayer2.p061j.C1352k;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.af */
/* loaded from: classes.dex */
final class C0888af {

    /* renamed from: bM */
    private final C0881a f1740bM;

    /* renamed from: bS */
    private int f1741bS;

    /* renamed from: bT */
    private boolean f1742bT;

    /* renamed from: fM */
    private final Handler f1743fM;

    /* renamed from: fN */
    private long f1744fN;

    /* renamed from: fO */
    private C0886ad f1745fO;

    /* renamed from: fP */
    private C0886ad f1746fP;

    /* renamed from: fQ */
    private C0886ad f1747fQ;

    /* renamed from: fR */
    private int f1748fR;

    /* renamed from: fS */
    private Object f1749fS;

    /* renamed from: fT */
    private long f1750fT;

    /* renamed from: bI */
    private final AbstractC0935ba.a f1739bI = new AbstractC0935ba.a();

    /* renamed from: U */
    private final AbstractC0935ba.c f1738U = new AbstractC0935ba.c();

    /* renamed from: f */
    private boolean m2594f(long j2, long j3) {
        return j2 == C7963C.TIME_UNSET || j2 == j3;
    }

    public C0888af(C0881a c0881a, Handler handler) {
        this.f1740bM = c0881a;
        this.f1743fM = handler;
    }

    /* renamed from: a */
    public boolean m2598a(AbstractC0935ba abstractC0935ba, int i2) {
        this.f1741bS = i2;
        return m2590b(abstractC0935ba);
    }

    /* renamed from: b */
    public boolean m2602b(AbstractC0935ba abstractC0935ba, boolean z) {
        this.f1742bT = z;
        return m2590b(abstractC0935ba);
    }

    /* renamed from: e */
    public boolean m2609e(InterfaceC1275n interfaceC1275n) {
        C0886ad c0886ad = this.f1747fQ;
        return c0886ad != null && c0886ad.f1722ft == interfaceC1275n;
    }

    /* renamed from: t */
    public void m2610t(long j2) {
        C0886ad c0886ad = this.f1747fQ;
        if (c0886ad != null) {
            c0886ad.m2575t(j2);
        }
    }

    /* renamed from: cp */
    public boolean m2603cp() {
        C0886ad c0886ad = this.f1747fQ;
        return c0886ad == null || (!c0886ad.f1726fx.f1737fL && this.f1747fQ.m2565cf() && this.f1747fQ.f1726fx.f1733fH != C7963C.TIME_UNSET && this.f1748fR < 100);
    }

    /* renamed from: a */
    public C0887ae m2596a(long j2, C0894al c0894al) {
        if (this.f1747fQ == null) {
            return m2593e(c0894al);
        }
        return m2581a(c0894al.f1784ci, this.f1747fQ, j2);
    }

    /* renamed from: a */
    public C0886ad m2595a(InterfaceC0901as[] interfaceC0901asArr, AbstractC1351j abstractC1351j, InterfaceC1357b interfaceC1357b, C0890ah c0890ah, C0887ae c0887ae, C1352k c1352k) {
        long m2563cd;
        C0886ad c0886ad = this.f1747fQ;
        if (c0886ad == null) {
            m2563cd = (!c0887ae.f1730fE.m5002la() || c0887ae.f1729de == C7963C.TIME_UNSET) ? 0L : c0887ae.f1729de;
        } else {
            m2563cd = (c0886ad.m2563cd() + this.f1747fQ.f1726fx.f1733fH) - c0887ae.f1731fF;
        }
        C0886ad c0886ad2 = new C0886ad(interfaceC0901asArr, m2563cd, abstractC1351j, interfaceC1357b, c0890ah, c0887ae, c1352k);
        C0886ad c0886ad3 = this.f1747fQ;
        if (c0886ad3 != null) {
            c0886ad3.m2561a(c0886ad2);
        } else {
            this.f1745fO = c0886ad2;
            this.f1746fP = c0886ad2;
        }
        this.f1749fS = null;
        this.f1747fQ = c0886ad2;
        this.f1748fR++;
        m2592cv();
        return c0886ad2;
    }

    /* renamed from: cq */
    public C0886ad m2604cq() {
        return this.f1747fQ;
    }

    /* renamed from: cr */
    public C0886ad m2605cr() {
        return this.f1745fO;
    }

    /* renamed from: cs */
    public C0886ad m2606cs() {
        return this.f1746fP;
    }

    /* renamed from: ct */
    public C0886ad m2607ct() {
        C0886ad c0886ad = this.f1746fP;
        C1383a.checkState((c0886ad == null || c0886ad.m2568ci() == null) ? false : true);
        this.f1746fP = this.f1746fP.m2568ci();
        m2592cv();
        return this.f1746fP;
    }

    /* renamed from: cu */
    public C0886ad m2608cu() {
        C0886ad c0886ad = this.f1745fO;
        if (c0886ad == null) {
            return null;
        }
        if (c0886ad == this.f1746fP) {
            this.f1746fP = c0886ad.m2568ci();
        }
        this.f1745fO.release();
        int i2 = this.f1748fR - 1;
        this.f1748fR = i2;
        if (i2 == 0) {
            this.f1747fQ = null;
            this.f1749fS = this.f1745fO.f1715ch;
            this.f1750fT = this.f1745fO.f1726fx.f1730fE.f4204LL;
        }
        this.f1745fO = this.f1745fO.m2568ci();
        m2592cv();
        return this.f1745fO;
    }

    /* renamed from: b */
    public boolean m2601b(C0886ad c0886ad) {
        boolean z = false;
        C1383a.checkState(c0886ad != null);
        if (c0886ad.equals(this.f1747fQ)) {
            return false;
        }
        this.f1747fQ = c0886ad;
        while (c0886ad.m2568ci() != null) {
            c0886ad = c0886ad.m2568ci();
            if (c0886ad == this.f1746fP) {
                this.f1746fP = this.f1745fO;
                z = true;
            }
            c0886ad.release();
            this.f1748fR--;
        }
        this.f1747fQ.m2561a((C0886ad) null);
        m2592cv();
        return z;
    }

    public void clear() {
        if (this.f1748fR == 0) {
            return;
        }
        C0886ad c0886ad = (C0886ad) C1383a.m5792N(this.f1745fO);
        this.f1749fS = c0886ad.f1715ch;
        this.f1750fT = c0886ad.f1726fx.f1730fE.f4204LL;
        while (c0886ad != null) {
            c0886ad.release();
            c0886ad = c0886ad.m2568ci();
        }
        this.f1745fO = null;
        this.f1747fQ = null;
        this.f1746fP = null;
        this.f1748fR = 0;
        m2592cv();
    }

    /* renamed from: a */
    public boolean m2599a(AbstractC0935ba abstractC0935ba, long j2, long j3) {
        C0887ae c0887ae;
        C0886ad c0886ad = this.f1745fO;
        C0886ad c0886ad2 = null;
        while (c0886ad != null) {
            C0887ae c0887ae2 = c0886ad.f1726fx;
            if (c0886ad2 == null) {
                c0887ae = m2597a(abstractC0935ba, c0887ae2);
            } else {
                C0887ae m2581a = m2581a(abstractC0935ba, c0886ad2, j2);
                if (m2581a == null) {
                    return !m2601b(c0886ad2);
                }
                if (!m2587a(c0887ae2, m2581a)) {
                    return !m2601b(c0886ad2);
                }
                c0887ae = m2581a;
            }
            c0886ad.f1726fx = c0887ae.m2578w(c0887ae2.f1729de);
            if (!m2594f(c0887ae2.f1733fH, c0887ae.f1733fH)) {
                c0886ad.m2571cl();
                return (m2601b(c0886ad) || (c0886ad == this.f1746fP && !c0886ad.f1726fx.f1734fI && ((j3 > Long.MIN_VALUE ? 1 : (j3 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j3 > ((c0887ae.f1733fH > C7963C.TIME_UNSET ? 1 : (c0887ae.f1733fH == C7963C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : c0886ad.m2572q(c0887ae.f1733fH)) ? 1 : (j3 == ((c0887ae.f1733fH > C7963C.TIME_UNSET ? 1 : (c0887ae.f1733fH == C7963C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : c0886ad.m2572q(c0887ae.f1733fH)) ? 0 : -1)) >= 0))) ? false : true;
            }
            c0886ad2 = c0886ad;
            c0886ad = c0886ad.m2568ci();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.applovin.exoplayer2.C0887ae m2597a(com.applovin.exoplayer2.AbstractC0935ba r19, com.applovin.exoplayer2.C0887ae r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.applovin.exoplayer2.h.p$a r3 = r2.f1730fE
            boolean r12 = r0.m2589a(r3)
            boolean r13 = r0.m2591b(r1, r3)
            boolean r14 = r0.m2588a(r1, r3, r12)
            com.applovin.exoplayer2.h.p$a r4 = r2.f1730fE
            java.lang.Object r4 = r4.f4206gM
            com.applovin.exoplayer2.ba$a r5 = r0.f1739bI
            r1.mo2217a(r4, r5)
            boolean r1 = r3.m5002la()
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L37
            int r1 = r3.f4205LM
            if (r1 != r4) goto L2e
            goto L37
        L2e:
            com.applovin.exoplayer2.ba$a r1 = r0.f1739bI
            int r7 = r3.f4205LM
            long r7 = r1.m3213al(r7)
            goto L38
        L37:
            r7 = r5
        L38:
            boolean r1 = r3.m5002la()
            if (r1 == 0) goto L4a
            com.applovin.exoplayer2.ba$a r1 = r0.f1739bI
            int r5 = r3.f4207gP
            int r6 = r3.f4208gQ
            long r5 = r1.m3226i(r5, r6)
        L48:
            r9 = r5
            goto L5e
        L4a:
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 == 0) goto L57
            r5 = -9223372036854775808
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r1 != 0) goto L55
            goto L57
        L55:
            r9 = r7
            goto L5e
        L57:
            com.applovin.exoplayer2.ba$a r1 = r0.f1739bI
            long r5 = r1.m3219dd()
            goto L48
        L5e:
            boolean r1 = r3.m5002la()
            if (r1 == 0) goto L6e
            com.applovin.exoplayer2.ba$a r1 = r0.f1739bI
            int r4 = r3.f4207gP
            boolean r1 = r1.m3217ap(r4)
            r11 = r1
            goto L81
        L6e:
            int r1 = r3.f4205LM
            if (r1 == r4) goto L7f
            com.applovin.exoplayer2.ba$a r1 = r0.f1739bI
            int r4 = r3.f4205LM
            boolean r1 = r1.m3217ap(r4)
            if (r1 == 0) goto L7f
            r1 = 1
            r11 = 1
            goto L81
        L7f:
            r1 = 0
            r11 = 0
        L81:
            com.applovin.exoplayer2.ae r15 = new com.applovin.exoplayer2.ae
            long r4 = r2.f1731fF
            long r1 = r2.f1729de
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.C0888af.m2597a(com.applovin.exoplayer2.ba, com.applovin.exoplayer2.ae):com.applovin.exoplayer2.ae");
    }

    /* renamed from: b */
    public InterfaceC1277p.a m2600b(AbstractC0935ba abstractC0935ba, Object obj, long j2) {
        return m2585a(abstractC0935ba, obj, j2, m2579a(abstractC0935ba, obj), this.f1739bI);
    }

    /* renamed from: cv */
    private void m2592cv() {
        if (this.f1740bM != null) {
            final AbstractC0992s.a m3515gc = AbstractC0992s.m3515gc();
            for (C0886ad c0886ad = this.f1745fO; c0886ad != null; c0886ad = c0886ad.m2568ci()) {
                m3515gc.mo3504t(c0886ad.f1726fx.f1730fE);
            }
            C0886ad c0886ad2 = this.f1746fP;
            final InterfaceC1277p.a aVar = c0886ad2 == null ? null : c0886ad2.f1726fx.f1730fE;
            this.f1743fM.post(new Runnable() { // from class: com.applovin.exoplayer2.af$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C0888af.this.m2586a(m3515gc, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2586a(AbstractC0992s.a aVar, InterfaceC1277p.a aVar2) {
        this.f1740bM.m2320a(aVar.m3522gd(), aVar2);
    }

    /* renamed from: a */
    private static InterfaceC1277p.a m2585a(AbstractC0935ba abstractC0935ba, Object obj, long j2, long j3, AbstractC0935ba.a aVar) {
        abstractC0935ba.mo2217a(obj, aVar);
        int m3209A = aVar.m3209A(j2);
        if (m3209A == -1) {
            return new InterfaceC1277p.a(obj, j3, aVar.m3210B(j2));
        }
        return new InterfaceC1277p.a(obj, m3209A, aVar.m3214am(m3209A), j3);
    }

    /* renamed from: a */
    private long m2579a(AbstractC0935ba abstractC0935ba, Object obj) {
        int mo2222c;
        int i2 = abstractC0935ba.mo2217a(obj, this.f1739bI).f2225cN;
        Object obj2 = this.f1749fS;
        if (obj2 != null && (mo2222c = abstractC0935ba.mo2222c(obj2)) != -1 && abstractC0935ba.m3203a(mo2222c, this.f1739bI).f2225cN == i2) {
            return this.f1750fT;
        }
        for (C0886ad c0886ad = this.f1745fO; c0886ad != null; c0886ad = c0886ad.m2568ci()) {
            if (c0886ad.f1715ch.equals(obj)) {
                return c0886ad.f1726fx.f1730fE.f4204LL;
            }
        }
        for (C0886ad c0886ad2 = this.f1745fO; c0886ad2 != null; c0886ad2 = c0886ad2.m2568ci()) {
            int mo2222c2 = abstractC0935ba.mo2222c(c0886ad2.f1715ch);
            if (mo2222c2 != -1 && abstractC0935ba.m3203a(mo2222c2, this.f1739bI).f2225cN == i2) {
                return c0886ad2.f1726fx.f1730fE.f4204LL;
            }
        }
        long j2 = this.f1744fN;
        this.f1744fN = 1 + j2;
        if (this.f1745fO == null) {
            this.f1749fS = obj;
            this.f1750fT = j2;
        }
        return j2;
    }

    /* renamed from: a */
    private boolean m2587a(C0887ae c0887ae, C0887ae c0887ae2) {
        return c0887ae.f1731fF == c0887ae2.f1731fF && c0887ae.f1730fE.equals(c0887ae2.f1730fE);
    }

    /* renamed from: b */
    private boolean m2590b(AbstractC0935ba abstractC0935ba) {
        C0886ad c0886ad = this.f1745fO;
        if (c0886ad == null) {
            return true;
        }
        int mo2222c = abstractC0935ba.mo2222c(c0886ad.f1715ch);
        while (true) {
            mo2222c = abstractC0935ba.m3200a(mo2222c, this.f1739bI, this.f1738U, this.f1741bS, this.f1742bT);
            while (c0886ad.m2568ci() != null && !c0886ad.f1726fx.f1735fJ) {
                c0886ad = c0886ad.m2568ci();
            }
            C0886ad m2568ci = c0886ad.m2568ci();
            if (mo2222c == -1 || m2568ci == null || abstractC0935ba.mo2222c(m2568ci.f1715ch) != mo2222c) {
                break;
            }
            c0886ad = m2568ci;
        }
        boolean m2601b = m2601b(c0886ad);
        c0886ad.f1726fx = m2597a(abstractC0935ba, c0886ad.f1726fx);
        return !m2601b;
    }

    /* renamed from: e */
    private C0887ae m2593e(C0894al c0894al) {
        return m2582a(c0894al.f1784ci, c0894al.f1785dc, c0894al.f1786de, c0894al.f1783cO);
    }

    /* renamed from: a */
    private C0887ae m2581a(AbstractC0935ba abstractC0935ba, C0886ad c0886ad, long j2) {
        long j3;
        C0887ae c0887ae = c0886ad.f1726fx;
        long m2563cd = (c0886ad.m2563cd() + c0887ae.f1733fH) - j2;
        if (c0887ae.f1735fJ) {
            long j4 = 0;
            int m3200a = abstractC0935ba.m3200a(abstractC0935ba.mo2222c(c0887ae.f1730fE.f4206gM), this.f1739bI, this.f1738U, this.f1741bS, this.f1742bT);
            if (m3200a == -1) {
                return null;
            }
            int i2 = abstractC0935ba.mo2216a(m3200a, this.f1739bI, true).f2225cN;
            Object obj = this.f1739bI.f2226ch;
            long j5 = c0887ae.f1730fE.f4204LL;
            if (abstractC0935ba.m3204a(i2, this.f1738U).f2253iQ == m3200a) {
                Pair<Object, Long> m3202a = abstractC0935ba.m3202a(this.f1738U, this.f1739bI, i2, C7963C.TIME_UNSET, Math.max(0L, m2563cd));
                if (m3202a == null) {
                    return null;
                }
                obj = m3202a.first;
                long longValue = ((Long) m3202a.second).longValue();
                C0886ad m2568ci = c0886ad.m2568ci();
                if (m2568ci != null && m2568ci.f1715ch.equals(obj)) {
                    j5 = m2568ci.f1726fx.f1730fE.f4204LL;
                } else {
                    j5 = this.f1744fN;
                    this.f1744fN = 1 + j5;
                }
                j3 = longValue;
                j4 = C7963C.TIME_UNSET;
            } else {
                j3 = 0;
            }
            return m2582a(abstractC0935ba, m2585a(abstractC0935ba, obj, j3, j5, this.f1739bI), j4, j3);
        }
        InterfaceC1277p.a aVar = c0887ae.f1730fE;
        abstractC0935ba.mo2217a(aVar.f4206gM, this.f1739bI);
        if (aVar.m5002la()) {
            int i3 = aVar.f4207gP;
            int m3216ao = this.f1739bI.m3216ao(i3);
            if (m3216ao == -1) {
                return null;
            }
            int m3225h = this.f1739bI.m3225h(i3, aVar.f4208gQ);
            if (m3225h < m3216ao) {
                return m2583a(abstractC0935ba, aVar.f4206gM, i3, m3225h, c0887ae.f1729de, aVar.f4204LL);
            }
            long j6 = c0887ae.f1729de;
            if (j6 == C7963C.TIME_UNSET) {
                AbstractC0935ba.c cVar = this.f1738U;
                AbstractC0935ba.a aVar2 = this.f1739bI;
                Pair<Object, Long> m3202a2 = abstractC0935ba.m3202a(cVar, aVar2, aVar2.f2225cN, C7963C.TIME_UNSET, Math.max(0L, m2563cd));
                if (m3202a2 == null) {
                    return null;
                }
                j6 = ((Long) m3202a2.second).longValue();
            }
            return m2584a(abstractC0935ba, aVar.f4206gM, Math.max(m2580a(abstractC0935ba, aVar.f4206gM, aVar.f4207gP), j6), c0887ae.f1729de, aVar.f4204LL);
        }
        int m3214am = this.f1739bI.m3214am(aVar.f4205LM);
        if (m3214am == this.f1739bI.m3216ao(aVar.f4205LM)) {
            return m2584a(abstractC0935ba, aVar.f4206gM, m2580a(abstractC0935ba, aVar.f4206gM, aVar.f4205LM), c0887ae.f1733fH, aVar.f4204LL);
        }
        return m2583a(abstractC0935ba, aVar.f4206gM, aVar.f4205LM, m3214am, c0887ae.f1733fH, aVar.f4204LL);
    }

    /* renamed from: a */
    private C0887ae m2582a(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar, long j2, long j3) {
        abstractC0935ba.mo2217a(aVar.f4206gM, this.f1739bI);
        if (aVar.m5002la()) {
            return m2583a(abstractC0935ba, aVar.f4206gM, aVar.f4207gP, aVar.f4208gQ, j2, aVar.f4204LL);
        }
        return m2584a(abstractC0935ba, aVar.f4206gM, j3, j2, aVar.f4204LL);
    }

    /* renamed from: a */
    private C0887ae m2583a(AbstractC0935ba abstractC0935ba, Object obj, int i2, int i3, long j2, long j3) {
        InterfaceC1277p.a aVar = new InterfaceC1277p.a(obj, i2, i3, j3);
        long m3226i = abstractC0935ba.mo2217a(aVar.f4206gM, this.f1739bI).m3226i(aVar.f4207gP, aVar.f4208gQ);
        long m3224di = i3 == this.f1739bI.m3214am(i2) ? this.f1739bI.m3224di() : 0L;
        return new C0887ae(aVar, (m3226i == C7963C.TIME_UNSET || m3224di < m3226i) ? m3224di : Math.max(0L, m3226i - 1), j2, C7963C.TIME_UNSET, m3226i, this.f1739bI.m3217ap(aVar.f4207gP), false, false, false);
    }

    /* renamed from: a */
    private C0887ae m2584a(AbstractC0935ba abstractC0935ba, Object obj, long j2, long j3, long j4) {
        long j5 = j2;
        abstractC0935ba.mo2217a(obj, this.f1739bI);
        int m3210B = this.f1739bI.m3210B(j5);
        InterfaceC1277p.a aVar = new InterfaceC1277p.a(obj, j4, m3210B);
        boolean m2589a = m2589a(aVar);
        boolean m2591b = m2591b(abstractC0935ba, aVar);
        boolean m2588a = m2588a(abstractC0935ba, aVar, m2589a);
        boolean z = m3210B != -1 && this.f1739bI.m3217ap(m3210B);
        long m3213al = m3210B != -1 ? this.f1739bI.m3213al(m3210B) : -9223372036854775807L;
        long j6 = (m3213al == C7963C.TIME_UNSET || m3213al == Long.MIN_VALUE) ? this.f1739bI.f2227fH : m3213al;
        if (j6 != C7963C.TIME_UNSET && j5 >= j6) {
            j5 = Math.max(0L, j6 - 1);
        }
        return new C0887ae(aVar, j5, j3, m3213al, j6, z, m2589a, m2591b, m2588a);
    }

    /* renamed from: a */
    private boolean m2589a(InterfaceC1277p.a aVar) {
        return !aVar.m5002la() && aVar.f4205LM == -1;
    }

    /* renamed from: b */
    private boolean m2591b(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar) {
        if (m2589a(aVar)) {
            return abstractC0935ba.m3204a(abstractC0935ba.mo2217a(aVar.f4206gM, this.f1739bI).f2225cN, this.f1738U).f2254iR == abstractC0935ba.mo2222c(aVar.f4206gM);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m2588a(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar, boolean z) {
        int mo2222c = abstractC0935ba.mo2222c(aVar.f4206gM);
        return !abstractC0935ba.m3204a(abstractC0935ba.m3203a(mo2222c, this.f1739bI).f2225cN, this.f1738U).f2250iN && abstractC0935ba.m3205b(mo2222c, this.f1739bI, this.f1738U, this.f1741bS, this.f1742bT) && z;
    }

    /* renamed from: a */
    private long m2580a(AbstractC0935ba abstractC0935ba, Object obj, int i2) {
        abstractC0935ba.mo2217a(obj, this.f1739bI);
        long m3213al = this.f1739bI.m3213al(i2);
        if (m3213al == Long.MIN_VALUE) {
            return this.f1739bI.f2227fH;
        }
        return m3213al + this.f1739bI.m3218aq(i2);
    }
}
