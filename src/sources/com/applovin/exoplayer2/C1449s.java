package com.applovin.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.C0890ah;
import com.applovin.exoplayer2.C0897ao;
import com.applovin.exoplayer2.C1419m;
import com.applovin.exoplayer2.InterfaceC0900ar;
import com.applovin.exoplayer2.common.base.Supplier;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.C0966aq;
import com.applovin.exoplayer2.p022a.C0881a;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.C1261b;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1285x;
import com.applovin.exoplayer2.p048h.InterfaceC1287z;
import com.applovin.exoplayer2.p051i.C1340m;
import com.applovin.exoplayer2.p061j.AbstractC1351j;
import com.applovin.exoplayer2.p061j.C1352k;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.C1365j;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1391ah;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.applovin.exoplayer2.p063l.InterfaceC1407o;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.exoplayer2.s */
/* loaded from: classes.dex */
final class C1449s implements Handler.Callback, C0890ah.d, C0897ao.a, InterfaceC1275n.a, AbstractC1351j.a, C1419m.a {

    /* renamed from: U */
    private final AbstractC0935ba.c f5217U;

    /* renamed from: aT */
    private final long f5218aT;

    /* renamed from: aU */
    private final boolean f5219aU;

    /* renamed from: bB */
    private final InterfaceC0900ar[] f5220bB;

    /* renamed from: bC */
    private final AbstractC1351j f5221bC;

    /* renamed from: bE */
    private final e f5222bE;

    /* renamed from: bI */
    private final AbstractC0935ba.a f5223bI;

    /* renamed from: bO */
    private final InterfaceC1359d f5224bO;

    /* renamed from: bR */
    private final InterfaceC1396d f5225bR;

    /* renamed from: bS */
    private int f5226bS;

    /* renamed from: bT */
    private boolean f5227bT;

    /* renamed from: bY */
    private C0904av f5228bY;

    /* renamed from: bz */
    private final C1352k f5229bz;

    /* renamed from: cA */
    private boolean f5230cA;

    /* renamed from: cB */
    private boolean f5231cB;

    /* renamed from: cC */
    private boolean f5232cC;

    /* renamed from: cD */
    private boolean f5233cD;

    /* renamed from: cE */
    private int f5234cE;

    /* renamed from: cF */
    private g f5235cF;

    /* renamed from: cG */
    private long f5236cG;

    /* renamed from: cH */
    private int f5237cH;

    /* renamed from: cI */
    private boolean f5238cI;

    /* renamed from: cJ */
    private C1446p f5239cJ;

    /* renamed from: cK */
    private long f5240cK;

    /* renamed from: cd */
    private C0894al f5241cd;

    /* renamed from: cj */
    private final Set<InterfaceC0900ar> f5242cj;

    /* renamed from: ck */
    private final InterfaceC0901as[] f5243ck;

    /* renamed from: cl */
    private final InterfaceC0883aa f5244cl;

    /* renamed from: cm */
    private final InterfaceC1407o f5245cm;

    /* renamed from: cn */
    private final HandlerThread f5246cn;

    /* renamed from: co */
    private final Looper f5247co;

    /* renamed from: cp */
    private final C1419m f5248cp;

    /* renamed from: cq */
    private final ArrayList<c> f5249cq;

    /* renamed from: cr */
    private final C0888af f5250cr;

    /* renamed from: cs */
    private final C0890ah f5251cs;

    /* renamed from: ct */
    private final InterfaceC1472z f5252ct;

    /* renamed from: cu */
    private final long f5253cu;

    /* renamed from: cv */
    private d f5254cv;

    /* renamed from: cw */
    private boolean f5255cw;

    /* renamed from: cx */
    private boolean f5256cx;

    /* renamed from: cy */
    private boolean f5257cy;

    /* renamed from: cz */
    private boolean f5258cz;

    /* renamed from: com.applovin.exoplayer2.s$b */
    private static class b {

        /* renamed from: C */
        public final InterfaceC1287z f5264C;

        /* renamed from: cP */
        public final int f5265cP;

        /* renamed from: cQ */
        public final int f5266cQ;

        /* renamed from: cR */
        public final int f5267cR;
    }

    /* renamed from: com.applovin.exoplayer2.s$e */
    public interface e {
        void onPlaybackInfoUpdate(d dVar);
    }

    /* renamed from: com.applovin.exoplayer2.s$d */
    public static final class d {

        /* renamed from: cW */
        private boolean f5272cW;

        /* renamed from: cX */
        public int f5273cX;

        /* renamed from: cY */
        public boolean f5274cY;

        /* renamed from: cZ */
        public int f5275cZ;

        /* renamed from: cd */
        public C0894al f5276cd;

        /* renamed from: da */
        public boolean f5277da;

        /* renamed from: db */
        public int f5278db;

        public d(C0894al c0894al) {
            this.f5276cd = c0894al;
        }

        /* renamed from: x */
        public void m6472x(int i2) {
            this.f5272cW |= i2 > 0;
            this.f5273cX += i2;
        }

        /* renamed from: d */
        public void m6471d(C0894al c0894al) {
            this.f5272cW |= this.f5276cd != c0894al;
            this.f5276cd = c0894al;
        }

        /* renamed from: y */
        public void m6473y(int i2) {
            if (this.f5274cY && this.f5275cZ != 5) {
                C1383a.checkArgument(i2 == 5);
                return;
            }
            this.f5272cW = true;
            this.f5274cY = true;
            this.f5275cZ = i2;
        }

        /* renamed from: z */
        public void m6474z(int i2) {
            this.f5272cW = true;
            this.f5277da = true;
            this.f5278db = i2;
        }
    }

