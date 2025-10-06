package com.applovin.exoplayer2.h;

import android.net.Uri;
import android.os.Handler;
import androidx.work.WorkRequest;
import com.applovin.exoplayer2.av;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.h.i;
import com.applovin.exoplayer2.h.n;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.h.w;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.v;
import com.applovin.exoplayer2.k.w;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
final class t implements com.applovin.exoplayer2.e.j, n, w.c, w.a<a>, w.e {
    private static final Map<String, String> LP = lm();
    private static final com.applovin.exoplayer2.v LQ = new v.a().g("icy").m("application/x-icy").bT();
    private n.a KS;
    private final com.applovin.exoplayer2.k.i LR;
    private final com.applovin.exoplayer2.d.h LS;
    private final b LT;
    private final long LU;
    private final s LW;
    private final com.applovin.exoplayer2.k.b Lu;
    private com.applovin.exoplayer2.g.d.b Ma;
    private boolean Md;
    private boolean Me;
    private e Mf;
    private boolean Mg;
    private boolean Mh;
    private int Mi;
    private long Mj;
    private boolean Ml;
    private int Mm;
    private boolean Mn;
    private boolean cw;
    private final Uri ef;
    private final String eo;
    private final q.a fX;
    private final g.a fY;
    private boolean fv;
    private boolean iO;
    private final com.applovin.exoplayer2.k.v sm;
    private com.applovin.exoplayer2.e.v vI;
    private final com.applovin.exoplayer2.k.w LV = new com.applovin.exoplayer2.k.w("ProgressiveMediaPeriod");
    private final com.applovin.exoplayer2.l.g LX = new com.applovin.exoplayer2.l.g();
    private final Runnable LY = new Runnable() { // from class: com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            t.this.lg();
        }
    };
    private final Runnable LZ = new Runnable() { // from class: com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            t.this.ln();
        }
    };
    private final Handler jS = ai.pX();
    private d[] Mc = new d[0];
    private w[] Mb = new w[0];
    private long Mk = C.TIME_UNSET;
    private long wC = -1;
    private long fH = C.TIME_UNSET;
    private int gn = 1;

    interface b {
        void a(long j2, boolean z, boolean z2);
    }

    @Override // com.applovin.exoplayer2.h.n
    public void t(long j2) {
    }

    public t(Uri uri, com.applovin.exoplayer2.k.i iVar, s sVar, com.applovin.exoplayer2.d.h hVar, g.a aVar, com.applovin.exoplayer2.k.v vVar, q.a aVar2, b bVar, com.applovin.exoplayer2.k.b bVar2, String str, int i2) {
        this.ef = uri;
        this.LR = iVar;
        this.LS = hVar;
        this.fY = aVar;
        this.sm = vVar;
        this.fX = aVar2;
        this.LT = bVar;
        this.Lu = bVar2;
        this.eo = str;
        this.LU = i2;
        this.LW = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ln() {
        if (this.cw) {
            return;
        }
        ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n.a) this);
    }

    public void release() {
        if (this.fv) {
            for (w wVar : this.Mb) {
                wVar.lx();
            }
        }
        this.LV.a(this);
        this.jS.removeCallbacksAndMessages(null);
        this.KS = null;
        this.cw = true;
    }

    @Override // com.applovin.exoplayer2.k.w.e
    public void ld() {
        for (w wVar : this.Mb) {
            wVar.release();
        }
        this.LW.release();
    }

    @Override // com.applovin.exoplayer2.h.n
    public void a(n.a aVar, long j2) {
        this.KS = aVar;
        this.LX.oN();
        lh();
    }

    @Override // com.applovin.exoplayer2.h.n
    public void kM() throws IOException {
        kR();
        if (this.Mn && !this.fv) {
            throw com.applovin.exoplayer2.ai.c("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.applovin.exoplayer2.h.n
    public ad cj() {
        ll();
        return this.Mf.Mw;
    }

    @Override // com.applovin.exoplayer2.h.n
    public long a(com.applovin.exoplayer2.j.d[] dVarArr, boolean[] zArr, x[] xVarArr, boolean[] zArr2, long j2) {
        com.applovin.exoplayer2.j.d dVar;
        ll();
        ad adVar = this.Mf.Mw;
        boolean[] zArr3 = this.Mf.My;
        int i2 = this.Mi;
        int i3 = 0;
        for (int i4 = 0; i4 < dVarArr.length; i4++) {
            x xVar = xVarArr[i4];
            if (xVar != null && (dVarArr[i4] == null || !zArr[i4])) {
                int i5 = ((c) xVar).track;
                com.applovin.exoplayer2.l.a.checkState(zArr3[i5]);
                this.Mi--;
                zArr3[i5] = false;
                xVarArr[i4] = null;
            }
        }
        boolean z = !this.Mg ? j2 == 0 : i2 != 0;
        for (int i6 = 0; i6 < dVarArr.length; i6++) {
            if (xVarArr[i6] == null && (dVar = dVarArr[i6]) != null) {
                com.applovin.exoplayer2.l.a.checkState(dVar.kD() == 1);
                com.applovin.exoplayer2.l.a.checkState(dVar.eP(0) == 0);
                int a2 = adVar.a(dVar.nf());
                com.applovin.exoplayer2.l.a.checkState(!zArr3[a2]);
                this.Mi++;
                zArr3[a2] = true;
                xVarArr[i6] = new c(a2);
                zArr2[i6] = true;
                if (!z) {
                    w wVar = this.Mb[a2];
                    z = (wVar.e(j2, true) || wVar.ly() == 0) ? false : true;
                }
            }
        }
        if (this.Mi == 0) {
            this.Ml = false;
            this.Mh = false;
            if (this.LV.kO()) {
                w[] wVarArr = this.Mb;
                int length = wVarArr.length;
                while (i3 < length) {
                    wVarArr[i3].lC();
                    i3++;
                }
                this.LV.oB();
            } else {
                w[] wVarArr2 = this.Mb;
                int length2 = wVarArr2.length;
                while (i3 < length2) {
                    wVarArr2[i3].Y();
                    i3++;
                }
            }
        } else if (z) {
            j2 = aQ(j2);
            while (i3 < xVarArr.length) {
                if (xVarArr[i3] != null) {
                    zArr2[i3] = true;
                }
                i3++;
            }
        }
        this.Mg = true;
        return j2;
    }

    @Override // com.applovin.exoplayer2.h.n
    public void d(long j2, boolean z) {
        ll();
        if (lk()) {
            return;
        }
        boolean[] zArr = this.Mf.My;
        int length = this.Mb.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.Mb[i2].b(j2, z, zArr[i2]);
        }
    }

    @Override // com.applovin.exoplayer2.h.n
    public boolean aR(long j2) {
        if (this.Mn || this.LV.oz() || this.Ml) {
            return false;
        }
        if (this.fv && this.Mi == 0) {
            return false;
        }
        boolean oN = this.LX.oN();
        if (this.LV.kO()) {
            return oN;
        }
        lh();
        return true;
    }

    @Override // com.applovin.exoplayer2.h.n
    public boolean kO() {
        return this.LV.kO() && this.LX.hB();
    }

    @Override // com.applovin.exoplayer2.h.n
    public long ch() {
        if (this.Mi == 0) {
            return Long.MIN_VALUE;
        }
        return cg();
    }

    @Override // com.applovin.exoplayer2.h.n
    public long kN() {
        if (!this.Mh) {
            return C.TIME_UNSET;
        }
        if (!this.Mn && li() <= this.Mm) {
            return C.TIME_UNSET;
        }
        this.Mh = false;
        return this.Mj;
    }

    @Override // com.applovin.exoplayer2.h.n
    public long cg() {
        long j2;
        ll();
        boolean[] zArr = this.Mf.Mx;
        if (this.Mn) {
            return Long.MIN_VALUE;
        }
        if (lk()) {
            return this.Mk;
        }
        if (this.Me) {
            int length = this.Mb.length;
            j2 = Long.MAX_VALUE;
            for (int i2 = 0; i2 < length; i2++) {
                if (zArr[i2] && !this.Mb[i2].lB()) {
                    j2 = Math.min(j2, this.Mb[i2].lj());
                }
            }
        } else {
            j2 = Long.MAX_VALUE;
        }
        if (j2 == Long.MAX_VALUE) {
            j2 = lj();
        }
        return j2 == Long.MIN_VALUE ? this.Mj : j2;
    }

    @Override // com.applovin.exoplayer2.h.n
    public long aQ(long j2) {
        ll();
        boolean[] zArr = this.Mf.Mx;
        if (!this.vI.hU()) {
            j2 = 0;
        }
        int i2 = 0;
        this.Mh = false;
        this.Mj = j2;
        if (lk()) {
            this.Mk = j2;
            return j2;
        }
        if (this.gn != 7 && a(zArr, j2)) {
            return j2;
        }
        this.Ml = false;
        this.Mk = j2;
        this.Mn = false;
        if (this.LV.kO()) {
            w[] wVarArr = this.Mb;
            int length = wVarArr.length;
            while (i2 < length) {
                wVarArr[i2].lC();
                i2++;
            }
            this.LV.oB();
        } else {
            this.LV.oA();
            w[] wVarArr2 = this.Mb;
            int length2 = wVarArr2.length;
            while (i2 < length2) {
                wVarArr2[i2].Y();
                i2++;
            }
        }
        return j2;
    }

    @Override // com.applovin.exoplayer2.h.n
    public long a(long j2, av avVar) {
        ll();
        if (!this.vI.hU()) {
            return 0L;
        }
        v.a ai = this.vI.ai(j2);
        return avVar.a(j2, ai.uQ.rJ, ai.uR.rJ);
    }

    boolean dJ(int i2) {
        return !le() && this.Mb[i2].Q(this.Mn);
    }

    void dK(int i2) throws IOException {
        this.Mb[i2].kR();
        kR();
    }

    void kR() throws IOException {
        this.LV.dK(this.sm.fl(this.gn));
    }

    int a(int i2, com.applovin.exoplayer2.w wVar, com.applovin.exoplayer2.c.g gVar, int i3) {
        if (le()) {
            return -3;
        }
        dL(i2);
        int a2 = this.Mb[i2].a(wVar, gVar, i3, this.Mn);
        if (a2 == -3) {
            dM(i2);
        }
        return a2;
    }

    int j(int i2, long j2) {
        if (le()) {
            return 0;
        }
        dL(i2);
        w wVar = this.Mb[i2];
        int f2 = wVar.f(j2, this.Mn);
        wVar.dP(f2);
        if (f2 == 0) {
            dM(i2);
        }
        return f2;
    }

    private void dL(int i2) {
        ll();
        boolean[] zArr = this.Mf.Mz;
        if (zArr[i2]) {
            return;
        }
        com.applovin.exoplayer2.v dZ = this.Mf.Mw.eb(i2).dZ(0);
        this.fX.a(com.applovin.exoplayer2.l.u.ba(dZ.dz), dZ, 0, (Object) null, this.Mj);
        zArr[i2] = true;
    }

    private void dM(int i2) {
        ll();
        boolean[] zArr = this.Mf.Mx;
        if (this.Ml && zArr[i2]) {
            if (this.Mb[i2].Q(false)) {
                return;
            }
            this.Mk = 0L;
            this.Ml = false;
            this.Mh = true;
            this.Mj = 0L;
            this.Mm = 0;
            for (w wVar : this.Mb) {
                wVar.Y();
            }
            ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n.a) this);
        }
    }

    private boolean le() {
        return this.Mh || lk();
    }

    @Override // com.applovin.exoplayer2.k.w.a
    public void a(a aVar, long j2, long j3) {
        com.applovin.exoplayer2.e.v vVar;
        if (this.fH == C.TIME_UNSET && (vVar = this.vI) != null) {
            boolean hU = vVar.hU();
            long lj = lj();
            long j4 = lj == Long.MIN_VALUE ? 0L : lj + WorkRequest.MIN_BACKOFF_MILLIS;
            this.fH = j4;
            this.LT.a(j4, hU, this.iO);
        }
        com.applovin.exoplayer2.k.z zVar = aVar.Mo;
        j jVar = new j(aVar.Lq, aVar.tw, zVar.oI(), zVar.oJ(), j2, j3, zVar.oH());
        this.sm.bm(aVar.Lq);
        this.fX.b(jVar, 1, -1, null, 0, null, aVar.tL, this.fH);
        a(aVar);
        this.Mn = true;
        ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n.a) this);
    }

    @Override // com.applovin.exoplayer2.k.w.a
    public void a(a aVar, long j2, long j3, boolean z) {
        com.applovin.exoplayer2.k.z zVar = aVar.Mo;
        j jVar = new j(aVar.Lq, aVar.tw, zVar.oI(), zVar.oJ(), j2, j3, zVar.oH());
        this.sm.bm(aVar.Lq);
        this.fX.c(jVar, 1, -1, null, 0, null, aVar.tL, this.fH);
        if (z) {
            return;
        }
        a(aVar);
        for (w wVar : this.Mb) {
            wVar.Y();
        }
        if (this.Mi > 0) {
            ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n.a) this);
        }
    }

    @Override // com.applovin.exoplayer2.k.w.a
    public w.b a(a aVar, long j2, long j3, IOException iOException, int i2) {
        boolean z;
        a aVar2;
        w.b bVar;
        a(aVar);
        com.applovin.exoplayer2.k.z zVar = aVar.Mo;
        j jVar = new j(aVar.Lq, aVar.tw, zVar.oI(), zVar.oJ(), j2, j3, zVar.oH());
        long a2 = this.sm.a(new v.a(jVar, new m(1, -1, null, 0, null, com.applovin.exoplayer2.h.f(aVar.tL), com.applovin.exoplayer2.h.f(this.fH)), iOException, i2));
        if (a2 == C.TIME_UNSET) {
            bVar = com.applovin.exoplayer2.k.w.aaY;
        } else {
            int li = li();
            if (li > this.Mm) {
                aVar2 = aVar;
                z = true;
            } else {
                z = false;
                aVar2 = aVar;
            }
            if (a(aVar2, li)) {
                bVar = com.applovin.exoplayer2.k.w.c(z, a2);
            } else {
                bVar = com.applovin.exoplayer2.k.w.aaX;
            }
        }
        boolean z2 = !bVar.oC();
        this.fX.a(jVar, 1, -1, null, 0, null, aVar.tL, this.fH, iOException, z2);
        if (z2) {
            this.sm.bm(aVar.Lq);
        }
        return bVar;
    }

    @Override // com.applovin.exoplayer2.e.j
    public com.applovin.exoplayer2.e.x y(int i2, int i3) {
        return a(new d(i2, false));
    }

    @Override // com.applovin.exoplayer2.e.j
    public void ig() {
        this.Md = true;
        this.jS.post(this.LY);
    }

    @Override // com.applovin.exoplayer2.e.j
    public void a(final com.applovin.exoplayer2.e.v vVar) {
        this.jS.post(new Runnable() { // from class: com.applovin.exoplayer2.h.t$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                t.this.c(vVar);
            }
        });
    }

    com.applovin.exoplayer2.e.x lf() {
        return a(new d(0, true));
    }

    @Override // com.applovin.exoplayer2.h.w.c
    public void t(com.applovin.exoplayer2.v vVar) {
        this.jS.post(this.LY);
    }

    private com.applovin.exoplayer2.e.x a(d dVar) {
        int length = this.Mb.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (dVar.equals(this.Mc[i2])) {
                return this.Mb[i2];
            }
        }
        w a2 = w.a(this.Lu, this.jS.getLooper(), this.LS, this.fY);
        a2.a(this);
        int i3 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.Mc, i3);
        dVarArr[length] = dVar;
        this.Mc = (d[]) ai.g(dVarArr);
        w[] wVarArr = (w[]) Arrays.copyOf(this.Mb, i3);
        wVarArr[length] = a2;
        this.Mb = (w[]) ai.g(wVarArr);
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void c(com.applovin.exoplayer2.e.v vVar) {
        this.vI = this.Ma == null ? vVar : new v.b(C.TIME_UNSET);
        this.fH = vVar.dd();
        boolean z = this.wC == -1 && vVar.dd() == C.TIME_UNSET;
        this.iO = z;
        this.gn = z ? 7 : 1;
        this.LT.a(this.fH, vVar.hU(), this.iO);
        if (this.fv) {
            return;
        }
        lg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lg() {
        com.applovin.exoplayer2.g.a b2;
        if (this.cw || this.fv || !this.Md || this.vI == null) {
            return;
        }
        for (w wVar : this.Mb) {
            if (wVar.lz() == null) {
                return;
            }
        }
        this.LX.oO();
        int length = this.Mb.length;
        ac[] acVarArr = new ac[length];
        boolean[] zArr = new boolean[length];
        for (int i2 = 0; i2 < length; i2++) {
            com.applovin.exoplayer2.v vVar = (com.applovin.exoplayer2.v) com.applovin.exoplayer2.l.a.checkNotNull(this.Mb[i2].lz());
            String str = vVar.dz;
            boolean aW = com.applovin.exoplayer2.l.u.aW(str);
            boolean z = aW || com.applovin.exoplayer2.l.u.aX(str);
            zArr[i2] = z;
            this.Me = z | this.Me;
            com.applovin.exoplayer2.g.d.b bVar = this.Ma;
            if (bVar != null) {
                if (aW || this.Mc[i2].Mv) {
                    com.applovin.exoplayer2.g.a aVar = vVar.dx;
                    if (aVar == null) {
                        b2 = new com.applovin.exoplayer2.g.a(bVar);
                    } else {
                        b2 = aVar.b(bVar);
                    }
                    vVar = vVar.bR().b(b2).bT();
                }
                if (aW && vVar.dt == -1 && vVar.du == -1 && bVar.dv != -1) {
                    vVar = vVar.bR().G(bVar.dv).bT();
                }
            }
            acVarArr[i2] = new ac(vVar.B(this.LS.g(vVar)));
        }
        this.Mf = new e(new ad(acVarArr), zArr);
        this.fv = true;
        ((n.a) com.applovin.exoplayer2.l.a.checkNotNull(this.KS)).a((n) this);
    }

    private void a(a aVar) {
        if (this.wC == -1) {
            this.wC = aVar.wC;
        }
    }

    private void lh() {
        a aVar = new a(this.ef, this.LR, this.LW, this, this.LX);
        if (this.fv) {
            com.applovin.exoplayer2.l.a.checkState(lk());
            long j2 = this.fH;
            if (j2 != C.TIME_UNSET && this.Mk > j2) {
                this.Mn = true;
                this.Mk = C.TIME_UNSET;
                return;
            }
            aVar.w(((com.applovin.exoplayer2.e.v) com.applovin.exoplayer2.l.a.checkNotNull(this.vI)).ai(this.Mk).uQ.uc, this.Mk);
            for (w wVar : this.Mb) {
                wVar.ba(this.Mk);
            }
            this.Mk = C.TIME_UNSET;
        }
        this.Mm = li();
        this.fX.a(new j(aVar.Lq, aVar.tw, this.LV.a(aVar, this, this.sm.fl(this.gn))), 1, -1, null, 0, null, aVar.tL, this.fH);
    }

    private boolean a(a aVar, int i2) {
        com.applovin.exoplayer2.e.v vVar;
        if (this.wC != -1 || ((vVar = this.vI) != null && vVar.dd() != C.TIME_UNSET)) {
            this.Mm = i2;
            return true;
        }
        if (this.fv && !le()) {
            this.Ml = true;
            return false;
        }
        this.Mh = this.fv;
        this.Mj = 0L;
        this.Mm = 0;
        for (w wVar : this.Mb) {
            wVar.Y();
        }
        aVar.w(0L, 0L);
        return true;
    }

    private boolean a(boolean[] zArr, long j2) {
        int length = this.Mb.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!this.Mb[i2].e(j2, false) && (zArr[i2] || !this.Me)) {
                return false;
            }
        }
        return true;
    }

    private int li() {
        int i2 = 0;
        for (w wVar : this.Mb) {
            i2 += wVar.lw();
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long lj() {
        long j2 = Long.MIN_VALUE;
        for (w wVar : this.Mb) {
            j2 = Math.max(j2, wVar.lj());
        }
        return j2;
    }

    private boolean lk() {
        return this.Mk != C.TIME_UNSET;
    }

    private void ll() {
        com.applovin.exoplayer2.l.a.checkState(this.fv);
        com.applovin.exoplayer2.l.a.checkNotNull(this.Mf);
        com.applovin.exoplayer2.l.a.checkNotNull(this.vI);
    }

    private final class c implements x {
        private final int track;

        public c(int i2) {
            this.track = i2;
        }

        @Override // com.applovin.exoplayer2.h.x
        public boolean isReady() {
            return t.this.dJ(this.track);
        }

        @Override // com.applovin.exoplayer2.h.x
        public void kR() throws IOException {
            t.this.dK(this.track);
        }

        @Override // com.applovin.exoplayer2.h.x
        public int b(com.applovin.exoplayer2.w wVar, com.applovin.exoplayer2.c.g gVar, int i2) {
            return t.this.a(this.track, wVar, gVar, i2);
        }

        @Override // com.applovin.exoplayer2.h.x
        public int aS(long j2) {
            return t.this.j(this.track, j2);
        }
    }

    final class a implements i.a, w.d {
        private final s LW;
        private final com.applovin.exoplayer2.l.g LX;
        private final com.applovin.exoplayer2.k.z Mo;
        private volatile boolean Mq;
        private com.applovin.exoplayer2.e.x Ms;
        private boolean Mt;
        private final Uri ef;
        private long tL;
        private final com.applovin.exoplayer2.e.j vG;
        private final com.applovin.exoplayer2.e.u Mp = new com.applovin.exoplayer2.e.u();
        private boolean Mr = true;
        private long wC = -1;
        private final long Lq = j.kV();
        private com.applovin.exoplayer2.k.l tw = aX(0);

        public a(Uri uri, com.applovin.exoplayer2.k.i iVar, s sVar, com.applovin.exoplayer2.e.j jVar, com.applovin.exoplayer2.l.g gVar) {
            this.ef = uri;
            this.Mo = new com.applovin.exoplayer2.k.z(iVar);
            this.LW = sVar;
            this.vG = jVar;
            this.LX = gVar;
        }

        @Override // com.applovin.exoplayer2.k.w.d
        public void lq() {
            this.Mq = true;
        }

        @Override // com.applovin.exoplayer2.k.w.d
        public void lr() throws IOException {
            int i2 = 0;
            while (i2 == 0 && !this.Mq) {
                try {
                    long j2 = this.Mp.uc;
                    com.applovin.exoplayer2.k.l aX = aX(j2);
                    this.tw = aX;
                    long a2 = this.Mo.a(aX);
                    this.wC = a2;
                    if (a2 != -1) {
                        this.wC = a2 + j2;
                    }
                    t.this.Ma = com.applovin.exoplayer2.g.d.b.c(this.Mo.kT());
                    com.applovin.exoplayer2.k.g gVar = this.Mo;
                    if (t.this.Ma != null && t.this.Ma.JD != -1) {
                        gVar = new i(this.Mo, t.this.Ma.JD, this);
                        com.applovin.exoplayer2.e.x lf = t.this.lf();
                        this.Ms = lf;
                        lf.j(t.LQ);
                    }
                    long j3 = j2;
                    this.LW.a(gVar, this.ef, this.Mo.kT(), j2, this.wC, this.vG);
                    if (t.this.Ma != null) {
                        this.LW.kK();
                    }
                    if (this.Mr) {
                        this.LW.o(j3, this.tL);
                        this.Mr = false;
                    }
                    while (true) {
                        long j4 = j3;
                        while (i2 == 0 && !this.Mq) {
                            try {
                                this.LX.oP();
                                i2 = this.LW.a(this.Mp);
                                j3 = this.LW.kL();
                                if (j3 > t.this.LU + j4) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.LX.oO();
                        t.this.jS.post(t.this.LZ);
                    }
                    if (i2 == 1) {
                        i2 = 0;
                    } else if (this.LW.kL() != -1) {
                        this.Mp.uc = this.LW.kL();
                    }
                    ai.b(this.Mo);
                } catch (Throwable th) {
                    if (i2 != 1 && this.LW.kL() != -1) {
                        this.Mp.uc = this.LW.kL();
                    }
                    ai.b(this.Mo);
                    throw th;
                }
            }
        }

        @Override // com.applovin.exoplayer2.h.i.a
        public void ab(com.applovin.exoplayer2.l.y yVar) {
            long max = !this.Mt ? this.tL : Math.max(t.this.lj(), this.tL);
            int pj = yVar.pj();
            com.applovin.exoplayer2.e.x xVar = (com.applovin.exoplayer2.e.x) com.applovin.exoplayer2.l.a.checkNotNull(this.Ms);
            xVar.c(yVar, pj);
            xVar.a(max, 1, pj, 0, null);
            this.Mt = true;
        }

        private com.applovin.exoplayer2.k.l aX(long j2) {
            return new l.a().e(this.ef).bl(j2).aL(t.this.eo).fi(6).d(t.LP).oj();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(long j2, long j3) {
            this.Mp.uc = j2;
            this.tL = j3;
            this.Mr = true;
            this.Mt = false;
        }
    }

    private static final class e {
        public final ad Mw;
        public final boolean[] Mx;
        public final boolean[] My;
        public final boolean[] Mz;

        public e(ad adVar, boolean[] zArr) {
            this.Mw = adVar;
            this.Mx = zArr;
            this.My = new boolean[adVar.fR];
            this.Mz = new boolean[adVar.fR];
        }
    }

    private static final class d {
        public final boolean Mv;
        public final int zD;

        public d(int i2, boolean z) {
            this.zD = i2;
            this.Mv = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.zD == dVar.zD && this.Mv == dVar.Mv;
        }

        public int hashCode() {
            return (this.zD * 31) + (this.Mv ? 1 : 0);
        }
    }

    private static Map<String, String> lm() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(hashMap);
    }
}
