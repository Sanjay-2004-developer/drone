package com.applovin.exoplayer2;

import com.applovin.exoplayer2.ar;
import com.applovin.exoplayer2.as;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class e implements ar, as {
    private final int V;
    private at X;
    private int Y;
    private int Z;
    private com.applovin.exoplayer2.h.x aa;
    private v[] ab;
    private long ac;
    private long ad;
    private boolean af;
    private boolean ag;
    private final w W = new w();
    private long ae = Long.MIN_VALUE;

    @Override // com.applovin.exoplayer2.ar
    public final as N() {
        return this;
    }

    @Override // com.applovin.exoplayer2.ar
    public com.applovin.exoplayer2.l.s O() {
        return null;
    }

    @Override // com.applovin.exoplayer2.as
    public int Z() throws p {
        return 0;
    }

    @Override // com.applovin.exoplayer2.ar
    public /* synthetic */ void a(float f2, float f3) {
        ar.CC.$default$a(this, f2, f3);
    }

    @Override // com.applovin.exoplayer2.ao.b
    public void a(int i2, Object obj) throws p {
    }

    protected void a(long j2, boolean z) throws p {
    }

    protected void a(boolean z, boolean z2) throws p {
    }

    protected void a(v[] vVarArr, long j2, long j3) throws p {
    }

    protected void aa() throws p {
    }

    protected void ab() {
    }

    protected void ac() {
    }

    protected void ad() {
    }

    public e(int i2) {
        this.V = i2;
    }

    @Override // com.applovin.exoplayer2.ar, com.applovin.exoplayer2.as
    public final int M() {
        return this.V;
    }

    @Override // com.applovin.exoplayer2.ar
    public final void p(int i2) {
        this.Y = i2;
    }

    @Override // com.applovin.exoplayer2.ar
    public final int P() {
        return this.Z;
    }

    @Override // com.applovin.exoplayer2.ar
    public final void a(at atVar, v[] vVarArr, com.applovin.exoplayer2.h.x xVar, long j2, boolean z, boolean z2, long j3, long j4) throws p {
        com.applovin.exoplayer2.l.a.checkState(this.Z == 0);
        this.X = atVar;
        this.Z = 1;
        this.ad = j2;
        a(z, z2);
        a(vVarArr, xVar, j3, j4);
        a(j2, z);
    }

    @Override // com.applovin.exoplayer2.ar
    public final void start() throws p {
        com.applovin.exoplayer2.l.a.checkState(this.Z == 1);
        this.Z = 2;
        aa();
    }

    @Override // com.applovin.exoplayer2.ar
    public final void a(v[] vVarArr, com.applovin.exoplayer2.h.x xVar, long j2, long j3) throws p {
        com.applovin.exoplayer2.l.a.checkState(!this.af);
        this.aa = xVar;
        if (this.ae == Long.MIN_VALUE) {
            this.ae = j2;
        }
        this.ab = vVarArr;
        this.ac = j3;
        a(vVarArr, j2, j3);
    }

    @Override // com.applovin.exoplayer2.ar
    public final com.applovin.exoplayer2.h.x Q() {
        return this.aa;
    }

    @Override // com.applovin.exoplayer2.ar
    public final boolean R() {
        return this.ae == Long.MIN_VALUE;
    }

    @Override // com.applovin.exoplayer2.ar
    public final long S() {
        return this.ae;
    }

    @Override // com.applovin.exoplayer2.ar
    public final void T() {
        this.af = true;
    }

    @Override // com.applovin.exoplayer2.ar
    public final boolean U() {
        return this.af;
    }

    @Override // com.applovin.exoplayer2.ar
    public final void V() throws IOException {
        ((com.applovin.exoplayer2.h.x) com.applovin.exoplayer2.l.a.checkNotNull(this.aa)).kR();
    }

    @Override // com.applovin.exoplayer2.ar
    public final void d(long j2) throws p {
        this.af = false;
        this.ad = j2;
        this.ae = j2;
        a(j2, false);
    }

    @Override // com.applovin.exoplayer2.ar
    public final void W() {
        com.applovin.exoplayer2.l.a.checkState(this.Z == 2);
        this.Z = 1;
        ab();
    }

    @Override // com.applovin.exoplayer2.ar
    public final void X() {
        com.applovin.exoplayer2.l.a.checkState(this.Z == 1);
        this.W.clear();
        this.Z = 0;
        this.aa = null;
        this.ab = null;
        this.af = false;
        ac();
    }

    @Override // com.applovin.exoplayer2.ar
    public final void Y() {
        com.applovin.exoplayer2.l.a.checkState(this.Z == 0);
        this.W.clear();
        ad();
    }

    protected final w ae() {
        this.W.clear();
        return this.W;
    }

    protected final v[] af() {
        return (v[]) com.applovin.exoplayer2.l.a.checkNotNull(this.ab);
    }

    protected final at ag() {
        return (at) com.applovin.exoplayer2.l.a.checkNotNull(this.X);
    }

    protected final int ah() {
        return this.Y;
    }

    protected final p a(Throwable th, v vVar, int i2) {
        return a(th, vVar, false, i2);
    }

    protected final p a(Throwable th, v vVar, boolean z, int i2) {
        int i3;
        if (vVar != null && !this.ag) {
            this.ag = true;
            try {
                int af = as.CC.af(b(vVar));
                this.ag = false;
                i3 = af;
            } catch (p unused) {
                this.ag = false;
            } catch (Throwable th2) {
                this.ag = false;
                throw th2;
            }
            return p.a(th, getName(), ah(), vVar, i3, z, i2);
        }
        i3 = 4;
        return p.a(th, getName(), ah(), vVar, i3, z, i2);
    }

    protected final int a(w wVar, com.applovin.exoplayer2.c.g gVar, int i2) {
        int b2 = ((com.applovin.exoplayer2.h.x) com.applovin.exoplayer2.l.a.checkNotNull(this.aa)).b(wVar, gVar, i2);
        if (b2 == -4) {
            if (gVar.gY()) {
                this.ae = Long.MIN_VALUE;
                return this.af ? -4 : -3;
            }
            gVar.rJ += this.ac;
            this.ae = Math.max(this.ae, gVar.rJ);
        } else if (b2 == -5) {
            v vVar = (v) com.applovin.exoplayer2.l.a.checkNotNull(wVar.dU);
            if (vVar.dD != Long.MAX_VALUE) {
                wVar.dU = vVar.bR().p(vVar.dD + this.ac).bT();
            }
        }
        return b2;
    }

    protected int e(long j2) {
        return ((com.applovin.exoplayer2.h.x) com.applovin.exoplayer2.l.a.checkNotNull(this.aa)).aS(j2 - this.ac);
    }

    protected final boolean ai() {
        return R() ? this.af : ((com.applovin.exoplayer2.h.x) com.applovin.exoplayer2.l.a.checkNotNull(this.aa)).isReady();
    }
}