    public C1449s(InterfaceC0900ar[] interfaceC0900arArr, AbstractC1351j abstractC1351j, C1352k c1352k, InterfaceC0883aa interfaceC0883aa, InterfaceC1359d interfaceC1359d, int i2, boolean z, C0881a c0881a, C0904av c0904av, InterfaceC1472z interfaceC1472z, long j2, boolean z2, Looper looper, InterfaceC1396d interfaceC1396d, e eVar) {
        this.f5222bE = eVar;
        this.f5220bB = interfaceC0900arArr;
        this.f5221bC = abstractC1351j;
        this.f5229bz = c1352k;
        this.f5244cl = interfaceC0883aa;
        this.f5224bO = interfaceC1359d;
        this.f5226bS = i2;
        this.f5227bT = z;
        this.f5228bY = c0904av;
        this.f5252ct = interfaceC1472z;
        this.f5253cu = j2;
        this.f5240cK = j2;
        this.f5256cx = z2;
        this.f5225bR = interfaceC1396d;
        this.f5218aT = interfaceC0883aa.mo2448as();
        this.f5219aU = interfaceC0883aa.mo2449at();
        C0894al m2655a = C0894al.m2655a(c1352k);
        this.f5241cd = m2655a;
        this.f5254cv = new d(m2655a);
        this.f5243ck = new InterfaceC0901as[interfaceC0900arArr.length];
        for (int i3 = 0; i3 < interfaceC0900arArr.length; i3++) {
            interfaceC0900arArr[i3].mo2771p(i3);
            this.f5243ck[i3] = interfaceC0900arArr[i3].mo2753N();
        }
        this.f5248cp = new C1419m(this, interfaceC1396d);
        this.f5249cq = new ArrayList<>();
        this.f5242cj = C0966aq.m3391gT();
        this.f5217U = new AbstractC0935ba.c();
        this.f5223bI = new AbstractC0935ba.a();
        abstractC1351j.m5656a(this, interfaceC1359d);
        this.f5238cI = true;
        Handler handler = new Handler(looper);
        this.f5250cr = new C0888af(c0881a, handler);
        this.f5251cs = new C0890ah(this, c0881a, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f5246cn = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f5247co = looper2;
        this.f5245cm = interfaceC1396d.mo5802a(looper2, this);
    }

    /* renamed from: j */
    public void m6461j(long j2) {
        this.f5240cK = j2;
    }

    /* renamed from: aD */
    public void m6455aD() {
        this.f5245cm.mo5815fr(0).mo5822oY();
    }

    /* renamed from: b */
    public void m6458b(boolean z, int i2) {
        this.f5245cm.mo5818j(1, z ? 1 : 0, i2).mo5822oY();
    }

    /* renamed from: u */
    public void m6463u(int i2) {
        this.f5245cm.mo5818j(11, i2, 0).mo5822oY();
    }

    /* renamed from: l */
    public void m6462l(boolean z) {
        this.f5245cm.mo5818j(12, z ? 1 : 0, 0).mo5822oY();
    }

    /* renamed from: b */
    public void m6456b(AbstractC0935ba abstractC0935ba, int i2, long j2) {
        this.f5245cm.mo5812c(3, new g(abstractC0935ba, i2, j2)).mo5822oY();
    }

    /* renamed from: W */
    public void m6452W() {
        this.f5245cm.mo5815fr(6).mo5822oY();
    }

    /* renamed from: a */
    public void m6454a(List<C0890ah.c> list, int i2, long j2, InterfaceC1287z interfaceC1287z) {
        this.f5245cm.mo5812c(17, new a(list, interfaceC1287z, i2, j2)).mo5822oY();
    }

    /* renamed from: a */
    public void m6453a(int i2, int i3, InterfaceC1287z interfaceC1287z) {
        this.f5245cm.mo5810a(20, i2, i3, interfaceC1287z).mo5822oY();
    }

    @Override // com.applovin.exoplayer2.C0897ao.a
    /* renamed from: a */
    public synchronized void mo2745a(C0897ao c0897ao) {
        if (!this.f5255cw && this.f5246cn.isAlive()) {
            this.f5245cm.mo5812c(14, c0897ao).mo5822oY();
            return;
        }
        C1409q.m6001h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c0897ao.m2731B(false);
    }

    /* renamed from: bg */
    public synchronized boolean m6459bg() {
        if (!this.f5255cw && this.f5246cn.isAlive()) {
            this.f5245cm.mo5816fs(7);
            m6371a(new Supplier() { // from class: com.applovin.exoplayer2.s$$ExternalSyntheticLambda1
                @Override // com.applovin.exoplayer2.common.base.Supplier
                public final Object get() {
                    Boolean m6407bO;
                    m6407bO = C1449s.this.m6407bO();
                    return m6407bO;
                }
            }, this.f5253cu);
            return this.f5255cw;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bO */
    public /* synthetic */ Boolean m6407bO() {
        return Boolean.valueOf(this.f5255cw);
    }

    /* renamed from: bh */
    public Looper m6460bh() {
        return this.f5247co;
    }

    @Override // com.applovin.exoplayer2.C0890ah.d
    /* renamed from: bi */
    public void mo2643bi() {
        this.f5245cm.mo5816fs(22);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n.a
    /* renamed from: a */
    public void mo4944a(InterfaceC1275n interfaceC1275n) {
        this.f5245cm.mo5812c(8, interfaceC1275n).mo5822oY();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1286y.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo4945a(InterfaceC1275n interfaceC1275n) {
        this.f5245cm.mo5812c(9, interfaceC1275n).mo5822oY();
    }

    @Override // com.applovin.exoplayer2.C1419m.a
    /* renamed from: b */
    public void mo6132b(C0895am c0895am) {
        this.f5245cm.mo5812c(16, c0895am).mo5822oY();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C0886ad m2606cs;
        try {
            switch (message.what) {
                case 0:
                    m6409bk();
                    break;
                case 1:
                    m6378a(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m6416br();
                    break;
                case 3:
                    m6377a((g) message.obj);
                    break;
                case 4:
                    m6428c((C0895am) message.obj);
                    break;
                case 5:
                    m6367a((C0904av) message.obj);
                    break;
                case 6:
                    m6392b(false, true);
                    break;
                case 7:
                    m6418bt();
                    return true;
                case 8:
                    m6431c((InterfaceC1275n) message.obj);
                    break;
                case 9:
                    m6434d((InterfaceC1275n) message.obj);
                    break;
                case 10:
                    m6419bu();
                    break;
                case 11:
                    m6451w(message.arg1);
                    break;
                case 12:
                    m6446p(message.arg1 != 0);
                    break;
                case 13:
                    m6379a(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m6389b((C0897ao) message.obj);
                    break;
                case 15:
                    m6432d((C0897ao) message.obj);
                    break;
                case 16:
                    m6365a((C0895am) message.obj, false);
                    break;
                case 17:
                    m6374a((a) message.obj);
                    break;
                case 18:
                    m6375a((a) message.obj, message.arg1);
                    break;
                case 19:
                    m6376a((b) message.obj);
                    break;
                case 20:
                    m6388b(message.arg1, message.arg2, (InterfaceC1287z) message.obj);
                    break;
                case 21:
                    m6373a((InterfaceC1287z) message.obj);
                    break;
                case 22:
                    m6410bl();
                    break;
                case 23:
                    m6444n(message.arg1 != 0);
                    break;
                case 24:
                    m6445o(message.arg1 == 1);
                    break;
                case 25:
                    m6413bo();
                    break;
                default:
                    return false;
            }
        } catch (C0891ai e2) {
            if (e2.f1775gn == 1) {
                r2 = e2.f1774gm ? 3001 : 3003;
            } else if (e2.f1775gn == 4) {
                r2 = e2.f1774gm ? 3002 : 3004;
            }
            m6391b(e2, r2);
        } catch (InterfaceC1069f.a e3) {
            m6391b(e3, e3.errorCode);
        } catch (C1261b e4) {
            m6391b(e4, 1002);
        } catch (C1365j e5) {
            m6391b(e5, e5.f4984tA);
        } catch (C1446p e6) {
            e = e6;
            if (e.f5173bs == 1 && (m2606cs = this.f5250cr.m2606cs()) != null) {
                e = e.m6297a(m2606cs.f1726fx.f1730fE);
            }
            if (e.f5179by && this.f5239cJ == null) {
                C1409q.m5996b("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f5239cJ = e;
                InterfaceC1407o interfaceC1407o = this.f5245cm;
                interfaceC1407o.mo5811a(interfaceC1407o.mo5812c(25, e));
            } else {
                C1446p c1446p = this.f5239cJ;
                if (c1446p != null) {
                    c1446p.addSuppressed(e);
                    e = this.f5239cJ;
                }
                C1409q.m5997c("ExoPlayerImplInternal", "Playback error", e);
                m6392b(true, false);
                this.f5241cd = this.f5241cd.m2659a(e);
            }
        } catch (IOException e7) {
            m6391b(e7, 2000);
        } catch (RuntimeException e8) {
            C1446p m6294a = C1446p.m6294a(e8, ((e8 instanceof IllegalStateException) || (e8 instanceof IllegalArgumentException)) ? 1004 : 1000);
            C1409q.m5997c("ExoPlayerImplInternal", "Playback error", m6294a);
            m6392b(true, false);
            this.f5241cd = this.f5241cd.m2659a(m6294a);
        }
        m6408bj();
        return true;
    }

    /* renamed from: b */
    private void m6391b(IOException iOException, int i2) {
        C1446p m6292a = C1446p.m6292a(iOException, i2);
        C0886ad m2605cr = this.f5250cr.m2605cr();
        if (m2605cr != null) {
            m6292a = m6292a.m6297a(m2605cr.f1726fx.f1730fE);
        }
        C1409q.m5997c("ExoPlayerImplInternal", "Playback error", m6292a);
        m6392b(false, false);
        this.f5241cd = this.f5241cd.m2659a(m6292a);
    }

    /* renamed from: a */
    private synchronized void m6371a(Supplier<Boolean> supplier, long j2) {
        long mo5803oK = this.f5225bR.mo5803oK() + j2;
        boolean z = false;
        while (!supplier.get().booleanValue() && j2 > 0) {
            try {
                this.f5225bR.mo5805oM();
                wait(j2);
            } catch (InterruptedException unused) {
                z = true;
            }
            j2 = mo5803oK - this.f5225bR.mo5803oK();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: v */
    private void m6450v(int i2) {
        if (this.f5241cd.f1792gs != i2) {
            this.f5241cd = this.f5241cd.m2657W(i2);
        }
    }

    /* renamed from: bj */
    private void m6408bj() {
        this.f5254cv.m6471d(this.f5241cd);
        if (this.f5254cv.f5272cW) {
            this.f5222bE.onPlaybackInfoUpdate(this.f5254cv);
            this.f5254cv = new d(this.f5241cd);
        }
    }

    /* renamed from: bk */
    private void m6409bk() {
        this.f5254cv.m6472x(1);
        m6380a(false, false, false, true);
        this.f5244cl.mo2445ap();
        m6450v(this.f5241cd.f1784ci.isEmpty() ? 4 : 2);
        this.f5251cs.m2634a(this.f5224bO.mo5682od());
        this.f5245cm.mo5816fs(2);
    }

    /* renamed from: a */
    private void m6374a(a aVar) throws C1446p {
        this.f5254cv.m6472x(1);
        if (aVar.f5262cN != -1) {
            this.f5235cF = new g(new C0898ap(aVar.f5261cM, aVar.f5260C), aVar.f5262cN, aVar.f5263cO);
        }
        m6370a(this.f5251cs.m2632a(aVar.f5261cM, aVar.f5260C), false);
    }

    /* renamed from: a */
    private void m6375a(a aVar, int i2) throws C1446p {
        this.f5254cv.m6472x(1);
        C0890ah c0890ah = this.f5251cs;
        if (i2 == -1) {
            i2 = c0890ah.m2638cx();
        }
        m6370a(c0890ah.m2631a(i2, aVar.f5261cM, aVar.f5260C), false);
    }

    /* renamed from: a */
    private void m6376a(b bVar) throws C1446p {
        this.f5254cv.m6472x(1);
        m6370a(this.f5251cs.m2630a(bVar.f5265cP, bVar.f5266cQ, bVar.f5267cR, bVar.f5264C), false);
    }

    /* renamed from: b */
    private void m6388b(int i2, int i3, InterfaceC1287z interfaceC1287z) throws C1446p {
        this.f5254cv.m6472x(1);
        m6370a(this.f5251cs.m2636c(i2, i3, interfaceC1287z), false);
    }

    /* renamed from: bl */
    private void m6410bl() throws C1446p {
        m6370a(this.f5251cs.m2639cy(), true);
    }

    /* renamed from: a */
    private void m6373a(InterfaceC1287z interfaceC1287z) throws C1446p {
        this.f5254cv.m6472x(1);
        m6370a(this.f5251cs.m2635b(interfaceC1287z), false);
    }

    /* renamed from: m */
    private void m6442m(boolean z) {
        for (C0886ad m2605cr = this.f5250cr.m2605cr(); m2605cr != null; m2605cr = m2605cr.m2568ci()) {
            for (InterfaceC1345d interfaceC1345d : m2605cr.m2570ck().f4928VE) {
                if (interfaceC1345d != null) {
                    interfaceC1345d.mo5533am(z);
                }
            }
        }
    }

    /* renamed from: a */
    private void m6378a(boolean z, int i2, boolean z2, int i3) throws C1446p {
        this.f5254cv.m6472x(z2 ? 1 : 0);
        this.f5254cv.m6474z(i3);
        this.f5241cd = this.f5241cd.m2662c(z, i2);
        this.f5258cz = false;
        m6442m(z);
        if (!m6406bN()) {
            m6412bn();
            m6414bp();
        } else if (this.f5241cd.f1792gs == 3) {
            m6411bm();
            this.f5245cm.mo5816fs(2);
        } else if (this.f5241cd.f1792gs == 2) {
            this.f5245cm.mo5816fs(2);
        }
    }

    /* renamed from: n */
    private void m6444n(boolean z) throws C1446p {
        this.f5256cx = z;
        m6397bE();
        if (!this.f5257cy || this.f5250cr.m2606cs() == this.f5250cr.m2605cr()) {
            return;
        }
        m6447q(true);
        m6449s(false);
    }

    /* renamed from: o */
    private void m6445o(boolean z) {
        if (z == this.f5233cD) {
            return;
        }
        this.f5233cD = z;
        int i2 = this.f5241cd.f1792gs;
        if (z || i2 == 4 || i2 == 1) {
            this.f5241cd = this.f5241cd.m2665u(z);
        } else {
            this.f5245cm.mo5816fs(2);
        }
    }

    /* renamed from: w */
    private void m6451w(int i2) throws C1446p {
        this.f5226bS = i2;
        if (!this.f5250cr.m2598a(this.f5241cd.f1784ci, i2)) {
            m6447q(true);
        }
        m6449s(false);
    }

    /* renamed from: p */
    private void m6446p(boolean z) throws C1446p {
        this.f5227bT = z;
        if (!this.f5250cr.m2602b(this.f5241cd.f1784ci, z)) {
            m6447q(true);
        }
        m6449s(false);
    }

    /* renamed from: q */
    private void m6447q(boolean z) throws C1446p {
        InterfaceC1277p.a aVar = this.f5250cr.m2605cr().f1726fx.f1730fE;
        long m6356a = m6356a(aVar, this.f5241cd.f1783cO, true, false);
        if (m6356a != this.f5241cd.f1783cO) {
            this.f5241cd = m6359a(aVar, m6356a, this.f5241cd.f1786de, this.f5241cd.f1791gr, z, 5);
        }
    }

    /* renamed from: bm */
    private void m6411bm() throws C1446p {
        this.f5258cz = false;
        this.f5248cp.start();
        for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
            if (m6438e(interfaceC0900ar)) {
                interfaceC0900ar.start();
            }
        }
    }

    /* renamed from: bn */
    private void m6412bn() throws C1446p {
        this.f5248cp.m6125W();
        for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
            if (m6438e(interfaceC0900ar)) {
                m6430c(interfaceC0900ar);
            }
        }
    }

    /* renamed from: bo */
    private void m6413bo() throws C1446p {
        m6447q(true);
    }

    /* renamed from: bp */
    private void m6414bp() throws C1446p {
        C0886ad m2605cr = this.f5250cr.m2605cr();
        if (m2605cr == null) {
            return;
        }
        long mo4954kN = m2605cr.f1724fv ? m2605cr.f1722ft.mo4954kN() : -9223372036854775807L;
        if (mo4954kN != C7963C.TIME_UNSET) {
            m6440l(mo4954kN);
            if (mo4954kN != this.f5241cd.f1783cO) {
                this.f5241cd = m6359a(this.f5241cd.f1785dc, mo4954kN, this.f5241cd.f1786de, mo4954kN, true, 5);
            }
        } else {
            long m6129f = this.f5248cp.m6129f(m2605cr != this.f5250cr.m2606cs());
            this.f5236cG = m6129f;
            long m2573r = m2605cr.m2573r(m6129f);
            m6436e(this.f5241cd.f1783cO, m2573r);
            this.f5241cd.f1783cO = m2573r;
        }
        this.f5241cd.f1789gA = this.f5250cr.m2604cq().m2566cg();
        this.f5241cd.f1790gB = m6405bM();
        if (this.f5241cd.f1796gw && this.f5241cd.f1792gs == 3 && m6384a(this.f5241cd.f1784ci, this.f5241cd.f1785dc) && this.f5241cd.f1798gy.f1802gD == 1.0f) {
            float mo5665a = this.f5252ct.mo5665a(m6417bs(), m6405bM());
            if (this.f5248cp.mo3129av().f1802gD != mo5665a) {
                this.f5248cp.mo3119a(this.f5241cd.f1798gy.m2669f(mo5665a));
                m6364a(this.f5241cd.f1798gy, this.f5248cp.mo3129av().f1802gD, false, false);
            }
        }
    }

    /* renamed from: bq */
    private void m6415bq() {
        for (C0886ad m2605cr = this.f5250cr.m2605cr(); m2605cr != null; m2605cr = m2605cr.m2568ci()) {
            for (InterfaceC1345d interfaceC1345d : m2605cr.m2570ck().f4928VE) {
                if (interfaceC1345d != null) {
                    interfaceC1345d.mo5540no();
                }
            }
        }
    }

    /* renamed from: br */
    private void m6416br() throws C1446p, IOException {
        boolean z;
        boolean z2;
        boolean z3;
        long mo5804oL = this.f5225bR.mo5804oL();
        m6423by();
        if (this.f5241cd.f1792gs == 1 || this.f5241cd.f1792gs == 4) {
            this.f5245cm.mo5817ft(2);
            return;
        }
        C0886ad m2605cr = this.f5250cr.m2605cr();
        if (m2605cr == null) {
            m6427c(mo5804oL, 10L);
            return;
        }
        C1391ah.m5838bg("doSomeWork");
        m6414bp();
        if (m2605cr.f1724fv) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            m2605cr.f1722ft.mo4952d(this.f5241cd.f1783cO - this.f5218aT, this.f5219aU);
            int i2 = 0;
            z = true;
            z2 = true;
            while (true) {
                InterfaceC0900ar[] interfaceC0900arArr = this.f5220bB;
                if (i2 >= interfaceC0900arArr.length) {
                    break;
                }
                InterfaceC0900ar interfaceC0900ar = interfaceC0900arArr[i2];
                if (m6438e(interfaceC0900ar)) {
                    interfaceC0900ar.mo2770g(this.f5236cG, elapsedRealtime);
                    z = z && interfaceC0900ar.mo2768cR();
                    boolean z4 = m2605cr.f1723fu[i2] != interfaceC0900ar.mo2756Q();
                    boolean z5 = z4 || (!z4 && interfaceC0900ar.mo2757R()) || interfaceC0900ar.isReady() || interfaceC0900ar.mo2768cR();
                    z2 = z2 && z5;
                    if (!z5) {
                        interfaceC0900ar.mo2761V();
                    }
                }
                i2++;
            }
        } else {
            m2605cr.f1722ft.mo4953kM();
            z = true;
            z2 = true;
        }
        long j2 = m2605cr.f1726fx.f1733fH;
        boolean z6 = z && m2605cr.f1724fv && (j2 == C7963C.TIME_UNSET || j2 <= this.f5241cd.f1783cO);
        if (z6 && this.f5257cy) {
            this.f5257cy = false;
            m6378a(false, this.f5241cd.f1797gx, false, 5);
        }
        if (z6 && m2605cr.f1726fx.f1737fL) {
            m6450v(4);
            m6412bn();
        } else if (this.f5241cd.f1792gs == 2 && m6448r(z2)) {
            m6450v(3);
            this.f5239cJ = null;
            if (m6406bN()) {
                m6411bm();
            }
        } else if (this.f5241cd.f1792gs == 3 && (this.f5234cE != 0 ? !z2 : !m6421bw())) {
            this.f5258cz = m6406bN();
            m6450v(2);
            if (this.f5258cz) {
                m6415bq();
                this.f5252ct.mo5667al();
            }
            m6412bn();
        }
        if (this.f5241cd.f1792gs == 2) {
            int i3 = 0;
            while (true) {
                InterfaceC0900ar[] interfaceC0900arArr2 = this.f5220bB;
                if (i3 >= interfaceC0900arArr2.length) {
                    break;
                }
                if (m6438e(interfaceC0900arArr2[i3]) && this.f5220bB[i3].mo2756Q() == m2605cr.f1723fu[i3]) {
                    this.f5220bB[i3].mo2761V();
                }
                i3++;
            }
            if (!this.f5241cd.f1781aW && this.f5241cd.f1790gB < 500000 && m6402bJ()) {
                throw new IllegalStateException("Playback stuck buffering and not loading");
            }
        }
        if (this.f5233cD != this.f5241cd.f1782cD) {
            this.f5241cd = this.f5241cd.m2665u(this.f5233cD);
        }
        if ((m6406bN() && this.f5241cd.f1792gs == 3) || this.f5241cd.f1792gs == 2) {
            z3 = !m6435d(mo5804oL, 10L);
        } else {
            if (this.f5234cE != 0 && this.f5241cd.f1792gs != 4) {
                m6427c(mo5804oL, 1000L);
            } else {
                this.f5245cm.mo5817ft(2);
            }
            z3 = false;
        }
        if (this.f5241cd.f1799gz != z3) {
            this.f5241cd = this.f5241cd.m2666v(z3);
        }
        this.f5232cC = false;
        C1391ah.m5840pV();
    }

    /* renamed from: bs */
    private long m6417bs() {
        return m6354a(this.f5241cd.f1784ci, this.f5241cd.f1785dc.f4206gM, this.f5241cd.f1783cO);
    }

    /* renamed from: a */
    private long m6354a(AbstractC0935ba abstractC0935ba, Object obj, long j2) {
        abstractC0935ba.m3204a(abstractC0935ba.mo2217a(obj, this.f5223bI).f2225cN, this.f5217U);
        return (this.f5217U.f2247iK != C7963C.TIME_UNSET && this.f5217U.m3234dn() && this.f5217U.f2250iN) ? C1253h.m4880g(this.f5217U.m3233dm() - this.f5217U.f2247iK) - (j2 + this.f5223bI.m3221df()) : C7963C.TIME_UNSET;
    }

    /* renamed from: a */
    private boolean m6384a(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar) {
        if (aVar.m5002la() || abstractC0935ba.isEmpty()) {
            return false;
        }
        abstractC0935ba.m3204a(abstractC0935ba.mo2217a(aVar.f4206gM, this.f5223bI).f2225cN, this.f5217U);
        return this.f5217U.m3234dn() && this.f5217U.f2250iN && this.f5217U.f2247iK != C7963C.TIME_UNSET;
    }

    /* renamed from: c */
    private void m6427c(long j2, long j3) {
        this.f5245cm.mo5817ft(2);
        this.f5245cm.mo5819k(2, j2 + j3);
    }

    /* renamed from: d */
    private boolean m6435d(long j2, long j3) {
        if (this.f5233cD && this.f5232cC) {
            return false;
        }
        m6427c(j2, j3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ab A[Catch: all -> 0x0152, TryCatch #0 {all -> 0x0152, blocks: (B:6:0x00a1, B:8:0x00ab, B:15:0x00b1, B:17:0x00b7, B:18:0x00ba, B:19:0x00c0, B:21:0x00ca, B:23:0x00d2, B:27:0x00da, B:28:0x00e4, B:30:0x00f4, B:32:0x00fb, B:34:0x0102, B:37:0x0116, B:40:0x011f), top: B:5:0x00a1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6377a(com.applovin.exoplayer2.C1449s.g r20) throws com.applovin.exoplayer2.C1446p {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.C1449s.m6377a(com.applovin.exoplayer2.s$g):void");
    }

    /* renamed from: a */
    private long m6355a(InterfaceC1277p.a aVar, long j2, boolean z) throws C1446p {
        return m6356a(aVar, j2, this.f5250cr.m2605cr() != this.f5250cr.m2606cs(), z);
    }

    /* renamed from: a */
    private long m6356a(InterfaceC1277p.a aVar, long j2, boolean z, boolean z2) throws C1446p {
        m6412bn();
        this.f5258cz = false;
        if (z2 || this.f5241cd.f1792gs == 3) {
            m6450v(2);
        }
        C0886ad m2605cr = this.f5250cr.m2605cr();
        C0886ad c0886ad = m2605cr;
        while (c0886ad != null && !aVar.equals(c0886ad.f1726fx.f1730fE)) {
            c0886ad = c0886ad.m2568ci();
        }
        if (z || m2605cr != c0886ad || (c0886ad != null && c0886ad.m2572q(j2) < 0)) {
            for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
                m6433d(interfaceC0900ar);
            }
            if (c0886ad != null) {
                while (this.f5250cr.m2605cr() != c0886ad) {
                    this.f5250cr.m2608cu();
                }
                this.f5250cr.m2601b(c0886ad);
                c0886ad.m2574s(0L);
                m6404bL();
            }
        }
        if (c0886ad != null) {
            this.f5250cr.m2601b(c0886ad);
            if (!c0886ad.f1724fv) {
                c0886ad.f1726fx = c0886ad.f1726fx.m2577v(j2);
            } else if (c0886ad.f1725fw) {
                long mo4946aQ = c0886ad.f1722ft.mo4946aQ(j2);
                c0886ad.f1722ft.mo4952d(mo4946aQ - this.f5218aT, this.f5219aU);
                j2 = mo4946aQ;
            }
            m6440l(j2);
            m6400bH();
        } else {
            this.f5250cr.clear();
            m6440l(j2);
        }
        m6449s(false);
        this.f5245cm.mo5816fs(2);
        return j2;
    }

    /* renamed from: l */
    private void m6440l(long j2) throws C1446p {
        C0886ad m2605cr = this.f5250cr.m2605cr();
        if (m2605cr != null) {
            j2 = m2605cr.m2572q(j2);
        }
        this.f5236cG = j2;
        this.f5248cp.m6128d(j2);
        for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
            if (m6438e(interfaceC0900ar)) {
                interfaceC0900ar.mo2769d(this.f5236cG);
            }
        }
        m6420bv();
    }

    /* renamed from: c */
    private void m6428c(C0895am c0895am) throws C1446p {
        this.f5248cp.mo3119a(c0895am);
        m6365a(this.f5248cp.mo3129av(), true);
    }

    /* renamed from: a */
    private void m6367a(C0904av c0904av) {
        this.f5228bY = c0904av;
    }

    /* renamed from: a */
    private void m6379a(boolean z, AtomicBoolean atomicBoolean) {
        if (this.f5231cB != z) {
            this.f5231cB = z;
            if (!z) {
                for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
                    if (!m6438e(interfaceC0900ar) && this.f5242cj.remove(interfaceC0900ar)) {
                        interfaceC0900ar.mo2764Y();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* renamed from: b */
    private void m6392b(boolean z, boolean z2) {
        m6380a(z || !this.f5231cB, false, true, false);
        this.f5254cv.m6472x(z2 ? 1 : 0);
        this.f5244cl.mo2444ab();
        m6450v(1);
    }

    /* renamed from: bt */
    private void m6418bt() {
        m6380a(true, false, true, false);
        this.f5244cl.mo2446aq();
        m6450v(1);
        this.f5246cn.quit();
        synchronized (this) {
            this.f5255cw = true;
            notifyAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6380a(boolean r35, boolean r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.C1449s.m6380a(boolean, boolean, boolean, boolean):void");
    }

    /* renamed from: a */
    private Pair<InterfaceC1277p.a, Long> m6357a(AbstractC0935ba abstractC0935ba) {
        if (abstractC0935ba.isEmpty()) {
            return Pair.create(C0894al.m2656cB(), 0L);
        }
        Pair<Object, Long> m3201a = abstractC0935ba.m3201a(this.f5217U, this.f5223bI, abstractC0935ba.mo2226d(this.f5227bT), C7963C.TIME_UNSET);
        InterfaceC1277p.a m2600b = this.f5250cr.m2600b(abstractC0935ba, m3201a.first, 0L);
        long longValue = ((Long) m3201a.second).longValue();
        if (m2600b.m5002la()) {
            abstractC0935ba.mo2217a(m2600b.f4206gM, this.f5223bI);
            longValue = m2600b.f4208gQ == this.f5223bI.m3214am(m2600b.f4207gP) ? this.f5223bI.m3224di() : 0L;
        }
        return Pair.create(m2600b, Long.valueOf(longValue));
    }

    /* renamed from: b */
    private void m6389b(C0897ao c0897ao) throws C1446p {
        if (c0897ao.m2738cJ() == C7963C.TIME_UNSET) {
            m6429c(c0897ao);
            return;
        }
        if (this.f5241cd.f1784ci.isEmpty()) {
            this.f5249cq.add(new c(c0897ao));
            return;
        }
        c cVar = new c(c0897ao);
        if (m6385a(cVar, this.f5241cd.f1784ci, this.f5241cd.f1784ci, this.f5226bS, this.f5227bT, this.f5217U, this.f5223bI)) {
            this.f5249cq.add(cVar);
            Collections.sort(this.f5249cq);
        } else {
            c0897ao.m2731B(false);
        }
    }

    /* renamed from: c */
    private void m6429c(C0897ao c0897ao) throws C1446p {
        if (c0897ao.m2737cI() == this.f5247co) {
            m6437e(c0897ao);
            if (this.f5241cd.f1792gs == 3 || this.f5241cd.f1792gs == 2) {
                this.f5245cm.mo5816fs(2);
                return;
            }
            return;
        }
        this.f5245cm.mo5812c(15, c0897ao).mo5822oY();
    }

    /* renamed from: d */
    private void m6432d(final C0897ao c0897ao) {
        Looper m2737cI = c0897ao.m2737cI();
        if (!m2737cI.getThread().isAlive()) {
            C1409q.m6001h("TAG", "Trying to send message on a dead thread.");
            c0897ao.m2731B(false);
        } else {
            this.f5225bR.mo5802a(m2737cI, null).mo5813e(new Runnable() { // from class: com.applovin.exoplayer2.s$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1449s.this.m6439f(c0897ao);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public /* synthetic */ void m6439f(C0897ao c0897ao) {
        try {
            m6437e(c0897ao);
        } catch (C1446p e2) {
            C1409q.m5997c("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: e */
    private void m6437e(C0897ao c0897ao) throws C1446p {
        if (c0897ao.m2742cN()) {
            return;
        }
        try {
            c0897ao.m2734cF().mo2746a(c0897ao.m2735cG(), c0897ao.m2736cH());
        } finally {
            c0897ao.m2731B(true);
        }
    }

    /* renamed from: b */
    private void m6390b(AbstractC0935ba abstractC0935ba, AbstractC0935ba abstractC0935ba2) {
        if (abstractC0935ba.isEmpty() && abstractC0935ba2.isEmpty()) {
            return;
        }
        for (int size = this.f5249cq.size() - 1; size >= 0; size--) {
            if (!m6385a(this.f5249cq.get(size), abstractC0935ba, abstractC0935ba2, this.f5226bS, this.f5227bT, this.f5217U, this.f5223bI)) {
                this.f5249cq.get(size).f5268cS.m2731B(false);
                this.f5249cq.remove(size);
            }
        }
        Collections.sort(this.f5249cq);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0047, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0078, code lost:
    
        r3 = null;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6436e(long r8, long r10) throws com.applovin.exoplayer2.C1446p {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.C1449s.m6436e(long, long):void");
    }

    /* renamed from: c */
    private void m6430c(InterfaceC0900ar interfaceC0900ar) throws C1446p {
        if (interfaceC0900ar.mo2755P() == 2) {
            interfaceC0900ar.mo2762W();
        }
    }

    /* renamed from: d */
    private void m6433d(InterfaceC0900ar interfaceC0900ar) throws C1446p {
        if (m6438e(interfaceC0900ar)) {
            this.f5248cp.m6127b(interfaceC0900ar);
            m6430c(interfaceC0900ar);
            interfaceC0900ar.mo2763X();
            this.f5234cE--;
        }
    }

    /* renamed from: bu */
    private void m6419bu() throws C1446p {
        float f2 = this.f5248cp.mo3129av().f1802gD;
        C0886ad m2606cs = this.f5250cr.m2606cs();
        boolean z = true;
        for (C0886ad m2605cr = this.f5250cr.m2605cr(); m2605cr != null && m2605cr.f1724fv; m2605cr = m2605cr.m2568ci()) {
            C1352k m2562b = m2605cr.m2562b(f2, this.f5241cd.f1784ci);
            if (m2562b.m5659b(m2605cr.m2570ck())) {
                if (m2605cr == m2606cs) {
                    z = false;
                }
            } else {
                if (z) {
                    C0886ad m2605cr2 = this.f5250cr.m2605cr();
                    boolean m2601b = this.f5250cr.m2601b(m2605cr2);
                    boolean[] zArr = new boolean[this.f5220bB.length];
                    long m2559a = m2605cr2.m2559a(m2562b, this.f5241cd.f1783cO, m2601b, zArr);
                    boolean z2 = (this.f5241cd.f1792gs == 4 || m2559a == this.f5241cd.f1783cO) ? false : true;
                    this.f5241cd = m6359a(this.f5241cd.f1785dc, m2559a, this.f5241cd.f1786de, this.f5241cd.f1791gr, z2, 5);
                    if (z2) {
                        m6440l(m2559a);
                    }
                    boolean[] zArr2 = new boolean[this.f5220bB.length];
                    int i2 = 0;
                    while (true) {
                        InterfaceC0900ar[] interfaceC0900arArr = this.f5220bB;
                        if (i2 >= interfaceC0900arArr.length) {
                            break;
                        }
                        InterfaceC0900ar interfaceC0900ar = interfaceC0900arArr[i2];
                        zArr2[i2] = m6438e(interfaceC0900ar);
                        InterfaceC1285x interfaceC1285x = m2605cr2.f1723fu[i2];
                        if (zArr2[i2]) {
                            if (interfaceC1285x != interfaceC0900ar.mo2756Q()) {
                                m6433d(interfaceC0900ar);
                            } else if (zArr[i2]) {
                                interfaceC0900ar.mo2769d(this.f5236cG);
                            }
                        }
                        i2++;
                    }
                    m6381a(zArr2);
                } else {
                    this.f5250cr.m2601b(m2605cr);
                    if (m2605cr.f1724fv) {
                        m2605cr.m2558a(m2562b, Math.max(m2605cr.f1726fx.f1731fF, m2605cr.m2573r(this.f5236cG)), false);
                    }
                }
                m6449s(true);
                if (this.f5241cd.f1792gs != 4) {
                    m6400bH();
                    m6414bp();
                    this.f5245cm.mo5816fs(2);
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: c */
    private void m6425c(float f2) {
        for (C0886ad m2605cr = this.f5250cr.m2605cr(); m2605cr != null; m2605cr = m2605cr.m2568ci()) {
            for (InterfaceC1345d interfaceC1345d : m2605cr.m2570ck().f4928VE) {
                if (interfaceC1345d != null) {
                    interfaceC1345d.mo5529v(f2);
                }
            }
        }
    }

    /* renamed from: bv */
    private void m6420bv() {
        for (C0886ad m2605cr = this.f5250cr.m2605cr(); m2605cr != null; m2605cr = m2605cr.m2568ci()) {
            for (InterfaceC1345d interfaceC1345d : m2605cr.m2570ck().f4928VE) {
                if (interfaceC1345d != null) {
                    interfaceC1345d.mo5539nn();
                }
            }
        }
    }

    /* renamed from: r */
    private boolean m6448r(boolean z) {
        if (this.f5234cE == 0) {
            return m6421bw();
        }
        if (!z) {
            return false;
        }
        if (!this.f5241cd.f1781aW) {
            return true;
        }
        long mo5668am = m6384a(this.f5241cd.f1784ci, this.f5250cr.m2605cr().f1726fx.f1730fE) ? this.f5252ct.mo5668am() : C7963C.TIME_UNSET;
        C0886ad m2604cq = this.f5250cr.m2604cq();
        return (m2604cq.m2565cf() && m2604cq.f1726fx.f1737fL) || (m2604cq.f1726fx.f1730fE.m5002la() && !m2604cq.f1724fv) || this.f5244cl.mo2443a(m6405bM(), this.f5248cp.mo3129av().f1802gD, this.f5258cz, mo5668am);
    }

    /* renamed from: bw */
    private boolean m6421bw() {
        C0886ad m2605cr = this.f5250cr.m2605cr();
        long j2 = m2605cr.f1726fx.f1733fH;
        return m2605cr.f1724fv && (j2 == C7963C.TIME_UNSET || this.f5241cd.f1783cO < j2 || !m6406bN());
    }

    /* renamed from: a */
    private void m6370a(AbstractC0935ba abstractC0935ba, boolean z) throws C1446p {
        boolean z2;
        f m6362a = m6362a(abstractC0935ba, this.f5241cd, this.f5235cF, this.f5250cr, this.f5226bS, this.f5227bT, this.f5217U, this.f5223bI);
        InterfaceC1277p.a aVar = m6362a.f5279dc;
        long j2 = m6362a.f5281de;
        boolean z3 = m6362a.f5282df;
        long j3 = m6362a.f5280dd;
        boolean z4 = (this.f5241cd.f1785dc.equals(aVar) && j3 == this.f5241cd.f1783cO) ? false : true;
        g gVar = null;
        long j4 = C7963C.TIME_UNSET;
        try {
            if (m6362a.f5283dg) {
                if (this.f5241cd.f1792gs != 1) {
                    m6450v(4);
                }
                m6380a(false, false, false, true);
            }
            try {
                if (z4) {
                    z2 = false;
                    if (!abstractC0935ba.isEmpty()) {
                        for (C0886ad m2605cr = this.f5250cr.m2605cr(); m2605cr != null; m2605cr = m2605cr.m2568ci()) {
                            if (m2605cr.f1726fx.f1730fE.equals(aVar)) {
                                m2605cr.f1726fx = this.f5250cr.m2597a(abstractC0935ba, m2605cr.f1726fx);
                                m2605cr.m2571cl();
                            }
                        }
                        j3 = m6355a(aVar, j3, z3);
                    }
                } else {
                    z2 = false;
                    if (!this.f5250cr.m2599a(abstractC0935ba, this.f5236cG, m6422bx())) {
                        m6447q(false);
                    }
                }
                m6368a(abstractC0935ba, aVar, this.f5241cd.f1784ci, this.f5241cd.f1785dc, m6362a.f5284dh ? j3 : -9223372036854775807L);
                if (z4 || j2 != this.f5241cd.f1786de) {
                    Object obj = this.f5241cd.f1785dc.f4206gM;
                    AbstractC0935ba abstractC0935ba2 = this.f5241cd.f1784ci;
                    this.f5241cd = m6359a(aVar, j3, j2, this.f5241cd.f1791gr, z4 && z && !abstractC0935ba2.isEmpty() && !abstractC0935ba2.mo2217a(obj, this.f5223bI).f2231iz, abstractC0935ba.mo2222c(obj) == -1 ? 4 : 3);
                }
                m6397bE();
                m6390b(abstractC0935ba, this.f5241cd.f1784ci);
                this.f5241cd = this.f5241cd.m2661c(abstractC0935ba);
                if (!abstractC0935ba.isEmpty()) {
                    this.f5235cF = null;
                }
                m6449s(z2);
            } catch (Throwable th) {
                th = th;
                gVar = null;
                AbstractC0935ba abstractC0935ba3 = this.f5241cd.f1784ci;
                InterfaceC1277p.a aVar2 = this.f5241cd.f1785dc;
                if (m6362a.f5284dh) {
                    j4 = j3;
                }
                g gVar2 = gVar;
                m6368a(abstractC0935ba, aVar, abstractC0935ba3, aVar2, j4);
                if (z4 || j2 != this.f5241cd.f1786de) {
                    Object obj2 = this.f5241cd.f1785dc.f4206gM;
                    AbstractC0935ba abstractC0935ba4 = this.f5241cd.f1784ci;
                    this.f5241cd = m6359a(aVar, j3, j2, this.f5241cd.f1791gr, z4 && z && !abstractC0935ba4.isEmpty() && !abstractC0935ba4.mo2217a(obj2, this.f5223bI).f2231iz, abstractC0935ba.mo2222c(obj2) == -1 ? 4 : 3);
                }
                m6397bE();
                m6390b(abstractC0935ba, this.f5241cd.f1784ci);
                this.f5241cd = this.f5241cd.m2661c(abstractC0935ba);
                if (!abstractC0935ba.isEmpty()) {
                    this.f5235cF = gVar2;
                }
                m6449s(false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    private void m6368a(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar, AbstractC0935ba abstractC0935ba2, InterfaceC1277p.a aVar2, long j2) {
        if (abstractC0935ba.isEmpty() || !m6384a(abstractC0935ba, aVar)) {
            if (this.f5248cp.mo3129av().f1802gD != this.f5241cd.f1798gy.f1802gD) {
                this.f5248cp.mo3119a(this.f5241cd.f1798gy);
                return;
            }
            return;
        }
        abstractC0935ba.m3204a(abstractC0935ba.mo2217a(aVar.f4206gM, this.f5223bI).f2225cN, this.f5217U);
        this.f5252ct.mo5666a((C0884ab.e) C1392ai.m5848R(this.f5217U.f2241eb));
        if (j2 != C7963C.TIME_UNSET) {
            this.f5252ct.mo5669h(m6354a(abstractC0935ba, aVar.f4206gM, j2));
            return;
        }
        if (C1392ai.m5926r(!abstractC0935ba2.isEmpty() ? abstractC0935ba2.m3204a(abstractC0935ba2.mo2217a(aVar2.f4206gM, this.f5223bI).f2225cN, this.f5217U).f2240ch : null, this.f5217U.f2240ch)) {
            return;
        }
        this.f5252ct.mo5669h(C7963C.TIME_UNSET);
    }

    /* renamed from: bx */
    private long m6422bx() {
        C0886ad m2606cs = this.f5250cr.m2606cs();
        if (m2606cs == null) {
            return 0L;
        }
        long m2563cd = m2606cs.m2563cd();
        if (!m2606cs.f1724fv) {
            return m2563cd;
        }
        int i2 = 0;
        while (true) {
            InterfaceC0900ar[] interfaceC0900arArr = this.f5220bB;
            if (i2 >= interfaceC0900arArr.length) {
                return m2563cd;
            }
            if (m6438e(interfaceC0900arArr[i2]) && this.f5220bB[i2].mo2756Q() == m2606cs.f1723fu[i2]) {
                long mo2758S = this.f5220bB[i2].mo2758S();
                if (mo2758S == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                m2563cd = Math.max(mo2758S, m2563cd);
            }
            i2++;
        }
    }

    /* renamed from: by */
    private void m6423by() throws C1446p, IOException {
        if (this.f5241cd.f1784ci.isEmpty() || !this.f5251cs.m2637cw()) {
            return;
        }
        m6424bz();
        m6393bA();
        m6394bB();
        m6396bD();
    }

    /* renamed from: bz */
    private void m6424bz() throws C1446p {
        C0887ae m2596a;
        this.f5250cr.m2610t(this.f5236cG);
        if (this.f5250cr.m2603cp() && (m2596a = this.f5250cr.m2596a(this.f5236cG, this.f5241cd)) != null) {
            C0886ad m2595a = this.f5250cr.m2595a(this.f5243ck, this.f5221bC, this.f5244cl.mo2447ar(), this.f5251cs, m2596a, this.f5229bz);
            m2595a.f1722ft.mo4943a(this, m2596a.f1731fF);
            if (this.f5250cr.m2605cr() == m2595a) {
                m6440l(m2595a.m2564ce());
            }
            m6449s(false);
        }
        if (this.f5230cA) {
            this.f5230cA = m6402bJ();
            m6403bK();
        } else {
            m6400bH();
        }
    }

    /* renamed from: bA */
    private void m6393bA() {
        C0886ad m2606cs = this.f5250cr.m2606cs();
        if (m2606cs == null) {
            return;
        }
        int i2 = 0;
        if (m2606cs.m2568ci() == null || this.f5257cy) {
            if (!m2606cs.f1726fx.f1737fL && !this.f5257cy) {
                return;
            }
            while (true) {
                InterfaceC0900ar[] interfaceC0900arArr = this.f5220bB;
                if (i2 >= interfaceC0900arArr.length) {
                    return;
                }
                InterfaceC0900ar interfaceC0900ar = interfaceC0900arArr[i2];
                InterfaceC1285x interfaceC1285x = m2606cs.f1723fu[i2];
                if (interfaceC1285x != null && interfaceC0900ar.mo2756Q() == interfaceC1285x && interfaceC0900ar.mo2757R()) {
                    m6366a(interfaceC0900ar, (m2606cs.f1726fx.f1733fH == C7963C.TIME_UNSET || m2606cs.f1726fx.f1733fH == Long.MIN_VALUE) ? -9223372036854775807L : m2606cs.m2563cd() + m2606cs.f1726fx.f1733fH);
                }
                i2++;
            }
        } else if (m6399bG()) {
            if (m2606cs.m2568ci().f1724fv || this.f5236cG >= m2606cs.m2568ci().m2564ce()) {
                C1352k m2570ck = m2606cs.m2570ck();
                C0886ad m2607ct = this.f5250cr.m2607ct();
                C1352k m2570ck2 = m2607ct.m2570ck();
                if (m2607ct.f1724fv && m2607ct.f1722ft.mo4954kN() != C7963C.TIME_UNSET) {
                    m6441m(m2607ct.m2564ce());
                    return;
                }
                for (int i3 = 0; i3 < this.f5220bB.length; i3++) {
                    boolean m5660eW = m2570ck.m5660eW(i3);
                    boolean m5660eW2 = m2570ck2.m5660eW(i3);
                    if (m5660eW && !this.f5220bB[i3].mo2760U()) {
                        boolean z = this.f5243ck[i3].mo2752M() == -2;
                        C0902at c0902at = m2570ck.f4927VD[i3];
                        C0902at c0902at2 = m2570ck2.f4927VD[i3];
                        if (!m5660eW2 || !c0902at2.equals(c0902at) || z) {
                            m6366a(this.f5220bB[i3], m2607ct.m2564ce());
                        }
                    }
                }
            }
        }
    }

    /* renamed from: bB */
    private void m6394bB() throws C1446p {
        C0886ad m2606cs = this.f5250cr.m2606cs();
        if (m2606cs == null || this.f5250cr.m2605cr() == m2606cs || m2606cs.f1727fy || !m6395bC()) {
            return;
        }
        m6404bL();
    }

    /* renamed from: bC */
    private boolean m6395bC() throws C1446p {
        C0886ad m2606cs = this.f5250cr.m2606cs();
        C1352k m2570ck = m2606cs.m2570ck();
        int i2 = 0;
        boolean z = false;
        while (true) {
            InterfaceC0900ar[] interfaceC0900arArr = this.f5220bB;
            if (i2 >= interfaceC0900arArr.length) {
                return !z;
            }
            InterfaceC0900ar interfaceC0900ar = interfaceC0900arArr[i2];
            if (m6438e(interfaceC0900ar)) {
                boolean z2 = interfaceC0900ar.mo2756Q() != m2606cs.f1723fu[i2];
                if (!m2570ck.m5660eW(i2) || z2) {
                    if (!interfaceC0900ar.mo2760U()) {
                        interfaceC0900ar.mo2767a(m6387a(m2570ck.f4928VE[i2]), m2606cs.f1723fu[i2], m2606cs.m2564ce(), m2606cs.m2563cd());
                    } else if (interfaceC0900ar.mo2768cR()) {
                        m6433d(interfaceC0900ar);
                    } else {
                        z = true;
                    }
                }
            }
            i2++;
        }
    }

    /* renamed from: bD */
    private void m6396bD() throws C1446p {
        boolean z = false;
        while (m6398bF()) {
            if (z) {
                m6408bj();
            }
            C0886ad m2605cr = this.f5250cr.m2605cr();
            C0886ad m2608cu = this.f5250cr.m2608cu();
            C0894al m6359a = m6359a(m2608cu.f1726fx.f1730fE, m2608cu.f1726fx.f1731fF, m2608cu.f1726fx.f1729de, m2608cu.f1726fx.f1731fF, true, 0);
            this.f5241cd = m6359a;
            m6368a(m6359a.f1784ci, m2608cu.f1726fx.f1730fE, this.f5241cd.f1784ci, m2605cr.f1726fx.f1730fE, C7963C.TIME_UNSET);
            m6397bE();
            m6414bp();
            z = true;
        }
    }

    /* renamed from: bE */
    private void m6397bE() {
        C0886ad m2605cr = this.f5250cr.m2605cr();
        this.f5257cy = m2605cr != null && m2605cr.f1726fx.f1736fK && this.f5256cx;
    }

    /* renamed from: bF */
    private boolean m6398bF() {
        C0886ad m2605cr;
        C0886ad m2568ci;
        return m6406bN() && !this.f5257cy && (m2605cr = this.f5250cr.m2605cr()) != null && (m2568ci = m2605cr.m2568ci()) != null && this.f5236cG >= m2568ci.m2564ce() && m2568ci.f1727fy;
    }

    /* renamed from: bG */
    private boolean m6399bG() {
        C0886ad m2606cs = this.f5250cr.m2606cs();
        if (!m2606cs.f1724fv) {
            return false;
        }
        int i2 = 0;
        while (true) {
            InterfaceC0900ar[] interfaceC0900arArr = this.f5220bB;
            if (i2 >= interfaceC0900arArr.length) {
                return true;
            }
            InterfaceC0900ar interfaceC0900ar = interfaceC0900arArr[i2];
            InterfaceC1285x interfaceC1285x = m2606cs.f1723fu[i2];
            if (interfaceC0900ar.mo2756Q() != interfaceC1285x || (interfaceC1285x != null && !interfaceC0900ar.mo2757R() && !m6383a(interfaceC0900ar, m2606cs))) {
                break;
            }
            i2++;
        }
        return false;
    }

    /* renamed from: a */
    private boolean m6383a(InterfaceC0900ar interfaceC0900ar, C0886ad c0886ad) {
        C0886ad m2568ci = c0886ad.m2568ci();
        return c0886ad.f1726fx.f1734fI && m2568ci.f1724fv && ((interfaceC0900ar instanceof C1340m) || interfaceC0900ar.mo2758S() >= m2568ci.m2564ce());
    }

    /* renamed from: m */
    private void m6441m(long j2) {
        for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
            if (interfaceC0900ar.mo2756Q() != null) {
                m6366a(interfaceC0900ar, j2);
            }
        }
    }

    /* renamed from: a */
    private void m6366a(InterfaceC0900ar interfaceC0900ar, long j2) {
        interfaceC0900ar.mo2759T();
        if (interfaceC0900ar instanceof C1340m) {
            ((C1340m) interfaceC0900ar).m5520bg(j2);
        }
    }

    /* renamed from: c */
    private void m6431c(InterfaceC1275n interfaceC1275n) throws C1446p {
        if (this.f5250cr.m2609e(interfaceC1275n)) {
            C0886ad m2604cq = this.f5250cr.m2604cq();
            m2604cq.m2560a(this.f5248cp.mo3129av().f1802gD, this.f5241cd.f1784ci);
            m6372a(m2604cq.m2569cj(), m2604cq.m2570ck());
            if (m2604cq == this.f5250cr.m2605cr()) {
                m6440l(m2604cq.f1726fx.f1731fF);
                m6404bL();
                this.f5241cd = m6359a(this.f5241cd.f1785dc, m2604cq.f1726fx.f1731fF, this.f5241cd.f1786de, m2604cq.f1726fx.f1731fF, false, 5);
            }
            m6400bH();
        }
    }

    /* renamed from: d */
    private void m6434d(InterfaceC1275n interfaceC1275n) {
        if (this.f5250cr.m2609e(interfaceC1275n)) {
            this.f5250cr.m2610t(this.f5236cG);
            m6400bH();
        }
    }

    /* renamed from: a */
    private void m6365a(C0895am c0895am, boolean z) throws C1446p {
        m6364a(c0895am, c0895am.f1802gD, true, z);
    }

    /* renamed from: a */
    private void m6364a(C0895am c0895am, float f2, boolean z, boolean z2) throws C1446p {
        if (z) {
            if (z2) {
                this.f5254cv.m6472x(1);
            }
            this.f5241cd = this.f5241cd.m2663d(c0895am);
        }
        m6425c(c0895am.f1802gD);
        for (InterfaceC0900ar interfaceC0900ar : this.f5220bB) {
            if (interfaceC0900ar != null) {
                interfaceC0900ar.mo2765a(f2, c0895am.f1802gD);
            }
        }
    }

    /* renamed from: bH */
    private void m6400bH() {
        boolean m6401bI = m6401bI();
        this.f5230cA = m6401bI;
        if (m6401bI) {
            this.f5250cr.m2604cq().m2576u(this.f5236cG);
        }
        m6403bK();
    }

    /* renamed from: bI */
    private boolean m6401bI() {
        long m2573r;
        if (!m6402bJ()) {
            return false;
        }
        C0886ad m2604cq = this.f5250cr.m2604cq();
        long m6443n = m6443n(m2604cq.m2567ch());
        if (m2604cq == this.f5250cr.m2605cr()) {
            m2573r = m2604cq.m2573r(this.f5236cG);
        } else {
            m2573r = m2604cq.m2573r(this.f5236cG) - m2604cq.f1726fx.f1731fF;
        }
        return this.f5244cl.mo2450b(m2573r, m6443n, this.f5248cp.mo3129av().f1802gD);
    }

    /* renamed from: bJ */
    private boolean m6402bJ() {
        C0886ad m2604cq = this.f5250cr.m2604cq();
        return (m2604cq == null || m2604cq.m2567ch() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: bK */
    private void m6403bK() {
        C0886ad m2604cq = this.f5250cr.m2604cq();
        boolean z = this.f5230cA || (m2604cq != null && m2604cq.f1722ft.mo4955kO());
        if (z != this.f5241cd.f1781aW) {
            this.f5241cd = this.f5241cd.m2664t(z);
        }
    }

    /* renamed from: a */
    private C0894al m6359a(InterfaceC1277p.a aVar, long j2, long j3, long j4, boolean z, int i2) {
        C1259ad c1259ad;
        C1352k c1352k;
        List list;
        C1259ad m2569cj;
        C1352k m2570ck;
        this.f5238cI = (!this.f5238cI && j2 == this.f5241cd.f1783cO && aVar.equals(this.f5241cd.f1785dc)) ? false : true;
        m6397bE();
        C1259ad c1259ad2 = this.f5241cd.f1787fB;
        C1352k c1352k2 = this.f5241cd.f1788fC;
        List list2 = this.f5241cd.f1794gu;
        if (this.f5251cs.m2637cw()) {
            C0886ad m2605cr = this.f5250cr.m2605cr();
            if (m2605cr == null) {
                m2569cj = C1259ad.f4125NG;
            } else {
                m2569cj = m2605cr.m2569cj();
            }
            if (m2605cr == null) {
                m2570ck = this.f5229bz;
            } else {
                m2570ck = m2605cr.m2570ck();
            }
            List m6360a = m6360a(m2570ck.f4928VE);
            if (m2605cr != null && m2605cr.f1726fx.f1729de != j3) {
                m2605cr.f1726fx = m2605cr.f1726fx.m2578w(j3);
            }
            c1259ad = m2569cj;
            c1352k = m2570ck;
            list = m6360a;
        } else {
            if (!aVar.equals(this.f5241cd.f1785dc)) {
                c1259ad2 = C1259ad.f4125NG;
                c1352k2 = this.f5229bz;
                list2 = AbstractC0992s.m3514ga();
            }
            c1259ad = c1259ad2;
            c1352k = c1352k2;
            list = list2;
        }
        if (z) {
            this.f5254cv.m6473y(i2);
        }
        return this.f5241cd.m2658a(aVar, j2, j3, j4, m6405bM(), c1259ad, c1352k, list);
    }

    /* renamed from: a */
    private AbstractC0992s<C1212a> m6360a(InterfaceC1345d[] interfaceC1345dArr) {
        AbstractC0992s.a aVar = new AbstractC0992s.a();
        boolean z = false;
        for (InterfaceC1345d interfaceC1345d : interfaceC1345dArr) {
            if (interfaceC1345d != null) {
                C1468v dZ = interfaceC1345d.mo5534dZ(0);
                if (dZ.f5537dx == null) {
                    aVar.mo3504t(new C1212a(new C1212a.a[0]));
                } else {
                    aVar.mo3504t(dZ.f5537dx);
                    z = true;
                }
            }
        }
        return z ? aVar.m3522gd() : AbstractC0992s.m3514ga();
    }

    /* renamed from: bL */
    private void m6404bL() throws C1446p {
        m6381a(new boolean[this.f5220bB.length]);
    }

    /* renamed from: a */
    private void m6381a(boolean[] zArr) throws C1446p {
        C0886ad m2606cs = this.f5250cr.m2606cs();
        C1352k m2570ck = m2606cs.m2570ck();
        for (int i2 = 0; i2 < this.f5220bB.length; i2++) {
            if (!m2570ck.m5660eW(i2) && this.f5242cj.remove(this.f5220bB[i2])) {
                this.f5220bB[i2].mo2764Y();
            }
        }
        for (int i3 = 0; i3 < this.f5220bB.length; i3++) {
            if (m2570ck.m5660eW(i3)) {
                m6426c(i3, zArr[i3]);
            }
        }
        m2606cs.f1727fy = true;
    }

    /* renamed from: c */
    private void m6426c(int i2, boolean z) throws C1446p {
        InterfaceC0900ar interfaceC0900ar = this.f5220bB[i2];
        if (m6438e(interfaceC0900ar)) {
            return;
        }
        C0886ad m2606cs = this.f5250cr.m2606cs();
        boolean z2 = m2606cs == this.f5250cr.m2605cr();
        C1352k m2570ck = m2606cs.m2570ck();
        C0902at c0902at = m2570ck.f4927VD[i2];
        C1468v[] m6387a = m6387a(m2570ck.f4928VE[i2]);
        boolean z3 = m6406bN() && this.f5241cd.f1792gs == 3;
        boolean z4 = !z && z3;
        this.f5234cE++;
        this.f5242cj.add(interfaceC0900ar);
        interfaceC0900ar.mo2766a(c0902at, m6387a, m2606cs.f1723fu[i2], this.f5236cG, z4, z2, m2606cs.m2564ce(), m2606cs.m2563cd());
        interfaceC0900ar.mo2746a(11, new InterfaceC0900ar.a() { // from class: com.applovin.exoplayer2.s.1
            @Override // com.applovin.exoplayer2.InterfaceC0900ar.a
            /* renamed from: o */
            public void mo2773o(long j2) {
                if (j2 >= 2000) {
                    C1449s.this.f5232cC = true;
                }
            }

            @Override // com.applovin.exoplayer2.InterfaceC0900ar.a
            /* renamed from: bP */
            public void mo2772bP() {
                C1449s.this.f5245cm.mo5816fs(2);
            }
        });
        this.f5248cp.m6126a(interfaceC0900ar);
        if (z3) {
            interfaceC0900ar.start();
        }
    }

    /* renamed from: s */
    private void m6449s(boolean z) {
        long m2566cg;
        C0886ad m2604cq = this.f5250cr.m2604cq();
        InterfaceC1277p.a aVar = m2604cq == null ? this.f5241cd.f1785dc : m2604cq.f1726fx.f1730fE;
        boolean z2 = !this.f5241cd.f1795gv.equals(aVar);
        if (z2) {
            this.f5241cd = this.f5241cd.m2660b(aVar);
        }
        C0894al c0894al = this.f5241cd;
        if (m2604cq == null) {
            m2566cg = c0894al.f1783cO;
        } else {
            m2566cg = m2604cq.m2566cg();
        }
        c0894al.f1789gA = m2566cg;
        this.f5241cd.f1790gB = m6405bM();
        if ((z2 || z) && m2604cq != null && m2604cq.f1724fv) {
            m6372a(m2604cq.m2569cj(), m2604cq.m2570ck());
        }
    }

    /* renamed from: bM */
    private long m6405bM() {
        return m6443n(this.f5241cd.f1789gA);
    }

    /* renamed from: n */
    private long m6443n(long j2) {
        C0886ad m2604cq = this.f5250cr.m2604cq();
        if (m2604cq == null) {
            return 0L;
        }
        return Math.max(0L, j2 - m2604cq.m2573r(this.f5236cG));
    }

    /* renamed from: a */
    private void m6372a(C1259ad c1259ad, C1352k c1352k) {
        this.f5244cl.mo2442a(this.f5220bB, c1259ad, c1352k.f4928VE);
    }

    /* renamed from: bN */
    private boolean m6406bN() {
        return this.f5241cd.f1796gw && this.f5241cd.f1797gx == 0;
    }

    /* renamed from: a */
    private static f m6362a(AbstractC0935ba abstractC0935ba, C0894al c0894al, g gVar, C0888af c0888af, int i2, boolean z, AbstractC0935ba.c cVar, AbstractC0935ba.a aVar) {
        long j2;
        int i3;
        InterfaceC1277p.a aVar2;
        long j3;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        boolean z5;
        C0888af c0888af2;
        long j4;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        if (abstractC0935ba.isEmpty()) {
            return new f(C0894al.m2656cB(), 0L, C7963C.TIME_UNSET, false, true, false);
        }
        InterfaceC1277p.a aVar3 = c0894al.f1785dc;
        Object obj = aVar3.f4206gM;
        boolean m6382a = m6382a(c0894al, aVar);
        if (c0894al.f1785dc.m5002la() || m6382a) {
            j2 = c0894al.f1786de;
        } else {
            j2 = c0894al.f1783cO;
        }
        long j5 = j2;
        boolean z9 = false;
        if (gVar != null) {
            i3 = -1;
            Pair<Object, Long> m6358a = m6358a(abstractC0935ba, gVar, true, i2, z, cVar, aVar);
            if (m6358a == null) {
                i7 = abstractC0935ba.mo2226d(z);
                j3 = j5;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                if (gVar.f5287di == C7963C.TIME_UNSET) {
                    i7 = abstractC0935ba.mo2217a(m6358a.first, aVar).f2225cN;
                    j3 = j5;
                    z6 = false;
                } else {
                    obj = m6358a.first;
                    j3 = ((Long) m6358a.second).longValue();
                    z6 = true;
                    i7 = -1;
                }
                z7 = c0894al.f1792gs == 4;
                z8 = false;
            }
            z4 = z6;
            z2 = z7;
            z3 = z8;
            i4 = i7;
            aVar2 = aVar3;
        } else {
            i3 = -1;
            if (c0894al.f1784ci.isEmpty()) {
                i5 = abstractC0935ba.mo2226d(z);
            } else if (abstractC0935ba.mo2222c(obj) == -1) {
                Object m6363a = m6363a(cVar, aVar, i2, z, obj, c0894al.f1784ci, abstractC0935ba);
                if (m6363a == null) {
                    i6 = abstractC0935ba.mo2226d(z);
                    z5 = true;
                } else {
                    i6 = abstractC0935ba.mo2217a(m6363a, aVar).f2225cN;
                    z5 = false;
                }
                i4 = i6;
                z3 = z5;
                j3 = j5;
                aVar2 = aVar3;
                z2 = false;
                z4 = false;
            } else if (j5 == C7963C.TIME_UNSET) {
                i5 = abstractC0935ba.mo2217a(obj, aVar).f2225cN;
            } else if (m6382a) {
                aVar2 = aVar3;
                c0894al.f1784ci.mo2217a(aVar2.f4206gM, aVar);
                if (c0894al.f1784ci.m3204a(aVar.f2225cN, cVar).f2253iQ == c0894al.f1784ci.mo2222c(aVar2.f4206gM)) {
                    Pair<Object, Long> m3201a = abstractC0935ba.m3201a(cVar, aVar, abstractC0935ba.mo2217a(obj, aVar).f2225cN, j5 + aVar.m3221df());
                    obj = m3201a.first;
                    j3 = ((Long) m3201a.second).longValue();
                } else {
                    j3 = j5;
                }
                i4 = -1;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                aVar2 = aVar3;
                j3 = j5;
                i4 = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            i4 = i5;
            j3 = j5;
            aVar2 = aVar3;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (i4 != i3) {
            Pair<Object, Long> m3201a2 = abstractC0935ba.m3201a(cVar, aVar, i4, C7963C.TIME_UNSET);
            obj = m3201a2.first;
            j3 = ((Long) m3201a2.second).longValue();
            c0888af2 = c0888af;
            j4 = -9223372036854775807L;
        } else {
            c0888af2 = c0888af;
            j4 = j3;
        }
        InterfaceC1277p.a m2600b = c0888af2.m2600b(abstractC0935ba, obj, j3);
        boolean z10 = m2600b.f4205LM == i3 || (aVar2.f4205LM != i3 && m2600b.f4207gP >= aVar2.f4205LM);
        boolean equals = aVar2.f4206gM.equals(obj);
        boolean z11 = equals && !aVar2.m5002la() && !m2600b.m5002la() && z10;
        abstractC0935ba.mo2217a(obj, aVar);
        if (equals && !m6382a && j5 == j4 && ((m2600b.m5002la() && aVar.m3217ap(m2600b.f4207gP)) || (aVar2.m5002la() && aVar.m3217ap(aVar2.f4207gP)))) {
            z9 = true;
        }
        if (z11 || z9) {
            m2600b = aVar2;
        }
        if (m2600b.m5002la()) {
            if (m2600b.equals(aVar2)) {
                j3 = c0894al.f1783cO;
            } else {
                abstractC0935ba.mo2217a(m2600b.f4206gM, aVar);
                j3 = m2600b.f4208gQ == aVar.m3214am(m2600b.f4207gP) ? aVar.m3224di() : 0L;
            }
        }
        return new f(m2600b, j3, j4, z2, z3, z4);
    }

    /* renamed from: a */
    private static boolean m6382a(C0894al c0894al, AbstractC0935ba.a aVar) {
        InterfaceC1277p.a aVar2 = c0894al.f1785dc;
        AbstractC0935ba abstractC0935ba = c0894al.f1784ci;
        return abstractC0935ba.isEmpty() || abstractC0935ba.mo2217a(aVar2.f4206gM, aVar).f2231iz;
    }

    /* renamed from: a */
    private static boolean m6385a(c cVar, AbstractC0935ba abstractC0935ba, AbstractC0935ba abstractC0935ba2, int i2, boolean z, AbstractC0935ba.c cVar2, AbstractC0935ba.a aVar) {
        if (cVar.f5271cV == null) {
            Pair<Object, Long> m6358a = m6358a(abstractC0935ba, new g(cVar.f5268cS.m2733bf(), cVar.f5268cS.m2739cK(), cVar.f5268cS.m2738cJ() == Long.MIN_VALUE ? C7963C.TIME_UNSET : C1253h.m4880g(cVar.f5268cS.m2738cJ())), false, i2, z, cVar2, aVar);
            if (m6358a == null) {
                return false;
            }
            cVar.m6469a(abstractC0935ba.mo2222c(m6358a.first), ((Long) m6358a.second).longValue(), m6358a.first);
            if (cVar.f5268cS.m2738cJ() == Long.MIN_VALUE) {
                m6369a(abstractC0935ba, cVar, cVar2, aVar);
            }
            return true;
        }
        int mo2222c = abstractC0935ba.mo2222c(cVar.f5271cV);
        if (mo2222c == -1) {
            return false;
        }
        if (cVar.f5268cS.m2738cJ() == Long.MIN_VALUE) {
            m6369a(abstractC0935ba, cVar, cVar2, aVar);
            return true;
        }
        cVar.f5269cT = mo2222c;
        abstractC0935ba2.mo2217a(cVar.f5271cV, aVar);
        if (aVar.f2231iz && abstractC0935ba2.m3204a(aVar.f2225cN, cVar2).f2253iQ == abstractC0935ba2.mo2222c(cVar.f5271cV)) {
            Pair<Object, Long> m3201a = abstractC0935ba.m3201a(cVar2, aVar, abstractC0935ba.mo2217a(cVar.f5271cV, aVar).f2225cN, cVar.f5270cU + aVar.m3221df());
            cVar.m6469a(abstractC0935ba.mo2222c(m3201a.first), ((Long) m3201a.second).longValue(), m3201a.first);
        }
        return true;
    }

    /* renamed from: a */
    private static void m6369a(AbstractC0935ba abstractC0935ba, c cVar, AbstractC0935ba.c cVar2, AbstractC0935ba.a aVar) {
        int i2 = abstractC0935ba.m3204a(abstractC0935ba.mo2217a(cVar.f5271cV, aVar).f2225cN, cVar2).f2254iR;
        cVar.m6469a(i2, aVar.f2227fH != C7963C.TIME_UNSET ? aVar.f2227fH - 1 : Long.MAX_VALUE, abstractC0935ba.mo2216a(i2, aVar, true).f2226ch);
    }

    /* renamed from: a */
    private static Pair<Object, Long> m6358a(AbstractC0935ba abstractC0935ba, g gVar, boolean z, int i2, boolean z2, AbstractC0935ba.c cVar, AbstractC0935ba.a aVar) {
        Pair<Object, Long> m3201a;
        Object m6363a;
        AbstractC0935ba abstractC0935ba2 = gVar.f5286ci;
        if (abstractC0935ba.isEmpty()) {
            return null;
        }
        AbstractC0935ba abstractC0935ba3 = abstractC0935ba2.isEmpty() ? abstractC0935ba : abstractC0935ba2;
        try {
            m3201a = abstractC0935ba3.m3201a(cVar, aVar, gVar.f5285cN, gVar.f5287di);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (abstractC0935ba.equals(abstractC0935ba3)) {
            return m3201a;
        }
        if (abstractC0935ba.mo2222c(m3201a.first) != -1) {
            return (abstractC0935ba3.mo2217a(m3201a.first, aVar).f2231iz && abstractC0935ba3.m3204a(aVar.f2225cN, cVar).f2253iQ == abstractC0935ba3.mo2222c(m3201a.first)) ? abstractC0935ba.m3201a(cVar, aVar, abstractC0935ba.mo2217a(m3201a.first, aVar).f2225cN, gVar.f5287di) : m3201a;
        }
        if (z && (m6363a = m6363a(cVar, aVar, i2, z2, m3201a.first, abstractC0935ba3, abstractC0935ba)) != null) {
            return abstractC0935ba.m3201a(cVar, aVar, abstractC0935ba.mo2217a(m6363a, aVar).f2225cN, C7963C.TIME_UNSET);
        }
        return null;
    }

    /* renamed from: a */
    static Object m6363a(AbstractC0935ba.c cVar, AbstractC0935ba.a aVar, int i2, boolean z, Object obj, AbstractC0935ba abstractC0935ba, AbstractC0935ba abstractC0935ba2) {
        int mo2222c = abstractC0935ba.mo2222c(obj);
        int mo2749cQ = abstractC0935ba.mo2749cQ();
        int i3 = mo2222c;
        int i4 = -1;
        for (int i5 = 0; i5 < mo2749cQ && i4 == -1; i5++) {
            i3 = abstractC0935ba.m3200a(i3, aVar, cVar, i2, z);
            if (i3 == -1) {
                break;
            }
            i4 = abstractC0935ba2.mo2222c(abstractC0935ba.mo2220b(i3));
        }
        if (i4 == -1) {
            return null;
        }
        return abstractC0935ba2.mo2220b(i4);
    }

    /* renamed from: a */
    private static C1468v[] m6387a(InterfaceC1345d interfaceC1345d) {
        int kD = interfaceC1345d != null ? interfaceC1345d.mo5536kD() : 0;
        C1468v[] c1468vArr = new C1468v[kD];
        for (int i2 = 0; i2 < kD; i2++) {
            c1468vArr[i2] = interfaceC1345d.mo5534dZ(i2);
        }
        return c1468vArr;
    }

    /* renamed from: e */
    private static boolean m6438e(InterfaceC0900ar interfaceC0900ar) {
        return interfaceC0900ar.mo2755P() != 0;
    }

    /* renamed from: com.applovin.exoplayer2.s$g */
    private static final class g {

        /* renamed from: cN */
        public final int f5285cN;

        /* renamed from: ci */
        public final AbstractC0935ba f5286ci;

        /* renamed from: di */
        public final long f5287di;

        public g(AbstractC0935ba abstractC0935ba, int i2, long j2) {
            this.f5286ci = abstractC0935ba;
            this.f5285cN = i2;
            this.f5287di = j2;
        }
    }

    /* renamed from: com.applovin.exoplayer2.s$f */
    private static final class f {

        /* renamed from: dc */
        public final InterfaceC1277p.a f5279dc;

        /* renamed from: dd */
        public final long f5280dd;

        /* renamed from: de */
        public final long f5281de;

        /* renamed from: df */
        public final boolean f5282df;

        /* renamed from: dg */
        public final boolean f5283dg;

        /* renamed from: dh */
        public final boolean f5284dh;

        public f(InterfaceC1277p.a aVar, long j2, long j3, boolean z, boolean z2, boolean z3) {
            this.f5279dc = aVar;
            this.f5280dd = j2;
            this.f5281de = j3;
            this.f5282df = z;
            this.f5283dg = z2;
            this.f5284dh = z3;
        }
    }

    /* renamed from: com.applovin.exoplayer2.s$c */
    private static final class c implements Comparable<c> {

        /* renamed from: cS */
        public final C0897ao f5268cS;

        /* renamed from: cT */
        public int f5269cT;

        /* renamed from: cU */
        public long f5270cU;

        /* renamed from: cV */
        public Object f5271cV;

        public c(C0897ao c0897ao) {
            this.f5268cS = c0897ao;
        }

        /* renamed from: a */
        public void m6469a(int i2, long j2, Object obj) {
            this.f5269cT = i2;
            this.f5270cU = j2;
            this.f5271cV = obj;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            Object obj = this.f5271cV;
            if ((obj == null) != (cVar.f5271cV == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i2 = this.f5269cT - cVar.f5269cT;
            return i2 != 0 ? i2 : C1392ai.m5842B(this.f5270cU, cVar.f5270cU);
        }
    }

    /* renamed from: com.applovin.exoplayer2.s$a */
    private static final class a {

        /* renamed from: C */
        private final InterfaceC1287z f5260C;

        /* renamed from: cM */
        private final List<C0890ah.c> f5261cM;

        /* renamed from: cN */
        private final int f5262cN;

        /* renamed from: cO */
        private final long f5263cO;

        private a(List<C0890ah.c> list, InterfaceC1287z interfaceC1287z, int i2, long j2) {
            this.f5261cM = list;
            this.f5260C = interfaceC1287z;
            this.f5262cN = i2;
            this.f5263cO = j2;
        }
    }
}
