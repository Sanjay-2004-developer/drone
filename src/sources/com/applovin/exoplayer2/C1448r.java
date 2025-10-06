package com.applovin.exoplayer2;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0890ah;
import com.applovin.exoplayer2.C0897ao;
import com.applovin.exoplayer2.C1449s;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.InterfaceC1447q;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.p022a.C0881a;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1279r;
import com.applovin.exoplayer2.p048h.InterfaceC1287z;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p061j.AbstractC1351j;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p061j.C1352k;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1405m;
import com.applovin.exoplayer2.p063l.C1408p;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.applovin.exoplayer2.p063l.InterfaceC1407o;
import com.applovin.exoplayer2.p064m.C1443o;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.applovin.exoplayer2.r */
/* loaded from: classes.dex */
final class C1448r extends AbstractC1063d {

    /* renamed from: C */
    private InterfaceC1287z f5180C;

    /* renamed from: bA */
    final InterfaceC0896an.a f5181bA;

    /* renamed from: bB */
    private final InterfaceC0900ar[] f5182bB;

    /* renamed from: bC */
    private final AbstractC1351j f5183bC;

    /* renamed from: bD */
    private final InterfaceC1407o f5184bD;

    /* renamed from: bE */
    private final C1449s.e f5185bE;

    /* renamed from: bF */
    private final C1449s f5186bF;

    /* renamed from: bG */
    private final C1408p<InterfaceC0896an.b> f5187bG;

    /* renamed from: bH */
    private final CopyOnWriteArraySet<InterfaceC1447q.a> f5188bH;

    /* renamed from: bI */
    private final AbstractC0935ba.a f5189bI;

    /* renamed from: bJ */
    private final List<a> f5190bJ;

    /* renamed from: bK */
    private final boolean f5191bK;

    /* renamed from: bL */
    private final InterfaceC1279r f5192bL;

    /* renamed from: bM */
    private final C0881a f5193bM;

    /* renamed from: bN */
    private final Looper f5194bN;

    /* renamed from: bO */
    private final InterfaceC1359d f5195bO;

    /* renamed from: bP */
    private final long f5196bP;

    /* renamed from: bQ */
    private final long f5197bQ;

    /* renamed from: bR */
    private final InterfaceC1396d f5198bR;

    /* renamed from: bS */
    private int f5199bS;

    /* renamed from: bT */
    private boolean f5200bT;

    /* renamed from: bU */
    private int f5201bU;

    /* renamed from: bV */
    private int f5202bV;

    /* renamed from: bW */
    private boolean f5203bW;

    /* renamed from: bX */
    private int f5204bX;

    /* renamed from: bY */
    private C0904av f5205bY;

    /* renamed from: bZ */
    private boolean f5206bZ;

    /* renamed from: bz */
    final C1352k f5207bz;

    /* renamed from: ca */
    private InterfaceC0896an.a f5208ca;

    /* renamed from: cb */
    private C0885ac f5209cb;

    /* renamed from: cc */
    private C0885ac f5210cc;

    /* renamed from: cd */
    private C0894al f5211cd;

    /* renamed from: ce */
    private int f5212ce;

    /* renamed from: cf */
    private int f5213cf;

