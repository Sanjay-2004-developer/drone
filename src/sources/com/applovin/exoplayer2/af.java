package com.applovin.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.h.p;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
final class af {
    private final com.applovin.exoplayer2.a.a bM;
    private int bS;
    private boolean bT;
    private final Handler fM;
    private long fN;
    private ad fO;
    private ad fP;
    private ad fQ;
    private int fR;
    private Object fS;
    private long fT;
    private final ba.a bI = new ba.a();
    private final ba.c U = new ba.c();

    private boolean f(long j2, long j3) {
        return j2 == C.TIME_UNSET || j2 == j3;
    }

    public af(com.applovin.exoplayer2.a.a aVar, Handler handler) {
        this.bM = aVar;
        this.fM = handler;
    }

    public boolean a(ba baVar, int i2) {
        this.bS = i2;
        return b(baVar);
    }

    public boolean b(ba baVar, boolean z) {
        this.bT = z;
        return b(baVar);
    }

    public boolean e(com.applovin.exoplayer2.h.n nVar) {
        ad adVar = this.fQ;
        return adVar != null && adVar.ft == nVar;
    }

    public void t(long j2) {
        ad adVar = this.fQ;
        if (adVar != null) {
            adVar.t(j2);
        }
    }

    public boolean cp() {
        ad adVar = this.fQ;
        return adVar == null || (!adVar.fx.fL && this.fQ.cf() && this.fQ.fx.fH != C.TIME_UNSET && this.fR < 100);
    }

    public ae a(long j2, al alVar) {
        if (this.fQ == null) {
            return e(alVar);
        }
        return a(alVar.ci, this.fQ, j2);
    }

    public ad a(as[] asVarArr, com.applovin.exoplayer2.j.j jVar, com.applovin.exoplayer2.k.b bVar, ah ahVar, ae aeVar, com.applovin.exoplayer2.j.k kVar) {
        long cd;
        ad adVar = this.fQ;
        if (adVar == null) {
            cd = (!aeVar.fE.la() || aeVar.de == C.TIME_UNSET) ? 0L : aeVar.de;
        } else {
            cd = (adVar.cd() + this.fQ.fx.fH) - aeVar.fF;
        }
        ad adVar2 = new ad(asVarArr, cd, jVar, bVar, ahVar, aeVar, kVar);
        ad adVar3 = this.fQ;
        if (adVar3 != null) {
            adVar3.a(adVar2);
        } else {
            this.fO = adVar2;
            this.fP = adVar2;
        }
        this.fS = null;
        this.fQ = adVar2;
        this.fR++;
        cv();
        return adVar2;
    }

    public ad cq() {
        return this.fQ;
    }

    public ad cr() {
        return this.fO;
    }

    public ad cs() {
        return this.fP;
    }

    public ad ct() {
        ad adVar = this.fP;
        com.applovin.exoplayer2.l.a.checkState((adVar == null || adVar.ci() == null) ? false : true);
        this.fP = this.fP.ci();
        cv();
        return this.fP;
    }

    public ad cu() {
        ad adVar = this.fO;
        if (adVar == null) {
            return null;
        }
        if (adVar == this.fP) {
            this.fP = adVar.ci();
        }
        this.fO.release();
        int i2 = this.fR - 1;
        this.fR = i2;
        if (i2 == 0) {
            this.fQ = null;
            this.fS = this.fO.ch;
            this.fT = this.fO.fx.fE.LL;
        }
        this.fO = this.fO.ci();
        cv();
        return this.fO;
    }

    public boolean b(ad adVar) {
        boolean z = false;
        com.applovin.exoplayer2.l.a.checkState(adVar != null);
        if (adVar.equals(this.fQ)) {
            return false;
        }
        this.fQ = adVar;
        while (adVar.ci() != null) {
            adVar = adVar.ci();
            if (adVar == this.fP) {
                this.fP = this.fO;
                z = true;
            }
            adVar.release();
            this.fR--;
        }
        this.fQ.a((ad) null);
        cv();
        return z;
    }

