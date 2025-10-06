package com.applovin.exoplayer2.p027d;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.work.PeriodicWorkRequest;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.common.p025a.AbstractC0973ax;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.AbstractC0996w;
import com.applovin.exoplayer2.common.p025a.C0966aq;
import com.applovin.exoplayer2.p027d.C1065b;
import com.applovin.exoplayer2.p027d.C1066c;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p027d.InterfaceC1071h;
import com.applovin.exoplayer2.p027d.InterfaceC1076m;
import com.applovin.exoplayer2.p062k.C1373r;
import com.applovin.exoplayer2.p062k.InterfaceC1377v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1413u;
import com.facebook.ads.AdError;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.c */
/* loaded from: classes.dex */
public class C1066c implements InterfaceC1071h {

    /* renamed from: co */
    private Looper f2637co;

    /* renamed from: eB */
    private final boolean f2638eB;

    /* renamed from: ey */
    private final UUID f2639ey;

    /* renamed from: rm */
    private int f2640rm;

    /* renamed from: sF */
    private final InterfaceC1076m.c f2641sF;

    /* renamed from: sG */
    private final int[] f2642sG;

    /* renamed from: sH */
    private final f f2643sH;

    /* renamed from: sI */
    private final g f2644sI;

    /* renamed from: sJ */
    private final long f2645sJ;

    /* renamed from: sK */
    private final List<C1065b> f2646sK;

    /* renamed from: sL */
    private final Set<e> f2647sL;

    /* renamed from: sM */
    private final Set<C1065b> f2648sM;

    /* renamed from: sN */
    private int f2649sN;

    /* renamed from: sO */
    private InterfaceC1076m f2650sO;

    /* renamed from: sP */
    private C1065b f2651sP;

    /* renamed from: sQ */
    private C1065b f2652sQ;

    /* renamed from: sR */
    private Handler f2653sR;

    /* renamed from: sS */
    volatile c f2654sS;

    /* renamed from: si */
    private final boolean f2655si;

    /* renamed from: sk */
    private final HashMap<String, String> f2656sk;

    /* renamed from: sm */
    private final InterfaceC1377v f2657sm;

    /* renamed from: sn */
    private final InterfaceC1081r f2658sn;

    /* renamed from: sv */
    private byte[] f2659sv;

    /* renamed from: com.applovin.exoplayer2.d.c$a */
    public static final class a {

        /* renamed from: eB */
        private boolean f2660eB;

        /* renamed from: si */
        private boolean f2665si;

        /* renamed from: sk */
        private final HashMap<String, String> f2666sk = new HashMap<>();

        /* renamed from: ey */
        private UUID f2661ey = C1253h.f4078am;

        /* renamed from: sF */
        private InterfaceC1076m.c f2662sF = C1078o.f2710tq;

        /* renamed from: sm */
        private InterfaceC1377v f2667sm = new C1373r();

        /* renamed from: sG */
        private int[] f2663sG = new int[0];

        /* renamed from: sJ */
        private long f2664sJ = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;

        /* renamed from: a */
        public a m3723a(UUID uuid, InterfaceC1076m.c cVar) {
            this.f2661ey = (UUID) C1383a.checkNotNull(uuid);
            this.f2662sF = (InterfaceC1076m.c) C1383a.checkNotNull(cVar);
            return this;
        }

        /* renamed from: K */
        public a m3721K(boolean z) {
            this.f2660eB = z;
            return this;
        }

        /* renamed from: e */
        public a m3725e(int... iArr) {
            for (int i2 : iArr) {
                boolean z = true;
                if (i2 != 2 && i2 != 1) {
                    z = false;
                }
                C1383a.checkArgument(z);
            }
            this.f2663sG = (int[]) iArr.clone();
            return this;
        }

        /* renamed from: L */
        public a m3722L(boolean z) {
            this.f2665si = z;
            return this;
        }