    /* renamed from: cg */
    private long f5214cg;

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2675a(SurfaceView surfaceView) {
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2676a(TextureView textureView) {
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aJ */
    public long mo2687aJ() {
        return 3000L;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public void mo2707b(SurfaceView surfaceView) {
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public void mo2708b(TextureView textureView) {
    }

    public C1448r(InterfaceC0900ar[] interfaceC0900arArr, AbstractC1351j abstractC1351j, InterfaceC1279r interfaceC1279r, InterfaceC0883aa interfaceC0883aa, InterfaceC1359d interfaceC1359d, C0881a c0881a, boolean z, C0904av c0904av, long j2, long j3, InterfaceC1472z interfaceC1472z, long j4, boolean z2, InterfaceC1396d interfaceC1396d, Looper looper, InterfaceC0896an interfaceC0896an, InterfaceC0896an.a aVar) {
        C1409q.m6000g("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.15.1] [" + C1392ai.acZ + C7198a.i.f17669e);
        C1383a.checkState(interfaceC0900arArr.length > 0);
        this.f5182bB = (InterfaceC0900ar[]) C1383a.checkNotNull(interfaceC0900arArr);
        this.f5183bC = (AbstractC1351j) C1383a.checkNotNull(abstractC1351j);
        this.f5192bL = interfaceC1279r;
        this.f5195bO = interfaceC1359d;
        this.f5193bM = c0881a;
        this.f5191bK = z;
        this.f5205bY = c0904av;
        this.f5196bP = j2;
        this.f5197bQ = j3;
        this.f5206bZ = z2;
        this.f5194bN = looper;
        this.f5198bR = interfaceC1396d;
        this.f5199bS = 0;
        final InterfaceC0896an interfaceC0896an2 = interfaceC0896an != null ? interfaceC0896an : this;
        this.f5187bG = new C1408p<>(looper, interfaceC1396d, new C1408p.b() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda13
            @Override // com.applovin.exoplayer2.p063l.C1408p.b
            public final void invoke(Object obj, C1405m c1405m) {
                C1448r.m6314a(InterfaceC0896an.this, (InterfaceC0896an.b) obj, c1405m);
            }
        });
        this.f5188bH = new CopyOnWriteArraySet<>();
        this.f5190bJ = new ArrayList();
        this.f5180C = new InterfaceC1287z.a(0);
        C1352k c1352k = new C1352k(new C0902at[interfaceC0900arArr.length], new InterfaceC1345d[interfaceC0900arArr.length], null);
        this.f5207bz = c1352k;
        this.f5189bI = new AbstractC0935ba.a();
        InterfaceC0896an.a m2725cC = new InterfaceC0896an.a.C9408a().m2723a(1, 2, 12, 13, 14, 15, 16, 17, 18, 19).m2726d(28, abstractC1351j.mo5566nh()).m2724c(aVar).m2725cC();
        this.f5181bA = m2725cC;
        this.f5208ca = new InterfaceC0896an.a.C9408a().m2724c(m2725cC).m2722Y(3).m2722Y(9).m2725cC();
        this.f5209cb = C0885ac.f1650eM;
        this.f5210cc = C0885ac.f1650eM;
        this.f5212ce = -1;
        this.f5184bD = interfaceC1396d.mo5802a(looper, null);
        C1449s.e eVar = new C1449s.e() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda14
            @Override // com.applovin.exoplayer2.C1449s.e
            public final void onPlaybackInfoUpdate(C1449s.d dVar) {
                C1448r.this.m6322b(dVar);
            }
        };
        this.f5185bE = eVar;
        this.f5211cd = C0894al.m2655a(c1352k);
        if (c0881a != null) {
            c0881a.m2309a(interfaceC0896an2, looper);
            mo2677a((InterfaceC0896an.d) c0881a);
            interfaceC1359d.mo5680a(new Handler(looper), c0881a);
        }
        this.f5186bF = new C1449s(interfaceC0900arArr, abstractC1351j, c1352k, interfaceC0883aa, interfaceC1359d, this.f5199bS, this.f5200bT, c0881a, c0904av, interfaceC1472z, j4, z2, looper, interfaceC1396d, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6314a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.b bVar, C1405m c1405m) {
        bVar.mo2310a(interfaceC0896an, new InterfaceC0896an.c(c1405m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m6322b(final C1449s.d dVar) {
        this.f5184bD.mo5813e(new Runnable() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                C1448r.this.m6329c(dVar);
            }
        });
    }

    /* renamed from: j */
    public void m6352j(long j2) {
        this.f5186bF.m6461j(j2);
    }

    /* renamed from: ay */
    public boolean m6349ay() {
        return this.f5211cd.f1799gz;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: az */
    public Looper mo2705az() {
        return this.f5194bN;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2677a(InterfaceC0896an.d dVar) {
        m6340a((InterfaceC0896an.b) dVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: b */
    public void mo2709b(InterfaceC0896an.d dVar) {
        m6350b((InterfaceC0896an.b) dVar);
    }

    /* renamed from: a */
    public void m6340a(InterfaceC0896an.b bVar) {
        this.f5187bG.add(bVar);
    }

    /* renamed from: b */
    public void m6350b(InterfaceC0896an.b bVar) {
        this.f5187bG.m5987O(bVar);
    }

    /* renamed from: a */
    public void m6343a(InterfaceC1447q.a aVar) {
        this.f5188bH.add(aVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aA */
    public InterfaceC0896an.a mo2678aA() {
        return this.f5208ca;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aB */
    public int mo2679aB() {
        return this.f5211cd.f1792gs;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aC */
    public int mo2680aC() {
        return this.f5211cd.f1797gx;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an, com.applovin.exoplayer2.InterfaceC1447q
    /* renamed from: aw, reason: merged with bridge method [inline-methods] */
    public C1446p mo2704ax() {
        return this.f5211cd.f1793gt;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aD */
    public void mo2681aD() {
        if (this.f5211cd.f1792gs != 1) {
            return;
        }
        C0894al m2659a = this.f5211cd.m2659a((C1446p) null);
        C0894al m2657W = m2659a.m2657W(m2659a.f1784ci.isEmpty() ? 4 : 2);
        this.f5201bU++;
        this.f5186bF.m6455aD();
        m6310a(m2657W, 1, 1, false, false, 5, C7963C.TIME_UNSET, -1);
    }

    /* renamed from: a */
    public void m6342a(InterfaceC1277p interfaceC1277p) {
        m6351b(Collections.singletonList(interfaceC1277p));
    }

    /* renamed from: b */
    public void m6351b(List<InterfaceC1277p> list) {
        m6344a(list, true);
    }

    /* renamed from: a */
    public void m6344a(List<InterfaceC1277p> list, boolean z) {
        m6316a(list, -1, C7963C.TIME_UNSET, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: k */
    public void mo2711k(boolean z) {
        m6345a(z, 0, 1);
    }

    /* renamed from: a */
    public void m6345a(boolean z, int i2, int i3) {
        if (this.f5211cd.f1796gw == z && this.f5211cd.f1797gx == i2) {
            return;
        }
        this.f5201bU++;
        C0894al m2662c = this.f5211cd.m2662c(z, i2);
        this.f5186bF.m6458b(z, i2);
        m6310a(m2662c, 0, i3, false, false, 5, C7963C.TIME_UNSET, -1);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aE */
    public boolean mo2682aE() {
        return this.f5211cd.f1796gw;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: u */
    public void mo2714u(final int i2) {
        if (this.f5199bS != i2) {
            this.f5199bS = i2;
            this.f5186bF.m6463u(i2);
            this.f5187bG.m5989a(8, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda8
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    ((InterfaceC0896an.b) obj).mo2322ab(i2);
                }
            });
            m6324bb();
            this.f5187bG.m5991oZ();
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aF */
    public int mo2683aF() {
        return this.f5199bS;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: l */
    public void mo2712l(final boolean z) {
        if (this.f5200bT != z) {
            this.f5200bT = z;
            this.f5186bF.m6462l(z);
            this.f5187bG.m5989a(9, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda9
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    ((InterfaceC0896an.b) obj).mo2361z(z);
                }
            });
            m6324bb();
            this.f5187bG.m5991oZ();
        }
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aG */
    public boolean mo2684aG() {
        return this.f5200bT;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: a */
    public void mo2674a(int i2, long j2) {
        AbstractC0935ba abstractC0935ba = this.f5211cd.f1784ci;
        if (i2 < 0 || (!abstractC0935ba.isEmpty() && i2 >= abstractC0935ba.mo2748cP())) {
            throw new C1471y(abstractC0935ba, i2, j2);
        }
        this.f5201bU++;
        if (mo2693aP()) {
            C1409q.m6001h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C1449s.d dVar = new C1449s.d(this.f5211cd);
            dVar.m6472x(1);
            this.f5185bE.onPlaybackInfoUpdate(dVar);
            return;
        }
        int i3 = mo2679aB() != 1 ? 2 : 1;
        int mo2689aL = mo2689aL();
        C0894al m6303a = m6303a(this.f5211cd.m2657W(i3), abstractC0935ba, m6301a(abstractC0935ba, i2, j2));
        this.f5186bF.m6456b(abstractC0935ba, i2, C1253h.m4880g(j2));
        m6310a(m6303a, 0, 1, true, true, 1, m6298a(m6303a), mo2689aL);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aH */
    public long mo2685aH() {
        return this.f5196bP;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aI */
    public long mo2686aI() {
        return this.f5197bQ;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: av */
    public C0895am mo2703av() {
        return this.f5211cd.f1798gy;
    }

    /* renamed from: a */
    public void m6346a(boolean z, C1446p c1446p) {
        C0894al m2660b;
        if (z) {
            m2660b = m6319b(0, this.f5190bJ.size()).m2659a((C1446p) null);
        } else {
            C0894al c0894al = this.f5211cd;
            m2660b = c0894al.m2660b(c0894al.f1785dc);
            m2660b.f1789gA = m2660b.f1783cO;
            m2660b.f1790gB = 0L;
        }
        C0894al m2657W = m2660b.m2657W(1);
        if (c1446p != null) {
            m2657W = m2657W.m2659a(c1446p);
        }
        C0894al c0894al2 = m2657W;
        this.f5201bU++;
        this.f5186bF.m6452W();
        m6310a(c0894al2, 0, 1, false, c0894al2.f1784ci.isEmpty() && !this.f5211cd.f1784ci.isEmpty(), 4, m6298a(c0894al2), -1);
    }

    public void release() {
        C1409q.m6000g("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.15.1] [" + C1392ai.acZ + "] [" + C1450t.m6475bQ() + C7198a.i.f17669e);
        if (!this.f5186bF.m6459bg()) {
            this.f5187bG.m5990b(10, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda0
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6334e((InterfaceC0896an.b) obj);
                }
            });
        }
        this.f5187bG.release();
        this.f5184bD.mo5809Q(null);
        C0881a c0881a = this.f5193bM;
        if (c0881a != null) {
            this.f5195bO.mo5681a(c0881a);
        }
        C0894al m2657W = this.f5211cd.m2657W(1);
        this.f5211cd = m2657W;
        C0894al m2660b = m2657W.m2660b(m2657W.f1785dc);
        this.f5211cd = m2660b;
        m2660b.f1789gA = m2660b.f1783cO;
        this.f5211cd.f1790gB = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m6334e(InterfaceC0896an.b bVar) {
        bVar.mo2307a(C1446p.m6294a(new C1451u(1), 1003));
    }

    /* renamed from: a */
    public C0897ao m6339a(C0897ao.b bVar) {
        return new C0897ao(this.f5186bF, bVar, this.f5211cd.f1784ci, mo2689aL(), this.f5198bR, this.f5186bF.m6460bh());
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aK */
    public int mo2688aK() {
        if (this.f5211cd.f1784ci.isEmpty()) {
            return this.f5213cf;
        }
        return this.f5211cd.f1784ci.mo2222c(this.f5211cd.f1785dc.f4206gM);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aL */
    public int mo2689aL() {
        int m6323ba = m6323ba();
        if (m6323ba == -1) {
            return 0;
        }
        return m6323ba;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aM */
    public long mo2690aM() {
        if (mo2693aP()) {
            InterfaceC1277p.a aVar = this.f5211cd.f1785dc;
            this.f5211cd.f1784ci.mo2217a(aVar.f4206gM, this.f5189bI);
            return C1253h.m4879f(this.f5189bI.m3226i(aVar.f4207gP, aVar.f4208gQ));
        }
        return m3642K();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aN */
    public long mo2691aN() {
        return C1253h.m4879f(m6298a(this.f5211cd));
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aO */
    public long mo2692aO() {
        return C1253h.m4879f(this.f5211cd.f1790gB);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aP */
    public boolean mo2693aP() {
        return this.f5211cd.f1785dc.m5002la();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aQ */
    public int mo2694aQ() {
        if (mo2693aP()) {
            return this.f5211cd.f1785dc.f4207gP;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aR */
    public int mo2695aR() {
        if (mo2693aP()) {
            return this.f5211cd.f1785dc.f4208gQ;
        }
        return -1;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aS */
    public long mo2696aS() {
        if (mo2693aP()) {
            this.f5211cd.f1784ci.mo2217a(this.f5211cd.f1785dc.f4206gM, this.f5189bI);
            if (this.f5211cd.f1786de == C7963C.TIME_UNSET) {
                return this.f5211cd.f1784ci.m3204a(mo2689aL(), this.f2605U).m3230dj();
            }
            return this.f5189bI.m3220de() + C1253h.m4879f(this.f5211cd.f1786de);
        }
        return mo2691aN();
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aT */
    public long mo2697aT() {
        if (this.f5211cd.f1784ci.isEmpty()) {
            return this.f5214cg;
        }
        if (this.f5211cd.f1795gv.f4204LL != this.f5211cd.f1785dc.f4204LL) {
            return this.f5211cd.f1784ci.m3204a(mo2689aL(), this.f2605U).m3232dl();
        }
        long j2 = this.f5211cd.f1789gA;
        if (this.f5211cd.f1795gv.m5002la()) {
            AbstractC0935ba.a mo2217a = this.f5211cd.f1784ci.mo2217a(this.f5211cd.f1795gv.f4206gM, this.f5189bI);
            long m3213al = mo2217a.m3213al(this.f5211cd.f1795gv.f4207gP);
            j2 = m3213al == Long.MIN_VALUE ? mo2217a.f2227fH : m3213al;
        }
        return C1253h.m4879f(m6299a(this.f5211cd.f1784ci, this.f5211cd.f1795gv, j2));
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aU */
    public C1259ad mo2698aU() {
        return this.f5211cd.f1787fB;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aV */
    public C1349h mo2699aV() {
        return new C1349h(this.f5211cd.f1788fC.f4928VE);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aW */
    public C0885ac mo2700aW() {
        return this.f5209cb;
    }

    /* renamed from: a */
    public void m6341a(C1212a c1212a) {
        C0885ac m2530cc = this.f5209cb.m2485cb().m2527c(c1212a).m2530cc();
        if (m2530cc.equals(this.f5209cb)) {
            return;
        }
        this.f5209cb = m2530cc;
        this.f5187bG.m5990b(14, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda12
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C1448r.this.m6332d((InterfaceC0896an.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m6332d(InterfaceC0896an.b bVar) {
        bVar.mo2306a(this.f5209cb);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aX */
    public AbstractC0935ba mo2701aX() {
        return this.f5211cd.f1784ci;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aY */
    public C1443o mo2702aY() {
        return C1443o.afk;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an
    /* renamed from: aZ, reason: merged with bridge method [inline-methods] */
    public AbstractC0992s<C1289a> mo2710bd() {
        return AbstractC0992s.m3514ga();
    }

    /* renamed from: ba */
    private int m6323ba() {
        if (this.f5211cd.f1784ci.isEmpty()) {
            return this.f5212ce;
        }
        return this.f5211cd.f1784ci.mo2217a(this.f5211cd.f1785dc.f4206gM, this.f5189bI).f2225cN;
    }

    /* renamed from: a */
    private long m6298a(C0894al c0894al) {
        if (c0894al.f1784ci.isEmpty()) {
            return C1253h.m4880g(this.f5214cg);
        }
        if (c0894al.f1785dc.m5002la()) {
            return c0894al.f1783cO;
        }
        return m6299a(c0894al.f1784ci, c0894al.f1785dc, c0894al.f1783cO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m6329c(C1449s.d dVar) {
        long j2;
        boolean z;
        this.f5201bU -= dVar.f5273cX;
        boolean z2 = true;
        if (dVar.f5274cY) {
            this.f5202bV = dVar.f5275cZ;
            this.f5203bW = true;
        }
        if (dVar.f5277da) {
            this.f5204bX = dVar.f5278db;
        }
        if (this.f5201bU == 0) {
            AbstractC0935ba abstractC0935ba = dVar.f5276cd.f1784ci;
            if (!this.f5211cd.f1784ci.isEmpty() && abstractC0935ba.isEmpty()) {
                this.f5212ce = -1;
                this.f5214cg = 0L;
                this.f5213cf = 0;
            }
            if (!abstractC0935ba.isEmpty()) {
                List<AbstractC0935ba> m2747cO = ((C0898ap) abstractC0935ba).m2747cO();
                C1383a.checkState(m2747cO.size() == this.f5190bJ.size());
                for (int i2 = 0; i2 < m2747cO.size(); i2++) {
                    this.f5190bJ.get(i2).f5216ci = m2747cO.get(i2);
                }
            }
            boolean z3 = this.f5203bW;
            long j3 = C7963C.TIME_UNSET;
            if (z3) {
                if (dVar.f5276cd.f1785dc.equals(this.f5211cd.f1785dc) && dVar.f5276cd.f1791gr == this.f5211cd.f1783cO) {
                    z2 = false;
                }
                if (z2) {
                    if (abstractC0935ba.isEmpty() || dVar.f5276cd.f1785dc.m5002la()) {
                        j3 = dVar.f5276cd.f1791gr;
                    } else {
                        j3 = m6299a(abstractC0935ba, dVar.f5276cd.f1785dc, dVar.f5276cd.f1791gr);
                    }
                }
                j2 = j3;
                z = z2;
            } else {
                j2 = -9223372036854775807L;
                z = false;
            }
            this.f5203bW = false;
            m6310a(dVar.f5276cd, 1, this.f5204bX, false, z, this.f5202bV, j2, -1);
        }
    }

    /* renamed from: a */
    private void m6310a(final C0894al c0894al, final int i2, final int i3, boolean z, boolean z2, final int i4, long j2, int i5) {
        C0894al c0894al2 = this.f5211cd;
        this.f5211cd = c0894al;
        Pair<Boolean, Integer> m6300a = m6300a(c0894al, c0894al2, z2, i4, !c0894al2.f1784ci.equals(c0894al.f1784ci));
        boolean booleanValue = ((Boolean) m6300a.first).booleanValue();
        final int intValue = ((Integer) m6300a.second).intValue();
        C0885ac c0885ac = this.f5209cb;
        if (booleanValue) {
            r3 = c0894al.f1784ci.isEmpty() ? null : c0894al.f1784ci.m3204a(c0894al.f1784ci.mo2217a(c0894al.f1785dc.f4206gM, this.f5189bI).f2225cN, this.f2605U).f2244gL;
            c0885ac = r3 != null ? r3.f1584cb : C0885ac.f1650eM;
        }
        if (!c0894al2.f1794gu.equals(c0894al.f1794gu)) {
            c0885ac = c0885ac.m2485cb().m2534d(c0894al.f1794gu).m2530cc();
        }
        boolean z3 = !c0885ac.equals(this.f5209cb);
        this.f5209cb = c0885ac;
        if (!c0894al2.f1784ci.equals(c0894al.f1784ci)) {
            this.f5187bG.m5989a(0, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda15
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6320b(C0894al.this, i2, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (z2) {
            final InterfaceC0896an.e m6304a = m6304a(i4, c0894al2, i5);
            final InterfaceC0896an.e m6338k = m6338k(j2);
            this.f5187bG.m5989a(11, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda21
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6307a(i4, m6304a, m6338k, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (booleanValue) {
            this.f5187bG.m5989a(1, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda22
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    ((InterfaceC0896an.b) obj).mo2305a(C0884ab.this, intValue);
                }
            });
        }
        if (c0894al2.f1793gt != c0894al.f1793gt) {
            this.f5187bG.m5989a(10, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda1
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6337h(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
            if (c0894al.f1793gt != null) {
                this.f5187bG.m5989a(10, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda2
                    @Override // com.applovin.exoplayer2.p063l.C1408p.a
                    public final void invoke(Object obj) {
                        C1448r.m6336g(C0894al.this, (InterfaceC0896an.b) obj);
                    }
                });
            }
        }
        if (c0894al2.f1788fC != c0894al.f1788fC) {
            this.f5183bC.mo5622J(c0894al.f1788fC.f4929VF);
            final C1349h c1349h = new C1349h(c0894al.f1788fC.f4928VE);
            this.f5187bG.m5989a(2, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda3
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6313a(C0894al.this, c1349h, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (z3) {
            final C0885ac c0885ac2 = this.f5209cb;
            this.f5187bG.m5989a(14, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda4
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    ((InterfaceC0896an.b) obj).mo2306a(C0885ac.this);
                }
            });
        }
        if (c0894al2.f1781aW != c0894al.f1781aW) {
            this.f5187bG.m5989a(3, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda5
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6335f(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (c0894al2.f1792gs != c0894al.f1792gs || c0894al2.f1796gw != c0894al.f1796gw) {
            this.f5187bG.m5989a(-1, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda6
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6333e(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (c0894al2.f1792gs != c0894al.f1792gs) {
            this.f5187bG.m5989a(4, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda7
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6331d(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (c0894al2.f1796gw != c0894al.f1796gw) {
            this.f5187bG.m5989a(5, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda16
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6311a(C0894al.this, i3, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (c0894al2.f1797gx != c0894al.f1797gx) {
            this.f5187bG.m5989a(6, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda17
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6327c(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (m6330c(c0894al2) != m6330c(c0894al)) {
            this.f5187bG.m5989a(7, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda18
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6321b(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (!c0894al2.f1798gy.equals(c0894al.f1798gy)) {
            this.f5187bG.m5989a(12, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda19
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    C1448r.m6312a(C0894al.this, (InterfaceC0896an.b) obj);
                }
            });
        }
        if (z) {
            this.f5187bG.m5989a(-1, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda20
                @Override // com.applovin.exoplayer2.p063l.C1408p.a
                public final void invoke(Object obj) {
                    ((InterfaceC0896an.b) obj).mo2340cD();
                }
            });
        }
        m6324bb();
        this.f5187bG.m5991oZ();
        if (c0894al2.f1782cD != c0894al.f1782cD) {
            Iterator<InterfaceC1447q.a> it = this.f5188bH.iterator();
            while (it.hasNext()) {
                it.next().mo2866i(c0894al.f1782cD);
            }
        }
        if (c0894al2.f1799gz != c0894al.f1799gz) {
            Iterator<InterfaceC1447q.a> it2 = this.f5188bH.iterator();
            while (it2.hasNext()) {
                it2.next().mo2867j(c0894al.f1799gz);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m6320b(C0894al c0894al, int i2, InterfaceC0896an.b bVar) {
        bVar.mo2330b(c0894al.f1784ci, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6307a(int i2, InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, InterfaceC0896an.b bVar) {
        bVar.mo2323ac(i2);
        bVar.mo2308a(eVar, eVar2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static /* synthetic */ void m6337h(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2328b(c0894al.f1793gt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static /* synthetic */ void m6336g(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2307a(c0894al.f1793gt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6313a(C0894al c0894al, C1349h c1349h, InterfaceC0896an.b bVar) {
        bVar.mo2313a(c0894al.f1787fB, c1349h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m6335f(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2357x(c0894al.f1781aW);
        bVar.mo2356w(c0894al.f1781aW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m6333e(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2345d(c0894al.f1796gw, c0894al.f1792gs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m6331d(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2294Z(c0894al.f1792gs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6311a(C0894al c0894al, int i2, InterfaceC0896an.b bVar) {
        bVar.mo2350e(c0894al.f1796gw, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m6327c(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2321aa(c0894al.f1797gx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m6321b(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2359y(m6330c(c0894al));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m6312a(C0894al c0894al, InterfaceC0896an.b bVar) {
        bVar.mo2329b(c0894al.f1798gy);
    }

    /* renamed from: a */
    private InterfaceC0896an.e m6304a(int i2, C0894al c0894al, int i3) {
        int i4;
        Object obj;
        C0884ab c0884ab;
        Object obj2;
        int i5;
        long j2;
        long m6318b;
        AbstractC0935ba.a aVar = new AbstractC0935ba.a();
        if (c0894al.f1784ci.isEmpty()) {
            i4 = i3;
            obj = null;
            c0884ab = null;
            obj2 = null;
            i5 = -1;
        } else {
            Object obj3 = c0894al.f1785dc.f4206gM;
            c0894al.f1784ci.mo2217a(obj3, aVar);
            int i6 = aVar.f2225cN;
            int mo2222c = c0894al.f1784ci.mo2222c(obj3);
            Object obj4 = c0894al.f1784ci.m3204a(i6, this.f2605U).f2240ch;
            c0884ab = this.f2605U.f2244gL;
            obj2 = obj3;
            i5 = mo2222c;
            obj = obj4;
            i4 = i6;
        }
        if (i2 == 0) {
            j2 = aVar.f2230iy + aVar.f2227fH;
            if (c0894al.f1785dc.m5002la()) {
                j2 = aVar.m3226i(c0894al.f1785dc.f4207gP, c0894al.f1785dc.f4208gQ);
                m6318b = m6318b(c0894al);
            } else {
                if (c0894al.f1785dc.f4205LM != -1 && this.f5211cd.f1785dc.m5002la()) {
                    j2 = m6318b(this.f5211cd);
                }
                m6318b = j2;
            }
        } else if (c0894al.f1785dc.m5002la()) {
            j2 = c0894al.f1783cO;
            m6318b = m6318b(c0894al);
        } else {
            j2 = aVar.f2230iy + c0894al.f1783cO;
            m6318b = j2;
        }
        return new InterfaceC0896an.e(obj, i4, c0884ab, obj2, i5, C1253h.m4879f(j2), C1253h.m4879f(m6318b), c0894al.f1785dc.f4207gP, c0894al.f1785dc.f4208gQ);
    }

    /* renamed from: k */
    private InterfaceC0896an.e m6338k(long j2) {
        Object obj;
        C0884ab c0884ab;
        Object obj2;
        int i2;
        int mo2689aL = mo2689aL();
        if (this.f5211cd.f1784ci.isEmpty()) {
            obj = null;
            c0884ab = null;
            obj2 = null;
            i2 = -1;
        } else {
            Object obj3 = this.f5211cd.f1785dc.f4206gM;
            this.f5211cd.f1784ci.mo2217a(obj3, this.f5189bI);
            i2 = this.f5211cd.f1784ci.mo2222c(obj3);
            obj = this.f5211cd.f1784ci.m3204a(mo2689aL, this.f2605U).f2240ch;
            c0884ab = this.f2605U.f2244gL;
            obj2 = obj3;
        }
        long m4879f = C1253h.m4879f(j2);
        return new InterfaceC0896an.e(obj, mo2689aL, c0884ab, obj2, i2, m4879f, this.f5211cd.f1785dc.m5002la() ? C1253h.m4879f(m6318b(this.f5211cd)) : m4879f, this.f5211cd.f1785dc.f4207gP, this.f5211cd.f1785dc.f4208gQ);
    }

    /* renamed from: b */
    private static long m6318b(C0894al c0894al) {
        AbstractC0935ba.c cVar = new AbstractC0935ba.c();
        AbstractC0935ba.a aVar = new AbstractC0935ba.a();
        c0894al.f1784ci.mo2217a(c0894al.f1785dc.f4206gM, aVar);
        if (c0894al.f1786de == C7963C.TIME_UNSET) {
            return c0894al.f1784ci.m3204a(aVar.f2225cN, cVar).m3231dk();
        }
        return aVar.m3221df() + c0894al.f1786de;
    }

    /* renamed from: a */
    private Pair<Boolean, Integer> m6300a(C0894al c0894al, C0894al c0894al2, boolean z, int i2, boolean z2) {
        AbstractC0935ba abstractC0935ba = c0894al2.f1784ci;
        AbstractC0935ba abstractC0935ba2 = c0894al.f1784ci;
        if (abstractC0935ba2.isEmpty() && abstractC0935ba.isEmpty()) {
            return new Pair<>(false, -1);
        }
        int i3 = 3;
        if (abstractC0935ba2.isEmpty() != abstractC0935ba.isEmpty()) {
            return new Pair<>(true, 3);
        }
        if (abstractC0935ba.m3204a(abstractC0935ba.mo2217a(c0894al2.f1785dc.f4206gM, this.f5189bI).f2225cN, this.f2605U).f2240ch.equals(abstractC0935ba2.m3204a(abstractC0935ba2.mo2217a(c0894al.f1785dc.f4206gM, this.f5189bI).f2225cN, this.f2605U).f2240ch)) {
            if (z && i2 == 0 && c0894al2.f1785dc.f4204LL < c0894al.f1785dc.f4204LL) {
                return new Pair<>(true, 0);
            }
            return new Pair<>(false, -1);
        }
        if (z && i2 == 0) {
            i3 = 1;
        } else if (z && i2 == 1) {
            i3 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair<>(true, Integer.valueOf(i3));
    }

    /* renamed from: bb */
    private void m6324bb() {
        InterfaceC0896an.a aVar = this.f5208ca;
        InterfaceC0896an.a a2 = m3643a(this.f5181bA);
        this.f5208ca = a2;
        if (a2.equals(aVar)) {
            return;
        }
        this.f5187bG.m5989a(13, new C1408p.a() { // from class: com.applovin.exoplayer2.r$$ExternalSyntheticLambda10
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C1448r.this.m6328c((InterfaceC0896an.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m6328c(InterfaceC0896an.b bVar) {
        bVar.mo2343d(this.f5208ca);
    }

    /* renamed from: a */
    private void m6316a(List<InterfaceC1277p> list, int i2, long j2, boolean z) {
        int i3;
        long j3;
        int m6323ba = m6323ba();
        long mo2691aN = mo2691aN();
        this.f5201bU++;
        if (!this.f5190bJ.isEmpty()) {
            m6326c(0, this.f5190bJ.size());
        }
        List<C0890ah.c> m6305a = m6305a(0, list);
        AbstractC0935ba m6325bc = m6325bc();
        if (!m6325bc.isEmpty() && i2 >= m6325bc.mo2748cP()) {
            throw new C1471y(m6325bc, i2, j2);
        }
        if (z) {
            int mo2226d = m6325bc.mo2226d(this.f5200bT);
            j3 = C7963C.TIME_UNSET;
            i3 = mo2226d;
        } else if (i2 == -1) {
            i3 = m6323ba;
            j3 = mo2691aN;
        } else {
            i3 = i2;
            j3 = j2;
        }
        C0894al m6303a = m6303a(this.f5211cd, m6325bc, m6301a(m6325bc, i3, j3));
        int i4 = m6303a.f1792gs;
        if (i3 != -1 && m6303a.f1792gs != 1) {
            i4 = (m6325bc.isEmpty() || i3 >= m6325bc.mo2748cP()) ? 4 : 2;
        }
        C0894al m2657W = m6303a.m2657W(i4);
        this.f5186bF.m6454a(m6305a, i3, C1253h.m4880g(j3), this.f5180C);
        m6310a(m2657W, 0, 1, false, (this.f5211cd.f1785dc.f4206gM.equals(m2657W.f1785dc.f4206gM) || this.f5211cd.f1784ci.isEmpty()) ? false : true, 4, m6298a(m2657W), -1);
    }

    /* renamed from: a */
    private List<C0890ah.c> m6305a(int i2, List<InterfaceC1277p> list) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            C0890ah.c cVar = new C0890ah.c(list.get(i3), this.f5191bK);
            arrayList.add(cVar);
            this.f5190bJ.add(i3 + i2, new a(cVar.f1769ch, cVar.f1770gi.m4994bf()));
        }
        this.f5180C = this.f5180C.mo5133E(i2, arrayList.size());
        return arrayList;
    }

    /* renamed from: b */
    private C0894al m6319b(int i2, int i3) {
        boolean z = false;
        C1383a.checkArgument(i2 >= 0 && i3 >= i2 && i3 <= this.f5190bJ.size());
        int mo2689aL = mo2689aL();
        AbstractC0935ba mo2701aX = mo2701aX();
        int size = this.f5190bJ.size();
        this.f5201bU++;
        m6326c(i2, i3);
        AbstractC0935ba m6325bc = m6325bc();
        C0894al m6303a = m6303a(this.f5211cd, m6325bc, m6302a(mo2701aX, m6325bc));
        if (m6303a.f1792gs != 1 && m6303a.f1792gs != 4 && i2 < i3 && i3 == size && mo2689aL >= m6303a.f1784ci.mo2748cP()) {
            z = true;
        }
        if (z) {
            m6303a = m6303a.m2657W(4);
        }
        this.f5186bF.m6453a(i2, i3, this.f5180C);
        return m6303a;
    }

    /* renamed from: c */
    private void m6326c(int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            this.f5190bJ.remove(i4);
        }
        this.f5180C = this.f5180C.mo5134F(i2, i3);
    }

    /* renamed from: bc */
    private AbstractC0935ba m6325bc() {
        return new C0898ap(this.f5190bJ, this.f5180C);
    }

    /* renamed from: a */
    private C0894al m6303a(C0894al c0894al, AbstractC0935ba abstractC0935ba, Pair<Object, Long> pair) {
        long j2;
        C1383a.checkArgument(abstractC0935ba.isEmpty() || pair != null);
        AbstractC0935ba abstractC0935ba2 = c0894al.f1784ci;
        C0894al m2661c = c0894al.m2661c(abstractC0935ba);
        if (abstractC0935ba.isEmpty()) {
            InterfaceC1277p.a m2656cB = C0894al.m2656cB();
            long m4880g = C1253h.m4880g(this.f5214cg);
            C0894al m2660b = m2661c.m2658a(m2656cB, m4880g, m4880g, m4880g, 0L, C1259ad.f4125NG, this.f5207bz, AbstractC0992s.m3514ga()).m2660b(m2656cB);
            m2660b.f1789gA = m2660b.f1783cO;
            return m2660b;
        }
        Object obj = m2661c.f1785dc.f4206gM;
        boolean z = !obj.equals(((Pair) C1392ai.m5848R(pair)).first);
        InterfaceC1277p.a aVar = z ? new InterfaceC1277p.a(pair.first) : m2661c.f1785dc;
        long longValue = ((Long) pair.second).longValue();
        long m4880g2 = C1253h.m4880g(mo2696aS());
        if (!abstractC0935ba2.isEmpty()) {
            m4880g2 -= abstractC0935ba2.mo2217a(obj, this.f5189bI).m3221df();
        }
        if (z || longValue < m4880g2) {
            C1383a.checkState(!aVar.m5002la());
            C0894al m2660b2 = m2661c.m2658a(aVar, longValue, longValue, longValue, 0L, z ? C1259ad.f4125NG : m2661c.f1787fB, z ? this.f5207bz : m2661c.f1788fC, z ? AbstractC0992s.m3514ga() : m2661c.f1794gu).m2660b(aVar);
            m2660b2.f1789gA = longValue;
            return m2660b2;
        }
        if (longValue == m4880g2) {
            int mo2222c = abstractC0935ba.mo2222c(m2661c.f1795gv.f4206gM);
            if (mo2222c == -1 || abstractC0935ba.m3203a(mo2222c, this.f5189bI).f2225cN != abstractC0935ba.mo2217a(aVar.f4206gM, this.f5189bI).f2225cN) {
                abstractC0935ba.mo2217a(aVar.f4206gM, this.f5189bI);
                if (aVar.m5002la()) {
                    j2 = this.f5189bI.m3226i(aVar.f4207gP, aVar.f4208gQ);
                } else {
                    j2 = this.f5189bI.f2227fH;
                }
                m2661c = m2661c.m2658a(aVar, m2661c.f1783cO, m2661c.f1783cO, m2661c.f1791gr, j2 - m2661c.f1783cO, m2661c.f1787fB, m2661c.f1788fC, m2661c.f1794gu).m2660b(aVar);
                m2661c.f1789gA = j2;
            }
        } else {
            C1383a.checkState(!aVar.m5002la());
            long max = Math.max(0L, m2661c.f1790gB - (longValue - m4880g2));
            long j3 = m2661c.f1789gA;
            if (m2661c.f1795gv.equals(m2661c.f1785dc)) {
                j3 = longValue + max;
            }
            m2661c = m2661c.m2658a(aVar, longValue, longValue, longValue, max, m2661c.f1787fB, m2661c.f1788fC, m2661c.f1794gu);
            m2661c.f1789gA = j3;
        }
        return m2661c;
    }

    /* renamed from: a */
    private Pair<Object, Long> m6302a(AbstractC0935ba abstractC0935ba, AbstractC0935ba abstractC0935ba2) {
        long mo2696aS = mo2696aS();
        if (abstractC0935ba.isEmpty() || abstractC0935ba2.isEmpty()) {
            boolean z = !abstractC0935ba.isEmpty() && abstractC0935ba2.isEmpty();
            int m6323ba = z ? -1 : m6323ba();
            if (z) {
                mo2696aS = -9223372036854775807L;
            }
            return m6301a(abstractC0935ba2, m6323ba, mo2696aS);
        }
        Pair<Object, Long> m3201a = abstractC0935ba.m3201a(this.f2605U, this.f5189bI, mo2689aL(), C1253h.m4880g(mo2696aS));
        Object obj = ((Pair) C1392ai.m5848R(m3201a)).first;
        if (abstractC0935ba2.mo2222c(obj) != -1) {
            return m3201a;
        }
        Object m6363a = C1449s.m6363a(this.f2605U, this.f5189bI, this.f5199bS, this.f5200bT, obj, abstractC0935ba, abstractC0935ba2);
        if (m6363a != null) {
            abstractC0935ba2.mo2217a(m6363a, this.f5189bI);
            return m6301a(abstractC0935ba2, this.f5189bI.f2225cN, abstractC0935ba2.m3204a(this.f5189bI.f2225cN, this.f2605U).m3230dj());
        }
        return m6301a(abstractC0935ba2, -1, C7963C.TIME_UNSET);
    }

    /* renamed from: a */
    private Pair<Object, Long> m6301a(AbstractC0935ba abstractC0935ba, int i2, long j2) {
        if (abstractC0935ba.isEmpty()) {
            this.f5212ce = i2;
            if (j2 == C7963C.TIME_UNSET) {
                j2 = 0;
            }
            this.f5214cg = j2;
            this.f5213cf = 0;
            return null;
        }
        if (i2 == -1 || i2 >= abstractC0935ba.mo2748cP()) {
            i2 = abstractC0935ba.mo2226d(this.f5200bT);
            j2 = abstractC0935ba.m3204a(i2, this.f2605U).m3230dj();
        }
        return abstractC0935ba.m3201a(this.f2605U, this.f5189bI, i2, C1253h.m4880g(j2));
    }

    /* renamed from: a */
    private long m6299a(AbstractC0935ba abstractC0935ba, InterfaceC1277p.a aVar, long j2) {
        abstractC0935ba.mo2217a(aVar.f4206gM, this.f5189bI);
        return j2 + this.f5189bI.m3221df();
    }

    /* renamed from: c */
    private static boolean m6330c(C0894al c0894al) {
        return c0894al.f1792gs == 3 && c0894al.f1796gw && c0894al.f1797gx == 0;
    }

    /* renamed from: com.applovin.exoplayer2.r$a */
    private static final class a implements InterfaceC0889ag {

        /* renamed from: ch */
        private final Object f5215ch;

        /* renamed from: ci */
        private AbstractC0935ba f5216ci;

        public a(Object obj, AbstractC0935ba abstractC0935ba) {
            this.f5215ch = obj;
            this.f5216ci = abstractC0935ba;
        }

        @Override // com.applovin.exoplayer2.InterfaceC0889ag
        /* renamed from: be */
        public Object mo2611be() {
            return this.f5215ch;
        }

        @Override // com.applovin.exoplayer2.InterfaceC0889ag
        /* renamed from: bf */
        public AbstractC0935ba mo2612bf() {
            return this.f5216ci;
        }
    }
}