    public void clear() {
        if (this.fR == 0) {
            return;
        }
        ad adVar = (ad) com.applovin.exoplayer2.l.a.N(this.fO);
        this.fS = adVar.ch;
        this.fT = adVar.fx.fE.LL;
        while (adVar != null) {
            adVar.release();
            adVar = adVar.ci();
        }
        this.fO = null;
        this.fQ = null;
        this.fP = null;
        this.fR = 0;
        cv();
    }

    public boolean a(ba baVar, long j2, long j3) {
        ae aeVar;
        ad adVar = this.fO;
        ad adVar2 = null;
        while (adVar != null) {
            ae aeVar2 = adVar.fx;
            if (adVar2 == null) {
                aeVar = a(baVar, aeVar2);
            } else {
                ae a2 = a(baVar, adVar2, j2);
                if (a2 == null) {
                    return !b(adVar2);
                }
                if (!a(aeVar2, a2)) {
                    return !b(adVar2);
                }
                aeVar = a2;
            }
            adVar.fx = aeVar.w(aeVar2.de);
            if (!f(aeVar2.fH, aeVar.fH)) {
                adVar.cl();
                return (b(adVar) || (adVar == this.fP && !adVar.fx.fI && ((j3 > Long.MIN_VALUE ? 1 : (j3 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j3 > ((aeVar.fH > C.TIME_UNSET ? 1 : (aeVar.fH == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : adVar.q(aeVar.fH)) ? 1 : (j3 == ((aeVar.fH > C.TIME_UNSET ? 1 : (aeVar.fH == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : adVar.q(aeVar.fH)) ? 0 : -1)) >= 0))) ? false : true;
            }
            adVar2 = adVar;
            adVar = adVar.ci();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.applovin.exoplayer2.ae a(com.applovin.exoplayer2.ba r19, com.applovin.exoplayer2.ae r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            com.applovin.exoplayer2.h.p$a r3 = r2.fE
            boolean r12 = r0.a(r3)
            boolean r13 = r0.b(r1, r3)
            boolean r14 = r0.a(r1, r3, r12)
            com.applovin.exoplayer2.h.p$a r4 = r2.fE
            java.lang.Object r4 = r4.gM
            com.applovin.exoplayer2.ba$a r5 = r0.bI
            r1.a(r4, r5)
            boolean r1 = r3.la()
            r4 = -1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L37
            int r1 = r3.LM
            if (r1 != r4) goto L2e
            goto L37
        L2e:
            com.applovin.exoplayer2.ba$a r1 = r0.bI
            int r7 = r3.LM
            long r7 = r1.al(r7)
            goto L38
        L37:
            r7 = r5
        L38:
            boolean r1 = r3.la()
            if (r1 == 0) goto L4a
            com.applovin.exoplayer2.ba$a r1 = r0.bI
            int r5 = r3.gP
            int r6 = r3.gQ
            long r5 = r1.i(r5, r6)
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
            com.applovin.exoplayer2.ba$a r1 = r0.bI
            long r5 = r1.dd()
            goto L48
        L5e:
            boolean r1 = r3.la()
            if (r1 == 0) goto L6e
            com.applovin.exoplayer2.ba$a r1 = r0.bI
            int r4 = r3.gP
            boolean r1 = r1.ap(r4)
            r11 = r1
            goto L81
        L6e:
            int r1 = r3.LM
            if (r1 == r4) goto L7f
            com.applovin.exoplayer2.ba$a r1 = r0.bI
            int r4 = r3.LM
            boolean r1 = r1.ap(r4)
            if (r1 == 0) goto L7f
            r1 = 1
            r11 = 1
            goto L81
        L7f:
            r1 = 0
            r11 = 0
        L81:
            com.applovin.exoplayer2.ae r15 = new com.applovin.exoplayer2.ae
            long r4 = r2.fF
            long r1 = r2.de
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.af.a(com.applovin.exoplayer2.ba, com.applovin.exoplayer2.ae):com.applovin.exoplayer2.ae");
    }

    public p.a b(ba baVar, Object obj, long j2) {
        return a(baVar, obj, j2, a(baVar, obj), this.bI);
    }

    private void cv() {
        if (this.bM != null) {
            final s.a gc = com.applovin.exoplayer2.common.a.s.gc();
            for (ad adVar = this.fO; adVar != null; adVar = adVar.ci()) {
                gc.t(adVar.fx.fE);
            }
            ad adVar2 = this.fP;
            final p.a aVar = adVar2 == null ? null : adVar2.fx.fE;
            this.fM.post(new Runnable() { // from class: com.applovin.exoplayer2.af$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    af.this.a(gc, aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(s.a aVar, p.a aVar2) {
        this.bM.a(aVar.gd(), aVar2);
    }

    private static p.a a(ba baVar, Object obj, long j2, long j3, ba.a aVar) {
        baVar.a(obj, aVar);
        int A = aVar.A(j2);
        if (A == -1) {
            return new p.a(obj, j3, aVar.B(j2));
        }
        return new p.a(obj, A, aVar.am(A), j3);
    }

    private long a(ba baVar, Object obj) {
        int c2;
        int i2 = baVar.a(obj, this.bI).cN;
        Object obj2 = this.fS;
        if (obj2 != null && (c2 = baVar.c(obj2)) != -1 && baVar.a(c2, this.bI).cN == i2) {
            return this.fT;
        }
        for (ad adVar = this.fO; adVar != null; adVar = adVar.ci()) {
            if (adVar.ch.equals(obj)) {
                return adVar.fx.fE.LL;
            }
        }
        for (ad adVar2 = this.fO; adVar2 != null; adVar2 = adVar2.ci()) {
            int c3 = baVar.c(adVar2.ch);
            if (c3 != -1 && baVar.a(c3, this.bI).cN == i2) {
                return adVar2.fx.fE.LL;
            }
        }
        long j2 = this.fN;
        this.fN = 1 + j2;
        if (this.fO == null) {
            this.fS = obj;
            this.fT = j2;
        }
        return j2;
    }

    private boolean a(ae aeVar, ae aeVar2) {
        return aeVar.fF == aeVar2.fF && aeVar.fE.equals(aeVar2.fE);
    }

    private boolean b(ba baVar) {
        ad adVar = this.fO;
        if (adVar == null) {
            return true;
        }
        int c2 = baVar.c(adVar.ch);
        while (true) {
            c2 = baVar.a(c2, this.bI, this.U, this.bS, this.bT);
            while (adVar.ci() != null && !adVar.fx.fJ) {
                adVar = adVar.ci();
            }
            ad ci = adVar.ci();
            if (c2 == -1 || ci == null || baVar.c(ci.ch) != c2) {
                break;
            }
            adVar = ci;
        }
        boolean b2 = b(adVar);
        adVar.fx = a(baVar, adVar.fx);
        return !b2;
    }

    private ae e(al alVar) {
        return a(alVar.ci, alVar.dc, alVar.de, alVar.cO);
    }

    private ae a(ba baVar, ad adVar, long j2) {
        long j3;
        ae aeVar = adVar.fx;
        long cd = (adVar.cd() + aeVar.fH) - j2;
        if (aeVar.fJ) {
            long j4 = 0;
            int a2 = baVar.a(baVar.c(aeVar.fE.gM), this.bI, this.U, this.bS, this.bT);
            if (a2 == -1) {
                return null;
            }
            int i2 = baVar.a(a2, this.bI, true).cN;
            Object obj = this.bI.ch;
            long j5 = aeVar.fE.LL;
            if (baVar.a(i2, this.U).iQ == a2) {
                Pair<Object, Long> a3 = baVar.a(this.U, this.bI, i2, C.TIME_UNSET, Math.max(0L, cd));
                if (a3 == null) {
                    return null;
                }
                obj = a3.first;
                long longValue = ((Long) a3.second).longValue();
                ad ci = adVar.ci();
                if (ci != null && ci.ch.equals(obj)) {
                    j5 = ci.fx.fE.LL;
                } else {
                    j5 = this.fN;
                    this.fN = 1 + j5;
                }
                j3 = longValue;
                j4 = C.TIME_UNSET;
            } else {
                j3 = 0;
            }
            return a(baVar, a(baVar, obj, j3, j5, this.bI), j4, j3);
        }
        p.a aVar = aeVar.fE;
        baVar.a(aVar.gM, this.bI);
        if (aVar.la()) {
            int i3 = aVar.gP;
            int ao = this.bI.ao(i3);
            if (ao == -1) {
                return null;
            }
            int h2 = this.bI.h(i3, aVar.gQ);
            if (h2 < ao) {
                return a(baVar, aVar.gM, i3, h2, aeVar.de, aVar.LL);
            }
            long j6 = aeVar.de;
            if (j6 == C.TIME_UNSET) {
                ba.c cVar = this.U;
                ba.a aVar2 = this.bI;
                Pair<Object, Long> a4 = baVar.a(cVar, aVar2, aVar2.cN, C.TIME_UNSET, Math.max(0L, cd));
                if (a4 == null) {
                    return null;
                }
                j6 = ((Long) a4.second).longValue();
            }
            return a(baVar, aVar.gM, Math.max(a(baVar, aVar.gM, aVar.gP), j6), aeVar.de, aVar.LL);
        }
        int am = this.bI.am(aVar.LM);
        if (am == this.bI.ao(aVar.LM)) {
            return a(baVar, aVar.gM, a(baVar, aVar.gM, aVar.LM), aeVar.fH, aVar.LL);
        }
        return a(baVar, aVar.gM, aVar.LM, am, aeVar.fH, aVar.LL);
    }

    private ae a(ba baVar, p.a aVar, long j2, long j3) {
        baVar.a(aVar.gM, this.bI);
        if (aVar.la()) {
            return a(baVar, aVar.gM, aVar.gP, aVar.gQ, j2, aVar.LL);
        }
        return a(baVar, aVar.gM, j3, j2, aVar.LL);
    }

    private ae a(ba baVar, Object obj, int i2, int i3, long j2, long j3) {
        p.a aVar = new p.a(obj, i2, i3, j3);
        long i4 = baVar.a(aVar.gM, this.bI).i(aVar.gP, aVar.gQ);
        long di = i3 == this.bI.am(i2) ? this.bI.di() : 0L;
        return new ae(aVar, (i4 == C.TIME_UNSET || di < i4) ? di : Math.max(0L, i4 - 1), j2, C.TIME_UNSET, i4, this.bI.ap(aVar.gP), false, false, false);
    }

    private ae a(ba baVar, Object obj, long j2, long j3, long j4) {
        long j5 = j2;
        baVar.a(obj, this.bI);
        int B = this.bI.B(j5);
        p.a aVar = new p.a(obj, j4, B);
        boolean a2 = a(aVar);
        boolean b2 = b(baVar, aVar);
        boolean a3 = a(baVar, aVar, a2);
        boolean z = B != -1 && this.bI.ap(B);
        long al = B != -1 ? this.bI.al(B) : -9223372036854775807L;
        long j6 = (al == C.TIME_UNSET || al == Long.MIN_VALUE) ? this.bI.fH : al;
        if (j6 != C.TIME_UNSET && j5 >= j6) {
            j5 = Math.max(0L, j6 - 1);
        }
        return new ae(aVar, j5, j3, al, j6, z, a2, b2, a3);
    }

    private boolean a(p.a aVar) {
        return !aVar.la() && aVar.LM == -1;
    }

    private boolean b(ba baVar, p.a aVar) {
        if (a(aVar)) {
            return baVar.a(baVar.a(aVar.gM, this.bI).cN, this.U).iR == baVar.c(aVar.gM);
        }
        return false;
    }

    private boolean a(ba baVar, p.a aVar, boolean z) {
        int c2 = baVar.c(aVar.gM);
        return !baVar.a(baVar.a(c2, this.bI).cN, this.U).iN && baVar.b(c2, this.bI, this.U, this.bS, this.bT) && z;
    }

    private long a(ba baVar, Object obj, int i2) {
        baVar.a(obj, this.bI);
        long al = this.bI.al(i2);
        if (al == Long.MIN_VALUE) {
            return this.bI.fH;
        }
        return al + this.bI.aq(i2);
    }
}
