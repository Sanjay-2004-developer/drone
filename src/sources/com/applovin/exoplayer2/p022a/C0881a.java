package com.applovin.exoplayer2.p022a;

import android.os.Looper;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.C0885ac;
import com.applovin.exoplayer2.C0893ak;
import com.applovin.exoplayer2.C0895am;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1445o;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.InterfaceC0896an;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.p025a.AbstractC0992s;
import com.applovin.exoplayer2.common.p025a.AbstractC0994u;
import com.applovin.exoplayer2.common.p025a.C0997x;
import com.applovin.exoplayer2.p022a.InterfaceC0882b;
import com.applovin.exoplayer2.p023b.InterfaceC0916g;
import com.applovin.exoplayer2.p024c.C0943e;
import com.applovin.exoplayer2.p024c.C0946h;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.C1271j;
import com.applovin.exoplayer2.p048h.C1274m;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p048h.InterfaceC1278q;
import com.applovin.exoplayer2.p061j.C1349h;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1405m;
import com.applovin.exoplayer2.p063l.C1408p;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.applovin.exoplayer2.p063l.InterfaceC1407o;
import com.applovin.exoplayer2.p064m.C1443o;
import com.applovin.exoplayer2.p064m.InterfaceC1442n;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.a.a */
/* loaded from: classes.dex */
public class C0881a implements InterfaceC0896an.d, InterfaceC0916g, InterfaceC1070g, InterfaceC1278q, InterfaceC1359d.a, InterfaceC1442n {

    /* renamed from: U */
    private final AbstractC0935ba.c f1555U;

    /* renamed from: bG */
    private C1408p<InterfaceC0882b> f1556bG;

    /* renamed from: bI */
    private final AbstractC0935ba.a f1557bI;

    /* renamed from: bR */
    private final InterfaceC1396d f1558bR;

    /* renamed from: cm */
    private InterfaceC1407o f1559cm;

    /* renamed from: iZ */
    private final a f1560iZ;

    /* renamed from: ja */
    private final SparseArray<InterfaceC0882b.a> f1561ja;

    /* renamed from: jb */
    private InterfaceC0896an f1562jb;

