package com.applovin.exoplayer2.p027d;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p027d.InterfaceC1076m;
import com.applovin.exoplayer2.p048h.C1271j;
import com.applovin.exoplayer2.p048h.C1274m;
import com.applovin.exoplayer2.p062k.InterfaceC1377v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1401i;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.InterfaceC1400h;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.b */
/* loaded from: classes.dex */
class C1065b implements InterfaceC1069f {

    /* renamed from: Z */
    private int f2606Z;

    /* renamed from: ey */
    final UUID f2607ey;

    /* renamed from: rm */
    private final int f2608rm;

    /* renamed from: se */
    public final List<C1068e.a> f2609se;

    /* renamed from: sf */
    private final InterfaceC1076m f2610sf;

    /* renamed from: sg */
    private final a f2611sg;

    /* renamed from: sh */
    private final b f2612sh;

    /* renamed from: si */
    private final boolean f2613si;

    /* renamed from: sj */
    private final boolean f2614sj;

    /* renamed from: sk */
    private final HashMap<String, String> f2615sk;

    /* renamed from: sl */
    private final C1401i<InterfaceC1070g.a> f2616sl;

    /* renamed from: sm */
    private final InterfaceC1377v f2617sm;

    /* renamed from: sn */
    final InterfaceC1081r f2618sn;

    /* renamed from: so */
    final e f2619so;

    /* renamed from: sp */
    private int f2620sp;

    /* renamed from: sq */
    private HandlerThread f2621sq;

    /* renamed from: sr */
    private c f2622sr;

    /* renamed from: ss */
    private InterfaceC0940b f2623ss;

    /* renamed from: st */
    private InterfaceC1069f.a f2624st;

    /* renamed from: su */
    private byte[] f2625su;

    /* renamed from: sv */
    private byte[] f2626sv;

    /* renamed from: sw */
    private InterfaceC1076m.a f2627sw;

    /* renamed from: sx */
    private InterfaceC1076m.d f2628sx;

    /* renamed from: com.applovin.exoplayer2.d.b$a */
    public interface a {
        /* renamed from: a */
        void mo3682a(Exception exc, boolean z);

        /* renamed from: b */
        void mo3683b(C1065b c1065b);

        /* renamed from: hr */
        void mo3684hr();
    }

    /* renamed from: com.applovin.exoplayer2.d.b$b */
    public interface b {
        /* renamed from: a */
        void mo3685a(C1065b c1065b, int i2);

        /* renamed from: b */
        void mo3686b(C1065b c1065b, int i2);
    }

    /* renamed from: com.applovin.exoplayer2.d.b$f */
    public static final class f extends IOException {
        public f(Throwable th) {
            super(th);
        }
    }

    public C1065b(UUID uuid, InterfaceC1076m interfaceC1076m, a aVar, b bVar, List<C1068e.a> list, int i2, boolean z, boolean z2, byte[] bArr, HashMap<String, String> hashMap, InterfaceC1081r interfaceC1081r, Looper looper, InterfaceC1377v interfaceC1377v) {
        if (i2 == 1 || i2 == 3) {
            C1383a.checkNotNull(bArr);
        }
        this.f2607ey = uuid;
        this.f2611sg = aVar;
        this.f2612sh = bVar;
        this.f2610sf = interfaceC1076m;
        this.f2608rm = i2;
        this.f2613si = z;
        this.f2614sj = z2;
        if (bArr != null) {
            this.f2626sv = bArr;
            this.f2609se = null;
        } else {
            this.f2609se = Collections.unmodifiableList((List) C1383a.checkNotNull(list));
        }
        this.f2615sk = hashMap;
        this.f2618sn = interfaceC1081r;
        this.f2616sl = new C1401i<>();
        this.f2617sm = interfaceC1377v;
        this.f2606Z = 2;
        this.f2619so = new e(looper);
    }

    /* renamed from: n */
    public boolean m3681n(byte[] bArr) {
        return Arrays.equals(this.f2625su, bArr);
    }

    /* renamed from: bB */
    public void m3673bB(int i2) {
        if (i2 != 2) {
            return;
        }
        m3661hA();
    }