        /* renamed from: a */
        public C1066c m3724a(InterfaceC1081r interfaceC1081r) {
            return new C1066c(this.f2661ey, this.f2662sF, interfaceC1081r, this.f2666sk, this.f2660eB, this.f2663sG, this.f2665si, this.f2667sm, this.f2664sJ);
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.c$d */
    public static final class d extends Exception {
        private d(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    private C1066c(UUID uuid, InterfaceC1076m.c cVar, InterfaceC1081r interfaceC1081r, HashMap<String, String> hashMap, boolean z, int[] iArr, boolean z2, InterfaceC1377v interfaceC1377v, long j2) {
        C1383a.checkNotNull(uuid);
        C1383a.checkArgument(!C1253h.f4076ak.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f2639ey = uuid;
        this.f2641sF = cVar;
        this.f2658sn = interfaceC1081r;
        this.f2656sk = hashMap;
        this.f2638eB = z;
        this.f2642sG = iArr;
        this.f2655si = z2;
        this.f2657sm = interfaceC1377v;
        this.f2643sH = new f();
        this.f2644sI = new g();
        this.f2640rm = 0;
        this.f2646sK = new ArrayList();
        this.f2647sL = C0966aq.m3391gT();
        this.f2648sM = C0966aq.m3391gT();
        this.f2645sJ = j2;
    }

    /* renamed from: a */
    public void m3717a(int i2, byte[] bArr) {
        C1383a.checkState(this.f2646sK.isEmpty());
        if (i2 == 1 || i2 == 3) {
            C1383a.checkNotNull(bArr);
        }
        this.f2640rm = i2;
        this.f2659sv = bArr;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
    /* renamed from: aD */
    public final void mo3718aD() {
        int i2 = this.f2649sN;
        this.f2649sN = i2 + 1;
        if (i2 != 0) {
            return;
        }
        if (this.f2650sO == null) {
            InterfaceC1076m acquireExoMediaDrm = this.f2641sF.acquireExoMediaDrm(this.f2639ey);
            this.f2650sO = acquireExoMediaDrm;
            acquireExoMediaDrm.mo3767a(new b());
        } else if (this.f2645sJ != C7963C.TIME_UNSET) {
            for (int i3 = 0; i3 < this.f2646sK.size(); i3++) {
                this.f2646sK.get(i3).mo3670a((InterfaceC1070g.a) null);
            }
        }
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
    public final void release() {
        int i2 = this.f2649sN - 1;
        this.f2649sN = i2;
        if (i2 != 0) {
            return;
        }
        if (this.f2645sJ != C7963C.TIME_UNSET) {
            ArrayList arrayList = new ArrayList(this.f2646sK);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((C1065b) arrayList.get(i3)).mo3672b(null);
            }
        }
        m3711hD();
        m3712hE();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
    /* renamed from: a */
    public InterfaceC1071h.a mo3716a(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v) {
        C1383a.checkState(this.f2649sN > 0);
        m3696a(looper);
        e eVar = new e(aVar);
        eVar.m3729h(c1468v);
        return eVar;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
    /* renamed from: b */
    public InterfaceC1069f mo3719b(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v) {
        C1383a.checkState(this.f2649sN > 0);
        m3696a(looper);
        return m3692a(looper, aVar, c1468v, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public InterfaceC1069f m3692a(Looper looper, InterfaceC1070g.a aVar, C1468v c1468v, boolean z) {
        List<C1068e.a> list;
        m3701b(looper);
        if (c1468v.f5511dC == null) {
            return m3709h(C1413u.m6017ba(c1468v.f5539dz), z);
        }
        C1065b c1065b = null;
        Object[] objArr = 0;
        if (this.f2659sv == null) {
            list = m3695a((C1068e) C1383a.checkNotNull(c1468v.f5511dC), this.f2639ey, false);
            if (list.isEmpty()) {
                d dVar = new d(this.f2639ey);
                C1409q.m5997c("DefaultDrmSessionMgr", "DRM error", dVar);
                if (aVar != null) {
                    aVar.m3758j(dVar);
                }
                return new C1075l(new InterfaceC1069f.a(dVar, AdError.AD_ASSETS_UNSUPPORTED_TYPE_ERROR_CODE));
            }
        } else {
            list = null;
        }
        if (!this.f2638eB) {
            c1065b = this.f2652sQ;
        } else {
            Iterator<C1065b> it = this.f2646sK.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1065b next = it.next();
                if (C1392ai.m5926r(next.f2609se, list)) {
                    c1065b = next;
                    break;
                }
            }
        }
        if (c1065b == null) {
            c1065b = m3691a(list, false, aVar, z);
            if (!this.f2638eB) {
                this.f2652sQ = c1065b;
            }
            this.f2646sK.add(c1065b);
        } else {
            c1065b.mo3670a(aVar);
        }
        return c1065b;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h
    /* renamed from: g */
    public int mo3720g(C1468v c1468v) {
        int mo3773hN = ((InterfaceC1076m) C1383a.checkNotNull(this.f2650sO)).mo3773hN();
        if (c1468v.f5511dC == null) {
            if (C1392ai.m5894c(this.f2642sG, C1413u.m6017ba(c1468v.f5539dz)) != -1) {
                return mo3773hN;
            }
            return 0;
        }
        if (m3702b(c1468v.f5511dC)) {
            return mo3773hN;
        }
        return 1;
    }

    /* renamed from: h */
    private InterfaceC1069f m3709h(int i2, boolean z) {
        InterfaceC1076m interfaceC1076m = (InterfaceC1076m) C1383a.checkNotNull(this.f2650sO);
        if ((interfaceC1076m.mo3773hN() == 2 && C1077n.f2706to) || C1392ai.m5894c(this.f2642sG, i2) == -1 || interfaceC1076m.mo3773hN() == 1) {
            return null;
        }
        C1065b c1065b = this.f2651sP;
        if (c1065b == null) {
            C1065b m3691a = m3691a((List<C1068e.a>) AbstractC0992s.m3514ga(), true, (InterfaceC1070g.a) null, z);
            this.f2646sK.add(m3691a);
            this.f2651sP = m3691a;
        } else {
            c1065b.mo3670a((InterfaceC1070g.a) null);
        }
        return this.f2651sP;
    }

    /* renamed from: b */
    private boolean m3702b(C1068e c1068e) {
        if (this.f2659sv != null) {
            return true;
        }
        if (m3695a(c1068e, this.f2639ey, true).isEmpty()) {
            if (c1068e.f2686td != 1 || !c1068e.m3736bC(0).m3739a(C1253h.f4076ak)) {
                return false;
            }
            C1409q.m6001h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f2639ey);
        }
        String str = c1068e.f2685tc;
        if (str == null || C7963C.CENC_TYPE_cenc.equals(str)) {
            return true;
        }
        return C7963C.CENC_TYPE_cbcs.equals(str) ? C1392ai.acV >= 25 : (C7963C.CENC_TYPE_cbc1.equals(str) || C7963C.CENC_TYPE_cens.equals(str)) ? false : true;
    }

    /* renamed from: a */
    private synchronized void m3696a(Looper looper) {
        Looper looper2 = this.f2637co;
        if (looper2 == null) {
            this.f2637co = looper;
            this.f2653sR = new Handler(looper);
        } else {
            C1383a.checkState(looper2 == looper);
            C1383a.checkNotNull(this.f2653sR);
        }
    }

    /* renamed from: b */
    private void m3701b(Looper looper) {
        if (this.f2654sS == null) {
            this.f2654sS = new c(looper);
        }
    }

    /* renamed from: a */
    private C1065b m3691a(List<C1068e.a> list, boolean z, InterfaceC1070g.a aVar, boolean z2) {
        C1065b m3690a = m3690a(list, z, aVar);
        if (m3698a(m3690a) && !this.f2648sM.isEmpty()) {
            m3710hC();
            m3697a(m3690a, aVar);
            m3690a = m3690a(list, z, aVar);
        }
        if (!m3698a(m3690a) || !z2 || this.f2647sL.isEmpty()) {
            return m3690a;
        }
        m3711hD();
        if (!this.f2648sM.isEmpty()) {
            m3710hC();
        }
        m3697a(m3690a, aVar);
        return m3690a(list, z, aVar);
    }

    /* renamed from: a */
    private static boolean m3698a(InterfaceC1069f interfaceC1069f) {
        return interfaceC1069f.mo3669P() == 1 && (C1392ai.acV < 19 || (((InterfaceC1069f.a) C1383a.checkNotNull(interfaceC1069f.mo3677ht())).getCause() instanceof ResourceBusyException));
    }

    /* renamed from: a */
    private void m3697a(InterfaceC1069f interfaceC1069f, InterfaceC1070g.a aVar) {
        interfaceC1069f.mo3672b(aVar);
        if (this.f2645sJ != C7963C.TIME_UNSET) {
            interfaceC1069f.mo3672b(null);
        }
    }

    /* renamed from: hC */
    private void m3710hC() {
        AbstractC0973ax it = AbstractC0996w.m3562e(this.f2648sM).iterator();
        while (it.hasNext()) {
            ((InterfaceC1069f) it.next()).mo3672b(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: hD */
    private void m3711hD() {
        AbstractC0973ax it = AbstractC0996w.m3562e(this.f2647sL).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    /* renamed from: a */
    private C1065b m3690a(List<C1068e.a> list, boolean z, InterfaceC1070g.a aVar) {
        C1383a.checkNotNull(this.f2650sO);
        C1065b c1065b = new C1065b(this.f2639ey, this.f2650sO, this.f2643sH, this.f2644sI, list, this.f2640rm, this.f2655si | z, z, this.f2659sv, this.f2656sk, this.f2658sn, (Looper) C1383a.checkNotNull(this.f2637co), this.f2657sm);
        c1065b.mo3670a(aVar);
        if (this.f2645sJ != C7963C.TIME_UNSET) {
            c1065b.mo3670a((InterfaceC1070g.a) null);
        }
        return c1065b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hE */
    public void m3712hE() {
        if (this.f2650sO != null && this.f2649sN == 0 && this.f2646sK.isEmpty() && this.f2647sL.isEmpty()) {
            ((InterfaceC1076m) C1383a.checkNotNull(this.f2650sO)).release();
            this.f2650sO = null;
        }
    }

    /* renamed from: a */
    private static List<C1068e.a> m3695a(C1068e c1068e, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(c1068e.f2686td);
        for (int i2 = 0; i2 < c1068e.f2686td; i2++) {
            C1068e.a m3736bC = c1068e.m3736bC(i2);
            if ((m3736bC.m3739a(uuid) || (C1253h.f4077al.equals(uuid) && m3736bC.m3739a(C1253h.f4076ak))) && (m3736bC.f2691tf != null || z)) {
                arrayList.add(m3736bC);
            }
        }
        return arrayList;
    }

    /* renamed from: com.applovin.exoplayer2.d.c$c */
    private class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (C1065b c1065b : C1066c.this.f2646sK) {
                if (c1065b.m3681n(bArr)) {
                    c1065b.m3673bB(message.what);
                    return;
                }
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.c$f */
    private class f implements C1065b.a {

        /* renamed from: sW */
        private final Set<C1065b> f2675sW = new HashSet();

        /* renamed from: sX */
        private C1065b f2676sX;

        public f() {
        }

        @Override // com.applovin.exoplayer2.p027d.C1065b.a
        /* renamed from: b */
        public void mo3683b(C1065b c1065b) {
            this.f2675sW.add(c1065b);
            if (this.f2676sX != null) {
                return;
            }
            this.f2676sX = c1065b;
            c1065b.m3674hq();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.p027d.C1065b.a
        /* renamed from: hr */
        public void mo3684hr() {
            this.f2676sX = null;
            AbstractC0992s m3512d = AbstractC0992s.m3512d(this.f2675sW);
            this.f2675sW.clear();
            AbstractC0973ax it = m3512d.iterator();
            while (it.hasNext()) {
                ((C1065b) it.next()).m3675hr();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.applovin.exoplayer2.p027d.C1065b.a
        /* renamed from: a */
        public void mo3682a(Exception exc, boolean z) {
            this.f2676sX = null;
            AbstractC0992s m3512d = AbstractC0992s.m3512d(this.f2675sW);
            this.f2675sW.clear();
            AbstractC0973ax it = m3512d.iterator();
            while (it.hasNext()) {
                ((C1065b) it.next()).m3671a(exc, z);
            }
        }

        /* renamed from: c */
        public void m3730c(C1065b c1065b) {
            this.f2675sW.remove(c1065b);
            if (this.f2676sX == c1065b) {
                this.f2676sX = null;
                if (this.f2675sW.isEmpty()) {
                    return;
                }
                C1065b next = this.f2675sW.iterator().next();
                this.f2676sX = next;
                next.m3674hq();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.d.c$g */
    class g implements C1065b.b {
        private g() {
        }

        @Override // com.applovin.exoplayer2.p027d.C1065b.b
        /* renamed from: a */
        public void mo3685a(C1065b c1065b, int i2) {
            if (C1066c.this.f2645sJ != C7963C.TIME_UNSET) {
                C1066c.this.f2648sM.remove(c1065b);
                ((Handler) C1383a.checkNotNull(C1066c.this.f2653sR)).removeCallbacksAndMessages(c1065b);
            }
        }

        @Override // com.applovin.exoplayer2.p027d.C1065b.b
        /* renamed from: b */
        public void mo3686b(final C1065b c1065b, int i2) {
            if (i2 == 1 && C1066c.this.f2649sN > 0 && C1066c.this.f2645sJ != C7963C.TIME_UNSET) {
                C1066c.this.f2648sM.add(c1065b);
                ((Handler) C1383a.checkNotNull(C1066c.this.f2653sR)).postAtTime(new Runnable() { // from class: com.applovin.exoplayer2.d.c$g$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1065b.this.mo3672b(null);
                    }
                }, c1065b, SystemClock.uptimeMillis() + C1066c.this.f2645sJ);
            } else if (i2 == 0) {
                C1066c.this.f2646sK.remove(c1065b);
                if (C1066c.this.f2651sP == c1065b) {
                    C1066c.this.f2651sP = null;
                }
                if (C1066c.this.f2652sQ == c1065b) {
                    C1066c.this.f2652sQ = null;
                }
                C1066c.this.f2643sH.m3730c(c1065b);
                if (C1066c.this.f2645sJ != C7963C.TIME_UNSET) {
                    ((Handler) C1383a.checkNotNull(C1066c.this.f2653sR)).removeCallbacksAndMessages(c1065b);
                    C1066c.this.f2648sM.remove(c1065b);
                }
            }
            C1066c.this.m3712hE();
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.c$b */
    private class b implements InterfaceC1076m.b {
        private b() {
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m.b
        /* renamed from: a */
        public void mo3726a(InterfaceC1076m interfaceC1076m, byte[] bArr, int i2, int i3, byte[] bArr2) {
            ((c) C1383a.checkNotNull(C1066c.this.f2654sS)).obtainMessage(i2, bArr).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.applovin.exoplayer2.d.c$e */
    class e implements InterfaceC1071h.a {

        /* renamed from: sU */
        private final InterfaceC1070g.a f2671sU;

        /* renamed from: sV */
        private InterfaceC1069f f2672sV;

        /* renamed from: sy */
        private boolean f2673sy;

        public e(InterfaceC1070g.a aVar) {
            this.f2671sU = aVar;
        }

        /* renamed from: h */
        public void m3729h(final C1468v c1468v) {
            ((Handler) C1383a.checkNotNull(C1066c.this.f2653sR)).post(new Runnable() { // from class: com.applovin.exoplayer2.d.c$e$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1066c.e.this.m3728i(c1468v);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public /* synthetic */ void m3728i(C1468v c1468v) {
            if (C1066c.this.f2649sN == 0 || this.f2673sy) {
                return;
            }
            C1066c c1066c = C1066c.this;
            this.f2672sV = c1066c.m3692a((Looper) C1383a.checkNotNull(c1066c.f2637co), this.f2671sU, c1468v, false);
            C1066c.this.f2647sL.add(this);
        }

        @Override // com.applovin.exoplayer2.p027d.InterfaceC1071h.a
        public void release() {
            C1392ai.m5868a((Handler) C1383a.checkNotNull(C1066c.this.f2653sR), new Runnable() { // from class: com.applovin.exoplayer2.d.c$e$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1066c.e.this.m3727hF();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: hF */
        public /* synthetic */ void m3727hF() {
            if (this.f2673sy) {
                return;
            }
            InterfaceC1069f interfaceC1069f = this.f2672sV;
            if (interfaceC1069f != null) {
                interfaceC1069f.mo3672b(this.f2671sU);
            }
            C1066c.this.f2647sL.remove(this);
            this.f2673sy = true;
        }
    }
}