    /* renamed from: jc */
    private boolean f1563jc;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2259a(InterfaceC0882b interfaceC0882b, C1405m c1405m) {
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public /* synthetic */ void mo2310a(InterfaceC0896an interfaceC0896an, InterfaceC0896an.c cVar) {
        InterfaceC0896an.d.CC.$default$a(this, interfaceC0896an, cVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: a */
    public /* synthetic */ void mo2315a(C1445o c1445o) {
        InterfaceC0896an.d.CC.$default$a(this, c1445o);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: ac */
    public /* synthetic */ void mo2323ac(int i2) {
        InterfaceC0896an.b.CC.$default$ac(this, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: b */
    public /* synthetic */ void mo2328b(C0893ak c0893ak) {
        InterfaceC0896an.d.CC.$default$b(this, c0893ak);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: c */
    public /* synthetic */ void mo2338c(C1468v c1468v) {
        InterfaceC0916g.CC.$default$c(this, c1468v);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: cE */
    public /* synthetic */ void mo2341cE() {
        InterfaceC0896an.d.CC.$default$cE(this);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: e */
    public /* synthetic */ void mo2348e(int i2, boolean z) {
        InterfaceC0896an.d.CC.$default$e(this, i2, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: e */
    public /* synthetic */ void mo2349e(List list) {
        InterfaceC0896an.d.CC.$default$e(this, list);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: g */
    public /* synthetic */ void mo2353g(int i2, InterfaceC1277p.a aVar) {
        InterfaceC1070g.CC.$default$g(this, i2, aVar);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: x */
    public /* synthetic */ void mo2357x(boolean z) {
        InterfaceC0896an.b.CC.$default$x(this, z);
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: y */
    public /* synthetic */ void mo2358y(C1468v c1468v) {
        InterfaceC1442n.CC.$default$y(this, c1468v);
    }

    public C0881a(InterfaceC1396d interfaceC1396d) {
        this.f1558bR = (InterfaceC1396d) C1383a.checkNotNull(interfaceC1396d);
        this.f1556bG = new C1408p<>(C1392ai.m5920pZ(), interfaceC1396d, new C1408p.b() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda21
            @Override // com.applovin.exoplayer2.p063l.C1408p.b
            public final void invoke(Object obj, C1405m c1405m) {
                C0881a.m2259a((InterfaceC0882b) obj, c1405m);
            }
        });
        AbstractC0935ba.a aVar = new AbstractC0935ba.a();
        this.f1557bI = aVar;
        this.f1555U = new AbstractC0935ba.c();
        this.f1560iZ = new a(aVar);
        this.f1561ja = new SparseArray<>();
    }

    /* renamed from: a */
    public void m2309a(final InterfaceC0896an interfaceC0896an, Looper looper) {
        C1383a.checkState(this.f1562jb == null || this.f1560iZ.f1565jd.isEmpty());
        this.f1562jb = (InterfaceC0896an) C1383a.checkNotNull(interfaceC0896an);
        this.f1559cm = this.f1558bR.mo5802a(looper, null);
        this.f1556bG = this.f1556bG.m5988a(looper, new C1408p.b() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda52
            @Override // com.applovin.exoplayer2.p063l.C1408p.b
            public final void invoke(Object obj, C1405m c1405m) {
                C0881a.this.m2260a(interfaceC0896an, (InterfaceC0882b) obj, c1405m);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2260a(InterfaceC0896an interfaceC0896an, InterfaceC0882b interfaceC0882b, C1405m c1405m) {
        interfaceC0882b.m2409a(interfaceC0896an, new InterfaceC0882b.b(c1405m, this.f1561ja));
    }

    public void release() {
        final InterfaceC0882b.a m2347dr = m2347dr();
        this.f1561ja.put(IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, m2347dr);
        m2304a(m2347dr, IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda14
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2441h(InterfaceC0882b.a.this);
            }
        });
        ((InterfaceC1407o) C1383a.m5792N(this.f1559cm)).mo5813e(new Runnable() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                C0881a.this.m2287dv();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dv */
    public /* synthetic */ void m2287dv() {
        this.f1556bG.release();
    }

    /* renamed from: a */
    public final void m2320a(List<InterfaceC1277p.a> list, InterfaceC1277p.a aVar) {
        this.f1560iZ.m2367a(list, aVar, (InterfaceC0896an) C1383a.checkNotNull(this.f1562jb));
    }

    /* renamed from: dq */
    public final void m2346dq() {
        if (this.f1563jc) {
            return;
        }
        final InterfaceC0882b.a m2347dr = m2347dr();
        this.f1563jc = true;
        m2304a(m2347dr, -1, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda22
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2375a(InterfaceC0882b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: c */
    public final void mo2337c(final C0943e c0943e) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1008, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda45
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2281d(InterfaceC0882b.a.this, c0943e, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m2281d(InterfaceC0882b.a aVar, C0943e c0943e, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2393a(aVar, c0943e);
        interfaceC0882b.m2382a(aVar, 1, c0943e);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: b */
    public final void mo2334b(final String str, final long j2, final long j3) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1009, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda46
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2268b(InterfaceC0882b.a.this, str, j3, j2, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m2268b(InterfaceC0882b.a aVar, String str, long j2, long j3, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2405a(aVar, str, j2);
        interfaceC0882b.m2406a(aVar, str, j3, j2);
        interfaceC0882b.m2384a(aVar, 1, str, j2);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: b */
    public final void mo2332b(final C1468v c1468v, final C0946h c0946h) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1010, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda35
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2266b(InterfaceC0882b.a.this, c1468v, c0946h, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m2266b(InterfaceC0882b.a aVar, C1468v c1468v, C0946h c0946h, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2400a(aVar, c1468v);
        interfaceC0882b.m2401a(aVar, c1468v, c0946h);
        interfaceC0882b.m2383a(aVar, 1, c1468v);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: z */
    public final void mo2360z(final long j2) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1011, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda36
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2385a(InterfaceC0882b.a.this, j2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: a */
    public final void mo2296a(final int i2, final long j2, final long j3) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, PointerIconCompat.TYPE_NO_DROP, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda18
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2412b(InterfaceC0882b.a.this, i2, j2, j3);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: s */
    public final void mo2355s(final String str) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1013, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda1
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2404a(InterfaceC0882b.a.this, str);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: d */
    public final void mo2344d(final C0943e c0943e) {
        final InterfaceC0882b.a m2284ds = m2284ds();
        m2304a(m2284ds, 1014, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda49
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2275c(InterfaceC0882b.a.this, c0943e, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m2275c(InterfaceC0882b.a aVar, C0943e c0943e, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2414b(aVar, c0943e);
        interfaceC0882b.m2413b(aVar, 1, c0943e);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: A */
    public final void mo2293A(final boolean z) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda24
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2437e(InterfaceC0882b.a.this, z);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: b */
    public final void mo2333b(final Exception exc) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1018, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda26
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2402a(InterfaceC0882b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0916g
    /* renamed from: c */
    public final void mo2339c(final Exception exc) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, IronSourceError.ERROR_IS_LOAD_DURING_SHOW, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda2
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2418b(InterfaceC0882b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: g */
    public final void mo2352g(final float f2) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1019, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda54
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2376a(InterfaceC0882b.a.this, f2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2311a(final C0943e c0943e) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1020, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda20
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2264b(InterfaceC0882b.a.this, c0943e, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m2264b(InterfaceC0882b.a aVar, C0943e c0943e, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2426c(aVar, c0943e);
        interfaceC0882b.m2382a(aVar, 2, c0943e);
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2319a(final String str, final long j2, final long j3) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1021, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda16
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2255a(InterfaceC0882b.a.this, str, j3, j2, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2255a(InterfaceC0882b.a aVar, String str, long j2, long j3, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2420b(aVar, str, j2);
        interfaceC0882b.m2421b(aVar, str, j3, j2);
        interfaceC0882b.m2384a(aVar, 2, str, j2);
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2316a(final C1468v c1468v, final C0946h c0946h) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1022, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda27
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2252a(InterfaceC0882b.a.this, c1468v, c0946h, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2252a(InterfaceC0882b.a aVar, C1468v c1468v, C0946h c0946h, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2416b(aVar, c1468v);
        interfaceC0882b.m2417b(aVar, c1468v, c0946h);
        interfaceC0882b.m2383a(aVar, 2, c1468v);
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: b */
    public final void mo2324b(final int i2, final long j2) {
        final InterfaceC0882b.a m2284ds = m2284ds();
        m2304a(m2284ds, 1023, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda19
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2380a(InterfaceC0882b.a.this, i2, j2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: r */
    public final void mo2354r(final String str) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, 1024, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda7
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2419b(InterfaceC0882b.a.this, str);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: b */
    public final void mo2331b(final C0943e c0943e) {
        final InterfaceC0882b.a m2284ds = m2284ds();
        m2304a(m2284ds, 1025, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda53
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2245a(InterfaceC0882b.a.this, c0943e, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2245a(InterfaceC0882b.a aVar, C0943e c0943e, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2432d(aVar, c0943e);
        interfaceC0882b.m2413b(aVar, 2, c0943e);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2314a(final C1443o c1443o) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda34
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2251a(InterfaceC0882b.a.this, c1443o, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2251a(InterfaceC0882b.a aVar, C1443o c1443o, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2399a(aVar, c1443o);
        interfaceC0882b.m2379a(aVar, c1443o.f5154dE, c1443o.height, c1443o.afl, c1443o.f5155dH);
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2318a(final Object obj, final long j2) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda10
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj2) {
                ((InterfaceC0882b) obj2).m2403a(InterfaceC0882b.a.this, obj, j2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2303a(final long j2, final int i2) {
        final InterfaceC0882b.a m2284ds = m2284ds();
        m2304a(m2284ds, IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda6
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2386a(InterfaceC0882b.a.this, j2, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1442n
    /* renamed from: a */
    public final void mo2317a(final Exception exc) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, IronSourceError.ERROR_RV_SHOW_EXCEPTION, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2428c(InterfaceC0882b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: f */
    public void mo2351f(final int i2, final int i3) {
        final InterfaceC0882b.a m2285dt = m2285dt();
        m2304a(m2285dt, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda4
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2378a(InterfaceC0882b.a.this, i2, i3);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
    /* renamed from: a */
    public final void mo2299a(int i2, InterfaceC1277p.a aVar, final C1271j c1271j, final C1274m c1274m) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, 1000, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda40
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2396a(InterfaceC0882b.a.this, c1271j, c1274m);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
    /* renamed from: b */
    public final void mo2327b(int i2, InterfaceC1277p.a aVar, final C1271j c1271j, final C1274m c1274m) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, 1001, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda51
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2415b(InterfaceC0882b.a.this, c1271j, c1274m);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
    /* renamed from: c */
    public final void mo2336c(int i2, InterfaceC1277p.a aVar, final C1271j c1271j, final C1274m c1274m) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, 1002, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda23
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2427c(InterfaceC0882b.a.this, c1271j, c1274m);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
    /* renamed from: a */
    public final void mo2300a(int i2, InterfaceC1277p.a aVar, final C1271j c1271j, final C1274m c1274m, final IOException iOException, final boolean z) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, 1003, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda37
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2397a(InterfaceC0882b.a.this, c1271j, c1274m, iOException, z);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1278q
    /* renamed from: a */
    public final void mo2301a(int i2, InterfaceC1277p.a aVar, final C1274m c1274m) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, 1004, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda38
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2398a(InterfaceC0882b.a.this, c1274m);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: b */
    public final void mo2330b(AbstractC0935ba abstractC0935ba, final int i2) {
        this.f1560iZ.m2374g((InterfaceC0896an) C1383a.checkNotNull(this.f1562jb));
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 0, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda5
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2425c(InterfaceC0882b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public final void mo2305a(final C0884ab c0884ab, final int i2) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 1, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda32
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2387a(InterfaceC0882b.a.this, c0884ab, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public final void mo2313a(final C1259ad c1259ad, final C1349h c1349h) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 2, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda8
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2395a(InterfaceC0882b.a.this, c1259ad, c1349h);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: w */
    public final void mo2356w(final boolean z) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 3, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda31
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2278c(InterfaceC0882b.a.this, z, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m2278c(InterfaceC0882b.a aVar, boolean z, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2434d(aVar, z);
        interfaceC0882b.m2429c(aVar, z);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: d */
    public void mo2343d(final InterfaceC0896an.a aVar) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 13, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda11
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2391a(InterfaceC0882b.a.this, aVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: d */
    public final void mo2345d(final boolean z, final int i2) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, -1, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda29
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2408a(InterfaceC0882b.a.this, z, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: Z */
    public final void mo2294Z(final int i2) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 4, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda30
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2377a(InterfaceC0882b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: e */
    public final void mo2350e(final boolean z, final int i2) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 5, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda17
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2423b(InterfaceC0882b.a.this, z, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: aa */
    public final void mo2321aa(final int i2) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 6, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda55
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2411b(InterfaceC0882b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: y */
    public void mo2359y(final boolean z) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 7, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda44
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2407a(InterfaceC0882b.a.this, z);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: ab */
    public final void mo2322ab(final int i2) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 8, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda50
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2436e(InterfaceC0882b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: z */
    public final void mo2361z(final boolean z) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 9, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda12
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2422b(InterfaceC0882b.a.this, z);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo2307a(final com.applovin.exoplayer2.C0893ak r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.applovin.exoplayer2.C1446p
            if (r0 == 0) goto L17
            r0 = r3
            com.applovin.exoplayer2.p r0 = (com.applovin.exoplayer2.C1446p) r0
            com.applovin.exoplayer2.h.o r1 = r0.f5178bx
            if (r1 == 0) goto L17
            com.applovin.exoplayer2.h.p$a r1 = new com.applovin.exoplayer2.h.p$a
            com.applovin.exoplayer2.h.o r0 = r0.f5178bx
            r1.<init>(r0)
            com.applovin.exoplayer2.a.b$a r0 = r2.m2272c(r1)
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 != 0) goto L1e
            com.applovin.exoplayer2.a.b$a r0 = r2.m2347dr()
        L1e:
            com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda33 r1 = new com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda33
            r1.<init>()
            r3 = 10
            r2.m2304a(r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p022a.C0881a.mo2307a(com.applovin.exoplayer2.ak):void");
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public final void mo2308a(final InterfaceC0896an.e eVar, final InterfaceC0896an.e eVar2, final int i2) {
        if (i2 == 1) {
            this.f1563jc = false;
        }
        this.f1560iZ.m2373f((InterfaceC0896an) C1383a.checkNotNull(this.f1562jb));
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 11, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda28
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2236a(InterfaceC0882b.a.this, i2, eVar, eVar2, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2236a(InterfaceC0882b.a aVar, int i2, InterfaceC0896an.e eVar, InterfaceC0896an.e eVar2, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2431d(aVar, i2);
        interfaceC0882b.m2392a(aVar, eVar, eVar2, i2);
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: b */
    public final void mo2329b(final C0895am c0895am) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 12, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda25
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2390a(InterfaceC0882b.a.this, c0895am);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d, com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: a */
    public void mo2306a(final C0885ac c0885ac) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 14, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda9
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2388a(InterfaceC0882b.a.this, c0885ac);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.d
    /* renamed from: a */
    public final void mo2312a(final C1212a c1212a) {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, 1007, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda13
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2394a(InterfaceC0882b.a.this, c1212a);
            }
        });
    }

    @Override // com.applovin.exoplayer2.InterfaceC0896an.b
    /* renamed from: cD */
    public final void mo2340cD() {
        final InterfaceC0882b.a m2347dr = m2347dr();
        m2304a(m2347dr, -1, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda47
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2410b(InterfaceC0882b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1359d.a
    /* renamed from: b */
    public final void mo2325b(final int i2, final long j2, final long j3) {
        final InterfaceC0882b.a m2286du = m2286du();
        m2304a(m2286du, 1006, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda43
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2381a(InterfaceC0882b.a.this, i2, j2, j3);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: a */
    public final void mo2298a(int i2, InterfaceC1277p.a aVar, final int i3) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda48
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                C0881a.m2235a(InterfaceC0882b.a.this, i3, (InterfaceC0882b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m2235a(InterfaceC0882b.a aVar, int i2, InterfaceC0882b interfaceC0882b) {
        interfaceC0882b.m2424c(aVar);
        interfaceC0882b.m2439f(aVar, i2);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: a */
    public final void mo2297a(int i2, InterfaceC1277p.a aVar) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda42
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2430d(InterfaceC0882b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: a */
    public final void mo2302a(int i2, InterfaceC1277p.a aVar, final Exception exc) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda3
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2433d(InterfaceC0882b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: b */
    public final void mo2326b(int i2, InterfaceC1277p.a aVar) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda56
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2435e(InterfaceC0882b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: c */
    public final void mo2335c(int i2, InterfaceC1277p.a aVar) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda39
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2438f(InterfaceC0882b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1070g
    /* renamed from: d */
    public final void mo2342d(int i2, InterfaceC1277p.a aVar) {
        final InterfaceC0882b.a m2290f = m2290f(i2, aVar);
        m2304a(m2290f, IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, new C1408p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda41
            @Override // com.applovin.exoplayer2.p063l.C1408p.a
            public final void invoke(Object obj) {
                ((InterfaceC0882b) obj).m2440g(InterfaceC0882b.a.this);
            }
        });
    }

    /* renamed from: a */
    protected final void m2304a(InterfaceC0882b.a aVar, int i2, C1408p.a<InterfaceC0882b> aVar2) {
        this.f1561ja.put(i2, aVar);
        this.f1556bG.m5990b(i2, aVar2);
    }

    /* renamed from: dr */
    protected final InterfaceC0882b.a m2347dr() {
        return m2272c(this.f1560iZ.m2369dw());
    }

    /* renamed from: a */
    protected final InterfaceC0882b.a m2295a(AbstractC0935ba abstractC0935ba, int i2, InterfaceC1277p.a aVar) {
        long mo2696aS;
        InterfaceC1277p.a aVar2 = abstractC0935ba.isEmpty() ? null : aVar;
        long mo5803oK = this.f1558bR.mo5803oK();
        boolean z = abstractC0935ba.equals(this.f1562jb.mo2701aX()) && i2 == this.f1562jb.mo2689aL();
        long j2 = 0;
        if (aVar2 != null && aVar2.m5002la()) {
            if (z && this.f1562jb.mo2694aQ() == aVar2.f4207gP && this.f1562jb.mo2695aR() == aVar2.f4208gQ) {
                j2 = this.f1562jb.mo2691aN();
            }
        } else {
            if (z) {
                mo2696aS = this.f1562jb.mo2696aS();
                return new InterfaceC0882b.a(mo5803oK, abstractC0935ba, i2, aVar2, mo2696aS, this.f1562jb.mo2701aX(), this.f1562jb.mo2689aL(), this.f1560iZ.m2369dw(), this.f1562jb.mo2691aN(), this.f1562jb.mo2692aO());
            }
            if (!abstractC0935ba.isEmpty()) {
                j2 = abstractC0935ba.m3204a(i2, this.f1555U).m3230dj();
            }
        }
        mo2696aS = j2;
        return new InterfaceC0882b.a(mo5803oK, abstractC0935ba, i2, aVar2, mo2696aS, this.f1562jb.mo2701aX(), this.f1562jb.mo2689aL(), this.f1560iZ.m2369dw(), this.f1562jb.mo2691aN(), this.f1562jb.mo2692aO());
    }

    /* renamed from: c */
    private InterfaceC0882b.a m2272c(InterfaceC1277p.a aVar) {
        C1383a.checkNotNull(this.f1562jb);
        AbstractC0935ba m2368d = aVar == null ? null : this.f1560iZ.m2368d(aVar);
        if (aVar == null || m2368d == null) {
            int mo2689aL = this.f1562jb.mo2689aL();
            AbstractC0935ba mo2701aX = this.f1562jb.mo2701aX();
            if (!(mo2689aL < mo2701aX.mo2748cP())) {
                mo2701aX = AbstractC0935ba.f2223iw;
            }
            return m2295a(mo2701aX, mo2689aL, (InterfaceC1277p.a) null);
        }
        return m2295a(m2368d, m2368d.mo2217a(aVar.f4206gM, this.f1557bI).f2225cN, aVar);
    }

    /* renamed from: ds */
    private InterfaceC0882b.a m2284ds() {
        return m2272c(this.f1560iZ.m2370dx());
    }

    /* renamed from: dt */
    private InterfaceC0882b.a m2285dt() {
        return m2272c(this.f1560iZ.m2371dy());
    }

    /* renamed from: du */
    private InterfaceC0882b.a m2286du() {
        return m2272c(this.f1560iZ.m2372dz());
    }

    /* renamed from: f */
    private InterfaceC0882b.a m2290f(int i2, InterfaceC1277p.a aVar) {
        C1383a.checkNotNull(this.f1562jb);
        if (aVar != null) {
            if (this.f1560iZ.m2368d(aVar) != null) {
                return m2272c(aVar);
            }
            return m2295a(AbstractC0935ba.f2223iw, i2, aVar);
        }
        AbstractC0935ba mo2701aX = this.f1562jb.mo2701aX();
        if (!(i2 < mo2701aX.mo2748cP())) {
            mo2701aX = AbstractC0935ba.f2223iw;
        }
        return m2295a(mo2701aX, i2, (InterfaceC1277p.a) null);
    }

    /* renamed from: com.applovin.exoplayer2.a.a$a */
    private static final class a {

        /* renamed from: bI */
        private final AbstractC0935ba.a f1564bI;

        /* renamed from: jd */
        private AbstractC0992s<InterfaceC1277p.a> f1565jd = AbstractC0992s.m3514ga();

        /* renamed from: je */
        private AbstractC0994u<InterfaceC1277p.a, AbstractC0935ba> f1566je = AbstractC0994u.m3537gi();

        /* renamed from: jf */
        private InterfaceC1277p.a f1567jf;

        /* renamed from: jg */
        private InterfaceC1277p.a f1568jg;

        /* renamed from: jh */
        private InterfaceC1277p.a f1569jh;

        public a(AbstractC0935ba.a aVar) {
            this.f1564bI = aVar;
        }

        /* renamed from: dw */
        public InterfaceC1277p.a m2369dw() {
            return this.f1567jf;
        }

        /* renamed from: dx */
        public InterfaceC1277p.a m2370dx() {
            return this.f1568jg;
        }

        /* renamed from: dy */
        public InterfaceC1277p.a m2371dy() {
            return this.f1569jh;
        }

        /* renamed from: dz */
        public InterfaceC1277p.a m2372dz() {
            if (this.f1565jd.isEmpty()) {
                return null;
            }
            return (InterfaceC1277p.a) C0997x.m3572f((Iterable) this.f1565jd);
        }

        /* renamed from: d */
        public AbstractC0935ba m2368d(InterfaceC1277p.a aVar) {
            return this.f1566je.get(aVar);
        }

        /* renamed from: f */
        public void m2373f(InterfaceC0896an interfaceC0896an) {
            this.f1567jf = m2363a(interfaceC0896an, this.f1565jd, this.f1568jg, this.f1564bI);
        }

        /* renamed from: g */
        public void m2374g(InterfaceC0896an interfaceC0896an) {
            this.f1567jf = m2363a(interfaceC0896an, this.f1565jd, this.f1568jg, this.f1564bI);
            m2366d(interfaceC0896an.mo2701aX());
        }

        /* renamed from: a */
        public void m2367a(List<InterfaceC1277p.a> list, InterfaceC1277p.a aVar, InterfaceC0896an interfaceC0896an) {
            this.f1565jd = AbstractC0992s.m3512d(list);
            if (!list.isEmpty()) {
                this.f1568jg = list.get(0);
                this.f1569jh = (InterfaceC1277p.a) C1383a.checkNotNull(aVar);
            }
            if (this.f1567jf == null) {
                this.f1567jf = m2363a(interfaceC0896an, this.f1565jd, this.f1568jg, this.f1564bI);
            }
            m2366d(interfaceC0896an.mo2701aX());
        }

        /* renamed from: d */
        private void m2366d(AbstractC0935ba abstractC0935ba) {
            AbstractC0994u.a<InterfaceC1277p.a, AbstractC0935ba> m3538gj = AbstractC0994u.m3538gj();
            if (this.f1565jd.isEmpty()) {
                m2364a(m3538gj, this.f1568jg, abstractC0935ba);
                if (!Objects.equal(this.f1569jh, this.f1568jg)) {
                    m2364a(m3538gj, this.f1569jh, abstractC0935ba);
                }
                if (!Objects.equal(this.f1567jf, this.f1568jg) && !Objects.equal(this.f1567jf, this.f1569jh)) {
                    m2364a(m3538gj, this.f1567jf, abstractC0935ba);
                }
            } else {
                for (int i2 = 0; i2 < this.f1565jd.size(); i2++) {
                    m2364a(m3538gj, this.f1565jd.get(i2), abstractC0935ba);
                }
                if (!this.f1565jd.contains(this.f1567jf)) {
                    m2364a(m3538gj, this.f1567jf, abstractC0935ba);
                }
            }
            this.f1566je = m3538gj.m3545gq();
        }

        /* renamed from: a */
        private void m2364a(AbstractC0994u.a<InterfaceC1277p.a, AbstractC0935ba> aVar, InterfaceC1277p.a aVar2, AbstractC0935ba abstractC0935ba) {
            if (aVar2 == null) {
                return;
            }
            if (abstractC0935ba.mo2222c(aVar2.f4206gM) != -1) {
                aVar.m3547l(aVar2, abstractC0935ba);
                return;
            }
            AbstractC0935ba abstractC0935ba2 = this.f1566je.get(aVar2);
            if (abstractC0935ba2 != null) {
                aVar.m3547l(aVar2, abstractC0935ba2);
            }
        }

        /* renamed from: a */
        private static InterfaceC1277p.a m2363a(InterfaceC0896an interfaceC0896an, AbstractC0992s<InterfaceC1277p.a> abstractC0992s, InterfaceC1277p.a aVar, AbstractC0935ba.a aVar2) {
            AbstractC0935ba mo2701aX = interfaceC0896an.mo2701aX();
            int mo2688aK = interfaceC0896an.mo2688aK();
            Object mo2220b = mo2701aX.isEmpty() ? null : mo2701aX.mo2220b(mo2688aK);
            int m3210B = (interfaceC0896an.mo2693aP() || mo2701aX.isEmpty()) ? -1 : mo2701aX.m3203a(mo2688aK, aVar2).m3210B(C1253h.m4880g(interfaceC0896an.mo2691aN()) - aVar2.m3221df());
            for (int i2 = 0; i2 < abstractC0992s.size(); i2++) {
                InterfaceC1277p.a aVar3 = abstractC0992s.get(i2);
                if (m2365a(aVar3, mo2220b, interfaceC0896an.mo2693aP(), interfaceC0896an.mo2694aQ(), interfaceC0896an.mo2695aR(), m3210B)) {
                    return aVar3;
                }
            }
            if (abstractC0992s.isEmpty() && aVar != null) {
                if (m2365a(aVar, mo2220b, interfaceC0896an.mo2693aP(), interfaceC0896an.mo2694aQ(), interfaceC0896an.mo2695aR(), m3210B)) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: a */
        private static boolean m2365a(InterfaceC1277p.a aVar, Object obj, boolean z, int i2, int i3, int i4) {
            if (aVar.f4206gM.equals(obj)) {
                return (z && aVar.f4207gP == i2 && aVar.f4208gQ == i3) || (!z && aVar.f4207gP == -1 && aVar.f4205LM == i4);
            }
            return false;
        }
    }
}