    /* renamed from: hq */
    public void m3674hq() {
        this.f2628sx = this.f2610sf.mo3772hM();
        ((c) C1392ai.m5848R(this.f2622sr)).m3688a(0, C1383a.checkNotNull(this.f2628sx), true);
    }

    /* renamed from: hr */
    public void m3675hr() {
        if (m3663hx()) {
            m3651J(true);
        }
    }

    /* renamed from: a */
    public void m3671a(Exception exc, boolean z) {
        m3656a(exc, z ? 1 : 3);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: P */
    public final int mo3669P() {
        return this.f2606Z;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hs */
    public boolean mo3676hs() {
        return this.f2613si;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: ht */
    public final InterfaceC1069f.a mo3677ht() {
        if (this.f2606Z == 1) {
            return this.f2624st;
        }
        return null;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hu */
    public final UUID mo3678hu() {
        return this.f2607ey;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hv */
    public final InterfaceC0940b mo3679hv() {
        return this.f2623ss;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hw */
    public Map<String, String> mo3680hw() {
        byte[] bArr = this.f2625su;
        if (bArr == null) {
            return null;
        }
        return this.f2610sf.mo3776r(bArr);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: A */
    public boolean mo3668A(String str) {
        return this.f2610sf.mo3768a((byte[]) C1383a.m5792N(this.f2625su), str);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: a */
    public void mo3670a(InterfaceC1070g.a aVar) {
        C1383a.checkState(this.f2620sp >= 0);
        if (aVar != null) {
            this.f2616sl.add(aVar);
        }
        int i2 = this.f2620sp + 1;
        this.f2620sp = i2;
        if (i2 == 1) {
            C1383a.checkState(this.f2606Z == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f2621sq = handlerThread;
            handlerThread.start();
            this.f2622sr = new c(this.f2621sq.getLooper());
            if (m3663hx()) {
                m3651J(true);
            }
        } else if (aVar != null && m3662hB() && this.f2616sl.m5955P(aVar) == 1) {
            aVar.m3752bF(this.f2606Z);
        }
        this.f2612sh.mo3685a(this, this.f2620sp);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: b */
    public void mo3672b(InterfaceC1070g.a aVar) {
        C1383a.checkState(this.f2620sp > 0);
        int i2 = this.f2620sp - 1;
        this.f2620sp = i2;
        if (i2 == 0) {
            this.f2606Z = 0;
            ((e) C1392ai.m5848R(this.f2619so)).removeCallbacksAndMessages(null);
            ((c) C1392ai.m5848R(this.f2622sr)).release();
            this.f2622sr = null;
            ((HandlerThread) C1392ai.m5848R(this.f2621sq)).quit();
            this.f2621sq = null;
            this.f2623ss = null;
            this.f2624st = null;
            this.f2627sw = null;
            this.f2628sx = null;
            byte[] bArr = this.f2625su;
            if (bArr != null) {
                this.f2610sf.mo3774p(bArr);
                this.f2625su = null;
            }
        }
        if (aVar != null) {
            this.f2616sl.m5954O(aVar);
            if (this.f2616sl.m5955P(aVar) == 0) {
                aVar.m3757hJ();
            }
        }
        this.f2612sh.mo3686b(this, this.f2620sp);
    }

    /* renamed from: hx */
    private boolean m3663hx() {
        if (m3662hB()) {
            return true;
        }
        try {
            byte[] mo3771hL = this.f2610sf.mo3771hL();
            this.f2625su = mo3771hL;
            this.f2623ss = this.f2610sf.mo3777s(mo3771hL);
            final int i2 = 3;
            this.f2606Z = 3;
            m3655a(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda2
                @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
                public final void accept(Object obj) {
                    ((InterfaceC1070g.a) obj).m3752bF(i2);
                }
            });
            C1383a.checkNotNull(this.f2625su);
            return true;
        } catch (NotProvisionedException unused) {
            this.f2611sg.mo3683b(this);
            return false;
        } catch (Exception e2) {
            m3656a(e2, 1);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m3666o(Object obj, Object obj2) {
        if (obj == this.f2628sx) {
            if (this.f2606Z == 2 || m3662hB()) {
                this.f2628sx = null;
                if (obj2 instanceof Exception) {
                    this.f2611sg.mo3682a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f2610sf.mo3775q((byte[]) obj2);
                    this.f2611sg.mo3684hr();
                } catch (Exception e2) {
                    this.f2611sg.mo3682a(e2, true);
                }
            }
        }
    }

    /* renamed from: J */
    private void m3651J(boolean z) {
        if (this.f2614sj) {
            return;
        }
        byte[] bArr = (byte[]) C1392ai.m5848R(this.f2625su);
        int i2 = this.f2608rm;
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                if (this.f2626sv == null || m3664hy()) {
                    m3658a(bArr, 2, z);
                    return;
                }
                return;
            }
            if (i2 != 3) {
                return;
            }
            C1383a.checkNotNull(this.f2626sv);
            C1383a.checkNotNull(this.f2625su);
            m3658a(this.f2626sv, 3, z);
            return;
        }
        if (this.f2626sv == null) {
            m3658a(bArr, 1, z);
            return;
        }
        if (this.f2606Z == 4 || m3664hy()) {
            long m3665hz = m3665hz();
            if (this.f2608rm == 0 && m3665hz <= 60) {
                C1409q.m5999f("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + m3665hz);
                m3658a(bArr, 2, z);
                return;
            }
            if (m3665hz <= 0) {
                m3656a(new C1080q(), 2);
            } else {
                this.f2606Z = 4;
                m3655a(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda3
                    @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
                    public final void accept(Object obj) {
                        ((InterfaceC1070g.a) obj).m3755hH();
                    }
                });
            }
        }
    }

    /* renamed from: hy */
    private boolean m3664hy() {
        try {
            this.f2610sf.mo3770b(this.f2625su, this.f2626sv);
            return true;
        } catch (Exception e2) {
            m3656a(e2, 1);
            return false;
        }
    }

    /* renamed from: hz */
    private long m3665hz() {
        if (!C1253h.f4078am.equals(this.f2607ey)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) C1383a.checkNotNull(C1084u.m3802b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    /* renamed from: a */
    private void m3658a(byte[] bArr, int i2, boolean z) {
        try {
            this.f2627sw = this.f2610sf.mo3766a(bArr, this.f2609se, i2, this.f2615sk);
            ((c) C1392ai.m5848R(this.f2622sr)).m3688a(1, C1383a.checkNotNull(this.f2627sw), z);
        } catch (Exception e2) {
            m3660b(e2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m3667p(Object obj, Object obj2) {
        if (obj == this.f2627sw && m3662hB()) {
            this.f2627sw = null;
            if (obj2 instanceof Exception) {
                m3660b((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f2608rm == 3) {
                    this.f2610sf.mo3769a((byte[]) C1392ai.m5848R(this.f2626sv), bArr);
                    m3655a(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda0
                        @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
                        public final void accept(Object obj3) {
                            ((InterfaceC1070g.a) obj3).m3756hI();
                        }
                    });
                    return;
                }
                byte[] mo3769a = this.f2610sf.mo3769a(this.f2625su, bArr);
                int i2 = this.f2608rm;
                if ((i2 == 2 || (i2 == 0 && this.f2626sv != null)) && mo3769a != null && mo3769a.length != 0) {
                    this.f2626sv = mo3769a;
                }
                this.f2606Z = 4;
                m3655a(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda1
                    @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
                    public final void accept(Object obj3) {
                        ((InterfaceC1070g.a) obj3).m3754hG();
                    }
                });
            } catch (Exception e2) {
                m3660b(e2, true);
            }
        }
    }

    /* renamed from: hA */
    private void m3661hA() {
        if (this.f2608rm == 0 && this.f2606Z == 4) {
            C1392ai.m5848R(this.f2625su);
            m3651J(false);
        }
    }

    /* renamed from: b */
    private void m3660b(Exception exc, boolean z) {
        if (exc instanceof NotProvisionedException) {
            this.f2611sg.mo3683b(this);
        } else {
            m3656a(exc, z ? 1 : 2);
        }
    }

    /* renamed from: a */
    private void m3656a(final Exception exc, int i2) {
        this.f2624st = new InterfaceC1069f.a(exc, C1073j.m3760b(exc, i2));
        C1409q.m5997c("DefaultDrmSession", "DRM session error", exc);
        m3655a(new InterfaceC1400h() { // from class: com.applovin.exoplayer2.d.b$$ExternalSyntheticLambda4
            @Override // com.applovin.exoplayer2.p063l.InterfaceC1400h
            public final void accept(Object obj) {
                ((InterfaceC1070g.a) obj).m3758j(exc);
            }
        });
        if (this.f2606Z != 4) {
            this.f2606Z = 1;
        }
    }

    /* renamed from: hB */
    private boolean m3662hB() {
        int i2 = this.f2606Z;
        return i2 == 3 || i2 == 4;
    }

    /* renamed from: a */
    private void m3655a(InterfaceC1400h<InterfaceC1070g.a> interfaceC1400h) {
        Iterator<InterfaceC1070g.a> it = this.f2616sl.m5956gN().iterator();
        while (it.hasNext()) {
            interfaceC1400h.accept(it.next());
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.b$e */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i2 = message.what;
            if (i2 == 0) {
                C1065b.this.m3666o(obj, obj2);
            } else {
                if (i2 != 1) {
                    return;
                }
                C1065b.this.m3667p(obj, obj2);
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.b$c */
    private class c extends Handler {

        /* renamed from: sy */
        private boolean f2629sy;

        public c(Looper looper) {
            super(looper);
        }

        /* renamed from: a */
        void m3688a(int i2, Object obj, boolean z) {
            obtainMessage(i2, new d(C1271j.m4978kV(), z, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Throwable th;
            d dVar = (d) message.obj;
            try {
                int i2 = message.what;
                if (i2 == 0) {
                    th = C1065b.this.f2618sn.mo3799a(C1065b.this.f2607ey, (InterfaceC1076m.d) dVar.f2634sD);
                } else if (i2 == 1) {
                    th = C1065b.this.f2618sn.mo3798a(C1065b.this.f2607ey, (InterfaceC1076m.a) dVar.f2634sD);
                } else {
                    throw new RuntimeException();
                }
            } catch (C1082s e2) {
                boolean m3687a = m3687a(message, e2);
                th = e2;
                if (m3687a) {
                    return;
                }
            } catch (Exception e3) {
                C1409q.m5996b("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e3);
                th = e3;
            }
            C1065b.this.f2617sm.mo5746bm(dVar.f2631sA);
            synchronized (this) {
                if (!this.f2629sy) {
                    C1065b.this.f2619so.obtainMessage(message.what, Pair.create(dVar.f2634sD, th)).sendToTarget();
                }
            }
        }

        /* renamed from: a */
        private boolean m3687a(Message message, C1082s c1082s) {
            IOException fVar;
            d dVar = (d) message.obj;
            if (!dVar.f2632sB) {
                return false;
            }
            dVar.f2635sE++;
            if (dVar.f2635sE > C1065b.this.f2617sm.mo5747fl(3)) {
                return false;
            }
            C1271j c1271j = new C1271j(dVar.f2631sA, c1082s.f2718tw, c1082s.f2719tx, c1082s.f2720ty, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f2633sC, c1082s.f2721tz);
            C1274m c1274m = new C1274m(3);
            if (c1082s.getCause() instanceof IOException) {
                fVar = (IOException) c1082s.getCause();
            } else {
                fVar = new f(c1082s.getCause());
            }
            long mo5745a = C1065b.this.f2617sm.mo5745a(new InterfaceC1377v.a(c1271j, c1274m, fVar, dVar.f2635sE));
            if (mo5745a == C7963C.TIME_UNSET) {
                return false;
            }
            synchronized (this) {
                if (this.f2629sy) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(message), mo5745a);
                return true;
            }
        }

        public synchronized void release() {
            removeCallbacksAndMessages(null);
            this.f2629sy = true;
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.b$d */
    private static final class d {

        /* renamed from: sA */
        public final long f2631sA;

        /* renamed from: sB */
        public final boolean f2632sB;

        /* renamed from: sC */
        public final long f2633sC;

        /* renamed from: sD */
        public final Object f2634sD;

        /* renamed from: sE */
        public int f2635sE;

        public d(long j2, boolean z, long j3, Object obj) {
            this.f2631sA = j2;
            this.f2632sB = z;
            this.f2633sC = j3;
            this.f2634sD = obj;
        }
    }
}
