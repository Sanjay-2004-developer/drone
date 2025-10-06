package com.applovin.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.C;

@Deprecated
/* loaded from: classes.dex */
public class j implements i {
    private final long ap = C.TIME_UNSET;
    private final long ao = C.TIME_UNSET;
    private final boolean aq = false;

    @Override // com.applovin.exoplayer2.i
    public boolean a(an anVar) {
        anVar.aD();
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean a(an anVar, boolean z) {
        anVar.k(z);
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean a(an anVar, int i2, long j2) {
        anVar.a(i2, j2);
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean b(an anVar) {
        anVar.B();
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean c(an anVar) {
        anVar.E();
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean d(an anVar) {
        if (!this.aq) {
            anVar.x();
            return true;
        }
        if (!aj() || !anVar.J()) {
            return true;
        }
        a(anVar, -this.ao);
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean e(an anVar) {
        if (!this.aq) {
            anVar.y();
            return true;
        }
        if (!ak() || !anVar.J()) {
            return true;
        }
        a(anVar, this.ap);
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean a(an anVar, int i2) {
        anVar.u(i2);
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean b(an anVar, boolean z) {
        anVar.l(z);
        return true;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean aj() {
        return !this.aq || this.ao > 0;
    }

    @Override // com.applovin.exoplayer2.i
    public boolean ak() {
        return !this.aq || this.ap > 0;
    }

    private static void a(an anVar, long j2) {
        long aN = anVar.aN() + j2;
        long aM = anVar.aM();
        if (aM != C.TIME_UNSET) {
            aN = Math.min(aN, aM);
        }
        anVar.b(Math.max(aN, 0L));
    }
}
