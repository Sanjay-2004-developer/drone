package com.applovin.exoplayer2.h;

import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.ba;
import com.applovin.exoplayer2.d.g;
import com.applovin.exoplayer2.h.p;
import com.applovin.exoplayer2.h.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a implements p {
    private ba ci;
    private Looper gU;
    private final ArrayList<p.b> KM = new ArrayList<>(1);
    private final HashSet<p.b> KN = new HashSet<>(1);
    private final q.a KO = new q.a();
    private final g.a fY = new g.a();

    protected abstract void b(com.applovin.exoplayer2.k.aa aaVar);

    protected void kH() {
    }

    protected void kI() {
    }

    protected abstract void kJ();

    @Override // com.applovin.exoplayer2.h.p
    public /* synthetic */ ba lb() {
        return p.CC.$default$lb(this);
    }

    @Override // com.applovin.exoplayer2.h.p
    public /* synthetic */ boolean lc() {
        return p.CC.$default$lc(this);
    }

    protected final void e(ba baVar) {
        this.ci = baVar;
        Iterator<p.b> it = this.KM.iterator();
        while (it.hasNext()) {
            it.next().onSourceInfoRefreshed(this, baVar);
        }
    }

    protected final q.a e(p.a aVar) {
        return this.KO.b(0, aVar, 0L);
    }

    protected final q.a a(int i2, p.a aVar, long j2) {
        return this.KO.b(i2, aVar, j2);
    }

    protected final g.a f(p.a aVar) {
        return this.fY.h(0, aVar);
    }

    protected final g.a i(int i2, p.a aVar) {
        return this.fY.h(i2, aVar);
    }

    protected final boolean isEnabled() {
        return !this.KN.isEmpty();
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void a(Handler handler, q qVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(handler);
        com.applovin.exoplayer2.l.a.checkNotNull(qVar);
        this.KO.a(handler, qVar);
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void a(q qVar) {
        this.KO.a(qVar);
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void b(Handler handler, com.applovin.exoplayer2.d.g gVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(handler);
        com.applovin.exoplayer2.l.a.checkNotNull(gVar);
        this.fY.a(handler, gVar);
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void f(com.applovin.exoplayer2.d.g gVar) {
        this.fY.a(gVar);
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void a(p.b bVar, com.applovin.exoplayer2.k.aa aaVar) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.gU;
        com.applovin.exoplayer2.l.a.checkArgument(looper == null || looper == myLooper);
        ba baVar = this.ci;
        this.KM.add(bVar);
        if (this.gU == null) {
            this.gU = myLooper;
            this.KN.add(bVar);
            b(aaVar);
        } else if (baVar != null) {
            a(bVar);
            bVar.onSourceInfoRefreshed(this, baVar);
        }
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void a(p.b bVar) {
        com.applovin.exoplayer2.l.a.checkNotNull(this.gU);
        boolean isEmpty = this.KN.isEmpty();
        this.KN.add(bVar);
        if (isEmpty) {
            kH();
        }
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void b(p.b bVar) {
        boolean z = !this.KN.isEmpty();
        this.KN.remove(bVar);
        if (z && this.KN.isEmpty()) {
            kI();
        }
    }

    @Override // com.applovin.exoplayer2.h.p
    public final void c(p.b bVar) {
        this.KM.remove(bVar);
        if (this.KM.isEmpty()) {
            this.gU = null;
            this.ci = null;
            this.KN.clear();
            kJ();
            return;
        }
        b(bVar);
    }
}
