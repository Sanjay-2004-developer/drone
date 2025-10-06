package com.applovin.exoplayer2.a;

import android.os.Looper;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.applovin.exoplayer2.a.b;
import com.applovin.exoplayer2.ab;
import com.applovin.exoplayer2.ac;
import com.applovin.exoplayer2.ak;
import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.an;
import com.applovin.exoplayer2.b.g;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.c.e;
import com.applovin.exoplayer2.c.h;
import com.applovin.exoplayer2.common.a.s;
import com.applovin.exoplayer2.common.a.u;
import com.applovin.exoplayer2.common.a.x;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.h.ad;
import com.applovin.exoplayer2.h.j;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q;
import com.applovin.exoplayer2.k.d;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.m;
import com.applovin.exoplayer2.l.o;
import com.applovin.exoplayer2.l.p;
import com.applovin.exoplayer2.m.n;
import com.applovin.exoplayer2.v;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public class a implements an.d, g, com.applovin.exoplayer2.d.g, q, d.a, n {
    private final ba.c U;
    private p<b> bG;
    private final ba.a bI;
    private final com.applovin.exoplayer2.l.d bR;
    private o cm;
    private final C0017a iZ;
    private final SparseArray<b.a> ja;
    private an jb;
    private boolean jc;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b bVar, m mVar) {
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public /* synthetic */ void a(an anVar, an.c cVar) {
        an.d.CC.$default$a(this, anVar, cVar);
    }

    @Override // com.applovin.exoplayer2.an.d
    public /* synthetic */ void a(com.applovin.exoplayer2.o oVar) {
        an.d.CC.$default$a(this, oVar);
    }

    @Override // com.applovin.exoplayer2.an.b
    public /* synthetic */ void ac(int i2) {
        an.b.CC.$default$ac(this, i2);
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public /* synthetic */ void b(ak akVar) {
        an.d.CC.$default$b(this, akVar);
    }

    @Override // com.applovin.exoplayer2.b.g
    public /* synthetic */ void c(v vVar) {
        g.CC.$default$c(this, vVar);
    }

    @Override // com.applovin.exoplayer2.an.d
    public /* synthetic */ void cE() {
        an.d.CC.$default$cE(this);
    }

    @Override // com.applovin.exoplayer2.an.d
    public /* synthetic */ void e(int i2, boolean z) {
        an.d.CC.$default$e(this, i2, z);
    }

    @Override // com.applovin.exoplayer2.an.d
    public /* synthetic */ void e(List list) {
        an.d.CC.$default$e(this, list);
    }

    @Override // com.applovin.exoplayer2.d.g
    public /* synthetic */ void g(int i2, p.a aVar) {
        g.CC.$default$g(this, i2, aVar);
    }

    @Override // com.applovin.exoplayer2.an.b
    public /* synthetic */ void x(boolean z) {
        an.b.CC.$default$x(this, z);
    }

    @Override // com.applovin.exoplayer2.m.n
    public /* synthetic */ void y(v vVar) {
        n.CC.$default$y(this, vVar);
    }

    public a(com.applovin.exoplayer2.l.d dVar) {
        this.bR = (com.applovin.exoplayer2.l.d) com.applovin.exoplayer2.l.a.checkNotNull(dVar);
        this.bG = new com.applovin.exoplayer2.l.p<>(ai.pZ(), dVar, new p.b() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda21
            @Override // com.applovin.exoplayer2.l.p.b
            public final void invoke(Object obj, m mVar) {
                a.a((b) obj, mVar);
            }
        });
        ba.a aVar = new ba.a();
        this.bI = aVar;
        this.U = new ba.c();
        this.iZ = new C0017a(aVar);
        this.ja = new SparseArray<>();
    }

    public void a(final an anVar, Looper looper) {
        com.applovin.exoplayer2.l.a.checkState(this.jb == null || this.iZ.jd.isEmpty());
        this.jb = (an) com.applovin.exoplayer2.l.a.checkNotNull(anVar);
        this.cm = this.bR.a(looper, null);
        this.bG = this.bG.a(looper, new p.b() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda52
            @Override // com.applovin.exoplayer2.l.p.b
            public final void invoke(Object obj, m mVar) {
                a.this.a(anVar, (b) obj, mVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(an anVar, b bVar, m mVar) {
        bVar.a(anVar, new b.C0018b(mVar, this.ja));
    }

    public void release() {
        final b.a dr = dr();
        this.ja.put(IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, dr);
        a(dr, IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda14
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).h(b.a.this);
            }
        });
        ((o) com.applovin.exoplayer2.l.a.N(this.cm)).e(new Runnable() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                a.this.dv();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void dv() {
        this.bG.release();
    }

    public final void a(List<p.a> list, p.a aVar) {
        this.iZ.a(list, aVar, (an) com.applovin.exoplayer2.l.a.checkNotNull(this.jb));
    }

    public final void dq() {
        if (this.jc) {
            return;
        }
        final b.a dr = dr();
        this.jc = true;
        a(dr, -1, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda22
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void c(final e eVar) {
        final b.a dt = dt();
        a(dt, 1008, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda45
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.d(b.a.this, eVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(b.a aVar, e eVar, b bVar) {
        bVar.a(aVar, eVar);
        bVar.a(aVar, 1, eVar);
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void b(final String str, final long j2, final long j3) {
        final b.a dt = dt();
        a(dt, 1009, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda46
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.b(b.a.this, str, j3, j2, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(b.a aVar, String str, long j2, long j3, b bVar) {
        bVar.a(aVar, str, j2);
        bVar.a(aVar, str, j3, j2);
        bVar.a(aVar, 1, str, j2);
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void b(final v vVar, final h hVar) {
        final b.a dt = dt();
        a(dt, 1010, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda35
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.b(b.a.this, vVar, hVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(b.a aVar, v vVar, h hVar, b bVar) {
        bVar.a(aVar, vVar);
        bVar.a(aVar, vVar, hVar);
        bVar.a(aVar, 1, vVar);
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void z(final long j2) {
        final b.a dt = dt();
        a(dt, 1011, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda36
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, j2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void a(final int i2, final long j2, final long j3) {
        final b.a dt = dt();
        a(dt, PointerIconCompat.TYPE_NO_DROP, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda18
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, i2, j2, j3);
            }
        });
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void s(final String str) {
        final b.a dt = dt();
        a(dt, 1013, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda1
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, str);
            }
        });
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void d(final e eVar) {
        final b.a ds = ds();
        a(ds, 1014, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda49
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.c(b.a.this, eVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(b.a aVar, e eVar, b bVar) {
        bVar.b(aVar, eVar);
        bVar.b(aVar, 1, eVar);
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.b.g
    public final void A(final boolean z) {
        final b.a dt = dt();
        a(dt, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda24
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).e(b.a.this, z);
            }
        });
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void b(final Exception exc) {
        final b.a dt = dt();
        a(dt, 1018, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda26
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.b.g
    public final void c(final Exception exc) {
        final b.a dt = dt();
        a(dt, IronSourceError.ERROR_IS_LOAD_DURING_SHOW, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda2
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d
    public final void g(final float f2) {
        final b.a dt = dt();
        a(dt, 1019, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda54
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, f2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void a(final e eVar) {
        final b.a dt = dt();
        a(dt, 1020, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda20
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.b(b.a.this, eVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(b.a aVar, e eVar, b bVar) {
        bVar.c(aVar, eVar);
        bVar.a(aVar, 2, eVar);
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void a(final String str, final long j2, final long j3) {
        final b.a dt = dt();
        a(dt, 1021, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda16
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.a(b.a.this, str, j3, j2, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, String str, long j2, long j3, b bVar) {
        bVar.b(aVar, str, j2);
        bVar.b(aVar, str, j3, j2);
        bVar.a(aVar, 2, str, j2);
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void a(final v vVar, final h hVar) {
        final b.a dt = dt();
        a(dt, 1022, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda27
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.a(b.a.this, vVar, hVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, v vVar, h hVar, b bVar) {
        bVar.b(aVar, vVar);
        bVar.b(aVar, vVar, hVar);
        bVar.a(aVar, 2, vVar);
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void b(final int i2, final long j2) {
        final b.a ds = ds();
        a(ds, 1023, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda19
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, i2, j2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void r(final String str) {
        final b.a dt = dt();
        a(dt, 1024, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda7
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, str);
            }
        });
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void b(final e eVar) {
        final b.a ds = ds();
        a(ds, 1025, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda53
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.a(b.a.this, eVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, e eVar, b bVar) {
        bVar.d(aVar, eVar);
        bVar.b(aVar, 2, eVar);
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.m.n
    public final void a(final com.applovin.exoplayer2.m.o oVar) {
        final b.a dt = dt();
        a(dt, IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda34
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.a(b.a.this, oVar, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, com.applovin.exoplayer2.m.o oVar, b bVar) {
        bVar.a(aVar, oVar);
        bVar.a(aVar, oVar.dE, oVar.height, oVar.afl, oVar.dH);
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void a(final Object obj, final long j2) {
        final b.a dt = dt();
        a(dt, IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda10
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj2) {
                ((b) obj2).a(b.a.this, obj, j2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void a(final long j2, final int i2) {
        final b.a ds = ds();
        a(ds, IronSourceError.ERROR_RV_LOAD_DURING_LOAD, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda6
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, j2, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.m.n
    public final void a(final Exception exc) {
        final b.a dt = dt();
        a(dt, IronSourceError.ERROR_RV_SHOW_EXCEPTION, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).c(b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d
    public void f(final int i2, final int i3) {
        final b.a dt = dt();
        a(dt, IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda4
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, i2, i3);
            }
        });
    }

    @Override // com.applovin.exoplayer2.h.q
    public final void a(int i2, p.a aVar, final j jVar, final com.applovin.exoplayer2.h.m mVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, 1000, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda40
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, jVar, mVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.h.q
    public final void b(int i2, p.a aVar, final j jVar, final com.applovin.exoplayer2.h.m mVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, 1001, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda51
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, jVar, mVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.h.q
    public final void c(int i2, p.a aVar, final j jVar, final com.applovin.exoplayer2.h.m mVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, 1002, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda23
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).c(b.a.this, jVar, mVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.h.q
    public final void a(int i2, p.a aVar, final j jVar, final com.applovin.exoplayer2.h.m mVar, final IOException iOException, final boolean z) {
        final b.a f2 = f(i2, aVar);
        a(f2, 1003, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda37
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, jVar, mVar, iOException, z);
            }
        });
    }

    @Override // com.applovin.exoplayer2.h.q
    public final void a(int i2, p.a aVar, final com.applovin.exoplayer2.h.m mVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, 1004, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda38
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, mVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void b(ba baVar, final int i2) {
        this.iZ.g((an) com.applovin.exoplayer2.l.a.checkNotNull(this.jb));
        final b.a dr = dr();
        a(dr, 0, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda5
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).c(b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void a(final ab abVar, final int i2) {
        final b.a dr = dr();
        a(dr, 1, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda32
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, abVar, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void a(final ad adVar, final com.applovin.exoplayer2.j.h hVar) {
        final b.a dr = dr();
        a(dr, 2, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda8
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, adVar, hVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void w(final boolean z) {
        final b.a dr = dr();
        a(dr, 3, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda31
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.c(b.a.this, z, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(b.a aVar, boolean z, b bVar) {
        bVar.d(aVar, z);
        bVar.c(aVar, z);
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public void d(final an.a aVar) {
        final b.a dr = dr();
        a(dr, 13, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda11
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, aVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.b
    public final void d(final boolean z, final int i2) {
        final b.a dr = dr();
        a(dr, -1, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda29
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, z, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void Z(final int i2) {
        final b.a dr = dr();
        a(dr, 4, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda30
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void e(final boolean z, final int i2) {
        final b.a dr = dr();
        a(dr, 5, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda17
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, z, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void aa(final int i2) {
        final b.a dr = dr();
        a(dr, 6, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda55
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public void y(final boolean z) {
        final b.a dr = dr();
        a(dr, 7, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda44
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, z);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void ab(final int i2) {
        final b.a dr = dr();
        a(dr, 8, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda50
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).e(b.a.this, i2);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void z(final boolean z) {
        final b.a dr = dr();
        a(dr, 9, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda12
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this, z);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(final com.applovin.exoplayer2.ak r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.applovin.exoplayer2.p
            if (r0 == 0) goto L17
            r0 = r3
            com.applovin.exoplayer2.p r0 = (com.applovin.exoplayer2.p) r0
            com.applovin.exoplayer2.h.o r1 = r0.bx
            if (r1 == 0) goto L17
            com.applovin.exoplayer2.h.p$a r1 = new com.applovin.exoplayer2.h.p$a
            com.applovin.exoplayer2.h.o r0 = r0.bx
            r1.<init>(r0)
            com.applovin.exoplayer2.a.b$a r0 = r2.c(r1)
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 != 0) goto L1e
            com.applovin.exoplayer2.a.b$a r0 = r2.dr()
        L1e:
            com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda33 r1 = new com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda33
            r1.<init>()
            r3 = 10
            r2.a(r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.a.a.a(com.applovin.exoplayer2.ak):void");
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void a(final an.e eVar, final an.e eVar2, final int i2) {
        if (i2 == 1) {
            this.jc = false;
        }
        this.iZ.f((an) com.applovin.exoplayer2.l.a.checkNotNull(this.jb));
        final b.a dr = dr();
        a(dr, 11, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda28
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.a(b.a.this, i2, eVar, eVar2, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, int i2, an.e eVar, an.e eVar2, b bVar) {
        bVar.d(aVar, i2);
        bVar.a(aVar, eVar, eVar2, i2);
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public final void b(final am amVar) {
        final b.a dr = dr();
        a(dr, 12, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda25
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, amVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d, com.applovin.exoplayer2.an.b
    public void a(final ac acVar) {
        final b.a dr = dr();
        a(dr, 14, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda9
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, acVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.d
    public final void a(final com.applovin.exoplayer2.g.a aVar) {
        final b.a dr = dr();
        a(dr, 1007, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda13
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, aVar);
            }
        });
    }

    @Override // com.applovin.exoplayer2.an.b
    public final void cD() {
        final b.a dr = dr();
        a(dr, -1, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda47
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).b(b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.k.d.a
    public final void b(final int i2, final long j2, final long j3) {
        final b.a du = du();
        a(du, 1006, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda43
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).a(b.a.this, i2, j2, j3);
            }
        });
    }

    @Override // com.applovin.exoplayer2.d.g
    public final void a(int i2, p.a aVar, final int i3) {
        final b.a f2 = f(i2, aVar);
        a(f2, IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda48
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                a.a(b.a.this, i3, (b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(b.a aVar, int i2, b bVar) {
        bVar.c(aVar);
        bVar.f(aVar, i2);
    }

    @Override // com.applovin.exoplayer2.d.g
    public final void a(int i2, p.a aVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda42
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).d(b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.d.g
    public final void a(int i2, p.a aVar, final Exception exc) {
        final b.a f2 = f(i2, aVar);
        a(f2, IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda3
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).d(b.a.this, exc);
            }
        });
    }

    @Override // com.applovin.exoplayer2.d.g
    public final void b(int i2, p.a aVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda56
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).e(b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.d.g
    public final void c(int i2, p.a aVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda39
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).f(b.a.this);
            }
        });
    }

    @Override // com.applovin.exoplayer2.d.g
    public final void d(int i2, p.a aVar) {
        final b.a f2 = f(i2, aVar);
        a(f2, IronSourceError.ERROR_IS_LOAD_FAILED_NO_CANDIDATES, new p.a() { // from class: com.applovin.exoplayer2.a.a$$ExternalSyntheticLambda41
            @Override // com.applovin.exoplayer2.l.p.a
            public final void invoke(Object obj) {
                ((b) obj).g(b.a.this);
            }
        });
    }

    protected final void a(b.a aVar, int i2, p.a<b> aVar2) {
        this.ja.put(i2, aVar);
        this.bG.b(i2, aVar2);
    }

    protected final b.a dr() {
        return c(this.iZ.dw());
    }

    protected final b.a a(ba baVar, int i2, p.a aVar) {
        long aS;
        p.a aVar2 = baVar.isEmpty() ? null : aVar;
        long oK = this.bR.oK();
        boolean z = baVar.equals(this.jb.aX()) && i2 == this.jb.aL();
        long j2 = 0;
        if (aVar2 != null && aVar2.la()) {
            if (z && this.jb.aQ() == aVar2.gP && this.jb.aR() == aVar2.gQ) {
                j2 = this.jb.aN();
            }
        } else {
            if (z) {
                aS = this.jb.aS();
                return new b.a(oK, baVar, i2, aVar2, aS, this.jb.aX(), this.jb.aL(), this.iZ.dw(), this.jb.aN(), this.jb.aO());
            }
            if (!baVar.isEmpty()) {
                j2 = baVar.a(i2, this.U).dj();
            }
        }
        aS = j2;
        return new b.a(oK, baVar, i2, aVar2, aS, this.jb.aX(), this.jb.aL(), this.iZ.dw(), this.jb.aN(), this.jb.aO());
    }

    private b.a c(p.a aVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(this.jb);
        ba d2 = aVar == null ? null : this.iZ.d(aVar);
        if (aVar == null || d2 == null) {
            int aL = this.jb.aL();
            ba aX = this.jb.aX();
            if (!(aL < aX.cP())) {
                aX = ba.iw;
            }
            return a(aX, aL, (p.a) null);
        }
        return a(d2, d2.a(aVar.gM, this.bI).cN, aVar);
    }

    private b.a ds() {
        return c(this.iZ.dx());
    }

    private b.a dt() {
        return c(this.iZ.dy());
    }

    private b.a du() {
        return c(this.iZ.dz());
    }

    private b.a f(int i2, p.a aVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(this.jb);
        if (aVar != null) {
            if (this.iZ.d(aVar) != null) {
                return c(aVar);
            }
            return a(ba.iw, i2, aVar);
        }
        ba aX = this.jb.aX();
        if (!(i2 < aX.cP())) {
            aX = ba.iw;
        }
        return a(aX, i2, (p.a) null);
    }

    /* renamed from: com.applovin.exoplayer2.a.a$a, reason: collision with other inner class name */
    private static final class C0017a {
        private final ba.a bI;
        private s<p.a> jd = s.ga();
        private u<p.a, ba> je = u.gi();
        private p.a jf;
        private p.a jg;
        private p.a jh;

        public C0017a(ba.a aVar) {
            this.bI = aVar;
        }

        public p.a dw() {
            return this.jf;
        }

        public p.a dx() {
            return this.jg;
        }

        public p.a dy() {
            return this.jh;
        }

        public p.a dz() {
            if (this.jd.isEmpty()) {
                return null;
            }
            return (p.a) x.f((Iterable) this.jd);
        }

        public ba d(p.a aVar) {
            return this.je.get(aVar);
        }

        public void f(an anVar) {
            this.jf = a(anVar, this.jd, this.jg, this.bI);
        }

        public void g(an anVar) {
            this.jf = a(anVar, this.jd, this.jg, this.bI);
            d(anVar.aX());
        }

        public void a(List<p.a> list, p.a aVar, an anVar) {
            this.jd = s.d(list);
            if (!list.isEmpty()) {
                this.jg = list.get(0);
                this.jh = (p.a) com.applovin.exoplayer2.l.a.checkNotNull(aVar);
            }
            if (this.jf == null) {
                this.jf = a(anVar, this.jd, this.jg, this.bI);
            }
            d(anVar.aX());
        }

        private void d(ba baVar) {
            u.a<p.a, ba> gj = u.gj();
            if (this.jd.isEmpty()) {
                a(gj, this.jg, baVar);
                if (!Objects.equal(this.jh, this.jg)) {
                    a(gj, this.jh, baVar);
                }
                if (!Objects.equal(this.jf, this.jg) && !Objects.equal(this.jf, this.jh)) {
                    a(gj, this.jf, baVar);
                }
            } else {
                for (int i2 = 0; i2 < this.jd.size(); i2++) {
                    a(gj, this.jd.get(i2), baVar);
                }
                if (!this.jd.contains(this.jf)) {
                    a(gj, this.jf, baVar);
                }
            }
            this.je = gj.gq();
        }

        private void a(u.a<p.a, ba> aVar, p.a aVar2, ba baVar) {
            if (aVar2 == null) {
                return;
            }
            if (baVar.c(aVar2.gM) != -1) {
                aVar.l(aVar2, baVar);
                return;
            }
            ba baVar2 = this.je.get(aVar2);
            if (baVar2 != null) {
                aVar.l(aVar2, baVar2);
            }
        }

        private static p.a a(an anVar, s<p.a> sVar, p.a aVar, ba.a aVar2) {
            ba aX = anVar.aX();
            int aK = anVar.aK();
            Object b2 = aX.isEmpty() ? null : aX.b(aK);
            int B = (anVar.aP() || aX.isEmpty()) ? -1 : aX.a(aK, aVar2).B(com.applovin.exoplayer2.h.g(anVar.aN()) - aVar2.df());
            for (int i2 = 0; i2 < sVar.size(); i2++) {
                p.a aVar3 = sVar.get(i2);
                if (a(aVar3, b2, anVar.aP(), anVar.aQ(), anVar.aR(), B)) {
                    return aVar3;
                }
            }
            if (sVar.isEmpty() && aVar != null) {
                if (a(aVar, b2, anVar.aP(), anVar.aQ(), anVar.aR(), B)) {
                    return aVar;
                }
            }
            return null;
        }

        private static boolean a(p.a aVar, Object obj, boolean z, int i2, int i3, int i4) {
            if (aVar.gM.equals(obj)) {
                return (z && aVar.gP == i2 && aVar.gQ == i3) || (!z && aVar.gP == -1 && aVar.LM == i4);
            }
            return false;
        }
    }
}
