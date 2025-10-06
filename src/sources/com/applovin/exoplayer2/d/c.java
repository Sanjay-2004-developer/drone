package com.applovin.exoplayer2.d;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.work.PeriodicWorkRequest;
import com.applovin.exoplayer2.common.a.aq;
import com.applovin.exoplayer2.common.a.ax;
import com.applovin.exoplayer2.common.a.w;
import com.applovin.exoplayer2.d.b;
import com.applovin.exoplayer2.d.c;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.f;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.d.h;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.k.v;
import com.applovin.exoplayer2.l.ai;
import com.facebook.ads.AdError;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public class c implements h {
    private Looper co;
    private final boolean eB;
    private final UUID ey;
    private int rm;
    private final m.c sF;
    private final int[] sG;
    private final f sH;
    private final g sI;
    private final long sJ;
    private final List<com.applovin.exoplayer2.d.b> sK;
    private final Set<e> sL;
    private final Set<com.applovin.exoplayer2.d.b> sM;
    private int sN;
    private m sO;
    private com.applovin.exoplayer2.d.b sP;
    private com.applovin.exoplayer2.d.b sQ;
    private Handler sR;
    volatile HandlerC0029c sS;
    private final boolean si;
    private final HashMap<String, String> sk;
    private final v sm;
    private final r sn;
    private byte[] sv;

    public static final class a {
        private boolean eB;
        private boolean si;
        private final HashMap<String, String> sk = new HashMap<>();
        private UUID ey = com.applovin.exoplayer2.h.am;
        private m.c sF = o.tq;
        private v sm = new com.applovin.exoplayer2.k.r();
        private int[] sG = new int[0];
        private long sJ = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;

        public a a(UUID uuid, m.c cVar) {
            this.ey = (UUID) com.applovin.exoplayer2.l.a.checkNotNull(uuid);
            this.sF = (m.c) com.applovin.exoplayer2.l.a.checkNotNull(cVar);
            return this;
        }

        public a K(boolean z) {
            this.eB = z;
            return this;
        }

        public a e(int... iArr) {
            for (int i2 : iArr) {
                boolean z = true;
                if (i2 != 2 && i2 != 1) {
                    z = false;
                }
                com.applovin.exoplayer2.l.a.checkArgument(z);
            }
            this.sG = (int[]) iArr.clone();
            return this;
        }

        public a L(boolean z) {
            this.si = z;
            return this;
        }

        public c a(r rVar) {
            return new c(this.ey, this.sF, rVar, this.sk, this.eB, this.sG, this.si, this.sm, this.sJ);
        }
    }

    public static final class d extends Exception {
        private d(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    private c(UUID uuid, m.c cVar, r rVar, HashMap<String, String> hashMap, boolean z, int[] iArr, boolean z2, v vVar, long j2) {
        com.applovin.exoplayer2.l.a.checkNotNull(uuid);
        com.applovin.exoplayer2.l.a.checkArgument(!com.applovin.exoplayer2.h.ak.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.ey = uuid;
        this.sF = cVar;
        this.sn = rVar;
        this.sk = hashMap;
        this.eB = z;
        this.sG = iArr;
        this.si = z2;
        this.sm = vVar;
        this.sH = new f();
        this.sI = new g();
        this.rm = 0;
        this.sK = new ArrayList();
        this.sL = aq.gT();
        this.sM = aq.gT();
        this.sJ = j2;
    }

    public void a(int i2, byte[] bArr) {
        com.applovin.exoplayer2.l.a.checkState(this.sK.isEmpty());
        if (i2 == 1 || i2 == 3) {
            com.applovin.exoplayer2.l.a.checkNotNull(bArr);
        }
        this.rm = i2;
        this.sv = bArr;
    }

    @Override // com.applovin.exoplayer2.d.h
    public final void aD() {
        int i2 = this.sN;
        this.sN = i2 + 1;
        if (i2 != 0) {
            return;
        }
        if (this.sO == null) {
            m acquireExoMediaDrm = this.sF.acquireExoMediaDrm(this.ey);
            this.sO = acquireExoMediaDrm;
            acquireExoMediaDrm.a(new b());
        } else if (this.sJ != C.TIME_UNSET) {
            for (int i3 = 0; i3 < this.sK.size(); i3++) {
                this.sK.get(i3).a((g.a) null);
            }
        }
    }

    @Override // com.applovin.exoplayer2.d.h
    public final void release() {
        int i2 = this.sN - 1;
        this.sN = i2;
        if (i2 != 0) {
            return;
        }
        if (this.sJ != C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.sK);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((com.applovin.exoplayer2.d.b) arrayList.get(i3)).b(null);
            }
        }
        hD();
        hE();
    }

    @Override // com.applovin.exoplayer2.d.h
    public h.a a(Looper looper, g.a aVar, com.applovin.exoplayer2.v vVar) {
        com.applovin.exoplayer2.l.a.checkState(this.sN > 0);
        a(looper);
        e eVar = new e(aVar);
        eVar.h(vVar);
        return eVar;
    }

    @Override // com.applovin.exoplayer2.d.h
    public com.applovin.exoplayer2.d.f b(Looper looper, g.a aVar, com.applovin.exoplayer2.v vVar) {
        com.applovin.exoplayer2.l.a.checkState(this.sN > 0);
        a(looper);
        return a(looper, aVar, vVar, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public com.applovin.exoplayer2.d.f a(Looper looper, g.a aVar, com.applovin.exoplayer2.v vVar, boolean z) {
        List<e.a> list;
        b(looper);
        if (vVar.dC == null) {
            return h(com.applovin.exoplayer2.l.u.ba(vVar.dz), z);
        }
        com.applovin.exoplayer2.d.b bVar = null;
        Object[] objArr = 0;
        if (this.sv == null) {
            list = a((com.applovin.exoplayer2.d.e) com.applovin.exoplayer2.l.a.checkNotNull(vVar.dC), this.ey, false);
            if (list.isEmpty()) {
                d dVar = new d(this.ey);
                com.applovin.exoplayer2.l.q.c("DefaultDrmSessionMgr", "DRM error", dVar);
                if (aVar != null) {
                    aVar.j(dVar);
                }
                return new l(new f.a(dVar, AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE));
            }
        } else {
            list = null;
        }
        if (!this.eB) {
            bVar = this.sQ;
        } else {
            Iterator<com.applovin.exoplayer2.d.b> it = this.sK.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.applovin.exoplayer2.d.b next = it.next();
                if (ai.r(next.se, list)) {
                    bVar = next;
                    break;
                }
            }
        }
        if (bVar == null) {
            bVar = a(list, false, aVar, z);
            if (!this.eB) {
                this.sQ = bVar;
            }
            this.sK.add(bVar);
        } else {
            bVar.a(aVar);
        }
        return bVar;
    }

    @Override // com.applovin.exoplayer2.d.h
    public int g(com.applovin.exoplayer2.v vVar) {
        int hN = ((m) com.applovin.exoplayer2.l.a.checkNotNull(this.sO)).hN();
        if (vVar.dC == null) {
            if (ai.c(this.sG, com.applovin.exoplayer2.l.u.ba(vVar.dz)) != -1) {
                return hN;
            }
            return 0;
        }
        if (b(vVar.dC)) {
            return hN;
        }
        return 1;
    }

    private com.applovin.exoplayer2.d.f h(int i2, boolean z) {
        m mVar = (m) com.applovin.exoplayer2.l.a.checkNotNull(this.sO);
        if ((mVar.hN() == 2 && n.to) || ai.c(this.sG, i2) == -1 || mVar.hN() == 1) {
            return null;
        }
        com.applovin.exoplayer2.d.b bVar = this.sP;
        if (bVar == null) {
            com.applovin.exoplayer2.d.b a2 = a((List<e.a>) com.applovin.exoplayer2.common.a.s.ga(), true, (g.a) null, z);
            this.sK.add(a2);
            this.sP = a2;
        } else {
            bVar.a((g.a) null);
        }
        return this.sP;
    }

    private boolean b(com.applovin.exoplayer2.d.e eVar) {
        if (this.sv != null) {
            return true;
        }
        if (a(eVar, this.ey, true).isEmpty()) {
            if (eVar.td != 1 || !eVar.bC(0).a(com.applovin.exoplayer2.h.ak)) {
                return false;
            }
            com.applovin.exoplayer2.l.q.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.ey);
        }
        String str = eVar.tc;
        if (str == null || C.CENC_TYPE_cenc.equals(str)) {
            return true;
        }
        return C.CENC_TYPE_cbcs.equals(str) ? ai.acV >= 25 : (C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str)) ? false : true;
    }

    private synchronized void a(Looper looper) {
        Looper looper2 = this.co;
        if (looper2 == null) {
            this.co = looper;
            this.sR = new Handler(looper);
        } else {
            com.applovin.exoplayer2.l.a.checkState(looper2 == looper);
            com.applovin.exoplayer2.l.a.checkNotNull(this.sR);
        }
    }

    private void b(Looper looper) {
        if (this.sS == null) {
            this.sS = new HandlerC0029c(looper);
        }
    }

    private com.applovin.exoplayer2.d.b a(List<e.a> list, boolean z, g.a aVar, boolean z2) {
        com.applovin.exoplayer2.d.b a2 = a(list, z, aVar);
        if (a(a2) && !this.sM.isEmpty()) {
            hC();
            a(a2, aVar);
            a2 = a(list, z, aVar);
        }
        if (!a(a2) || !z2 || this.sL.isEmpty()) {
            return a2;
        }
        hD();
        if (!this.sM.isEmpty()) {
            hC();
        }
        a(a2, aVar);
        return a(list, z, aVar);
    }

    private static boolean a(com.applovin.exoplayer2.d.f fVar) {
        return fVar.P() == 1 && (ai.acV < 19 || (((f.a) com.applovin.exoplayer2.l.a.checkNotNull(fVar.ht())).getCause() instanceof ResourceBusyException));
    }

    private void a(com.applovin.exoplayer2.d.f fVar, g.a aVar) {
        fVar.b(aVar);
        if (this.sJ != C.TIME_UNSET) {
            fVar.b(null);
        }
    }

    private void hC() {
        ax it = w.e(this.sM).iterator();
        while (it.hasNext()) {
            ((com.applovin.exoplayer2.d.f) it.next()).b(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void hD() {
        ax it = w.e(this.sL).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    private com.applovin.exoplayer2.d.b a(List<e.a> list, boolean z, g.a aVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(this.sO);
        com.applovin.exoplayer2.d.b bVar = new com.applovin.exoplayer2.d.b(this.ey, this.sO, this.sH, this.sI, list, this.rm, this.si | z, z, this.sv, this.sk, this.sn, (Looper) com.applovin.exoplayer2.l.a.checkNotNull(this.co), this.sm);
        bVar.a(aVar);
        if (this.sJ != C.TIME_UNSET) {
            bVar.a((g.a) null);
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hE() {
        if (this.sO != null && this.sN == 0 && this.sK.isEmpty() && this.sL.isEmpty()) {
            ((m) com.applovin.exoplayer2.l.a.checkNotNull(this.sO)).release();
            this.sO = null;
        }
    }

    private static List<e.a> a(com.applovin.exoplayer2.d.e eVar, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(eVar.td);
        for (int i2 = 0; i2 < eVar.td; i2++) {
            e.a bC = eVar.bC(i2);
            if ((bC.a(uuid) || (com.applovin.exoplayer2.h.al.equals(uuid) && bC.a(com.applovin.exoplayer2.h.ak))) && (bC.tf != null || z)) {
                arrayList.add(bC);
            }
        }
        return arrayList;
    }

    /* renamed from: com.applovin.exoplayer2.d.c$c, reason: collision with other inner class name */
    private class HandlerC0029c extends Handler {
        public HandlerC0029c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (com.applovin.exoplayer2.d.b bVar : c.this.sK) {
                if (bVar.n(bArr)) {
                    bVar.bB(message.what);
                    return;
                }
            }
        }
    }

    private class f implements b.a {
        private final Set<com.applovin.exoplayer2.d.b> sW = new HashSet();
        private com.applovin.exoplayer2.d.b sX;

        public f() {
        }

        @Override // com.applovin.exoplayer2.d.b.a
        public void b(com.applovin.exoplayer2.d.b bVar) {
            this.sW.add(bVar);
            if (this.sX != null) {
                return;
            }
            this.sX = bVar;
            bVar.hq();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.d.b.a
        public void hr() {
            this.sX = null;
            com.applovin.exoplayer2.common.a.s d2 = com.applovin.exoplayer2.common.a.s.d(this.sW);
            this.sW.clear();
            ax it = d2.iterator();
            while (it.hasNext()) {
                ((com.applovin.exoplayer2.d.b) it.next()).hr();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.d.b.a
        public void a(Exception exc, boolean z) {
            this.sX = null;
            com.applovin.exoplayer2.common.a.s d2 = com.applovin.exoplayer2.common.a.s.d(this.sW);
            this.sW.clear();
            ax it = d2.iterator();
            while (it.hasNext()) {
                ((com.applovin.exoplayer2.d.b) it.next()).a(exc, z);
            }
        }

        public void c(com.applovin.exoplayer2.d.b bVar) {
            this.sW.remove(bVar);
            if (this.sX == bVar) {
                this.sX = null;
                if (this.sW.isEmpty()) {
                    return;
                }
                com.applovin.exoplayer2.d.b next = this.sW.iterator().next();
                this.sX = next;
                next.hq();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements b.InterfaceC0028b {
        private g() {
        }

        @Override // com.applovin.exoplayer2.d.b.InterfaceC0028b
        public void a(com.applovin.exoplayer2.d.b bVar, int i2) {
            if (c.this.sJ != C.TIME_UNSET) {
                c.this.sM.remove(bVar);
                ((Handler) com.applovin.exoplayer2.l.a.checkNotNull(c.this.sR)).removeCallbacksAndMessages(bVar);
            }
        }

        @Override // com.applovin.exoplayer2.d.b.InterfaceC0028b
        public void b(final com.applovin.exoplayer2.d.b bVar, int i2) {
            if (i2 == 1 && c.this.sN > 0 && c.this.sJ != C.TIME_UNSET) {
                c.this.sM.add(bVar);
                ((Handler) com.applovin.exoplayer2.l.a.checkNotNull(c.this.sR)).postAtTime(new Runnable() { // from class: com.applovin.exoplayer2.d.c$g$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.this.b(null);
                    }
                }, bVar, SystemClock.uptimeMillis() + c.this.sJ);
            } else if (i2 == 0) {
                c.this.sK.remove(bVar);
                if (c.this.sP == bVar) {
                    c.this.sP = null;
                }
                if (c.this.sQ == bVar) {
                    c.this.sQ = null;
                }
                c.this.sH.c(bVar);
                if (c.this.sJ != C.TIME_UNSET) {
                    ((Handler) com.applovin.exoplayer2.l.a.checkNotNull(c.this.sR)).removeCallbacksAndMessages(bVar);
                    c.this.sM.remove(bVar);
                }
            }
            c.this.hE();
        }
    }

    private class b implements m.b {
        private b() {
        }

        @Override // com.applovin.exoplayer2.d.m.b
        public void a(m mVar, byte[] bArr, int i2, int i3, byte[] bArr2) {
            ((HandlerC0029c) com.applovin.exoplayer2.l.a.checkNotNull(c.this.sS)).obtainMessage(i2, bArr).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements h.a {
        private final g.a sU;
        private com.applovin.exoplayer2.d.f sV;
        private boolean sy;

        public e(g.a aVar) {
            this.sU = aVar;
        }

        public void h(final com.applovin.exoplayer2.v vVar) {
            ((Handler) com.applovin.exoplayer2.l.a.checkNotNull(c.this.sR)).post(new Runnable() { // from class: com.applovin.exoplayer2.d.c$e$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    c.e.this.i(vVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(com.applovin.exoplayer2.v vVar) {
            if (c.this.sN == 0 || this.sy) {
                return;
            }
            c cVar = c.this;
            this.sV = cVar.a((Looper) com.applovin.exoplayer2.l.a.checkNotNull(cVar.co), this.sU, vVar, false);
            c.this.sL.add(this);
        }

        @Override // com.applovin.exoplayer2.d.h.a
        public void release() {
            ai.a((Handler) com.applovin.exoplayer2.l.a.checkNotNull(c.this.sR), new Runnable() { // from class: com.applovin.exoplayer2.d.c$e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    c.e.this.hF();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void hF() {
            if (this.sy) {
                return;
            }
            com.applovin.exoplayer2.d.f fVar = this.sV;
            if (fVar != null) {
                fVar.b(this.sU);
            }
            c.this.sL.remove(this);
            this.sy = true;
        }
    }
}
