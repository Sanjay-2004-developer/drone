package com.applovin.exoplayer2.e.h;

import androidx.work.WorkRequest;
import com.applovin.exoplayer2.e.k;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.l.ai;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
final class a implements f {
    private long BA;
    private long BB;
    private final e Br;
    private final long Bs;
    private final long Bt;
    private final h Bu;
    private long Bv;
    private long Bw;
    private long Bx;
    private long By;
    private long Bz;
    private int Z;

    public a(h hVar, long j2, long j3, long j4, long j5, boolean z) {
        com.applovin.exoplayer2.l.a.checkArgument(j2 >= 0 && j3 > j2);
        this.Bu = hVar;
        this.Bs = j2;
        this.Bt = j3;
        if (j4 == j3 - j2 || z) {
            this.Bv = j5;
            this.Z = 4;
        } else {
            this.Z = 0;
        }
        this.Br = new e();
    }

    @Override // com.applovin.exoplayer2.e.h.f
    public long N(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int i2 = this.Z;
        if (i2 == 0) {
            long ie = iVar.ie();
            this.Bw = ie;
            this.Z = 1;
            long j2 = this.Bt - 65307;
            if (j2 > ie) {
                return j2;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                long O = O(iVar);
                if (O != -1) {
                    return O;
                }
                this.Z = 3;
            } else if (i2 != 3) {
                if (i2 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            P(iVar);
            this.Z = 4;
            return -(this.BA + 2);
        }
        this.Bv = Q(iVar);
        this.Z = 4;
        return this.Bw;
    }

    @Override // com.applovin.exoplayer2.e.h.f
    /* renamed from: iW, reason: merged with bridge method [inline-methods] */
    public C0036a iX() {
        if (this.Bv != 0) {
            return new C0036a();
        }
        return null;
    }

    @Override // com.applovin.exoplayer2.e.h.f
    public void aC(long j2) {
        this.Bx = ai.b(j2, 0L, this.Bv - 1);
        this.Z = 2;
        this.By = this.Bs;
        this.Bz = this.Bt;
        this.BA = 0L;
        this.BB = this.Bv;
    }

    private long O(com.applovin.exoplayer2.e.i iVar) throws IOException {
        if (this.By == this.Bz) {
            return -1L;
        }
        long ie = iVar.ie();
        if (!this.Br.c(iVar, this.Bz)) {
            long j2 = this.By;
            if (j2 != ie) {
                return j2;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.Br.f(iVar, false);
        iVar.ic();
        long j3 = this.Bx - this.Br.BN;
        int i2 = this.Br.BT + this.Br.BU;
        if (0 <= j3 && j3 < 72000) {
            return -1L;
        }
        if (j3 < 0) {
            this.Bz = ie;
            this.BB = this.Br.BN;
        } else {
            this.By = iVar.ie() + i2;
            this.BA = this.Br.BN;
        }
        long j4 = this.Bz;
        long j5 = this.By;
        if (j4 - j5 < 100000) {
            this.Bz = j5;
            return j5;
        }
        long ie2 = iVar.ie() - (i2 * (j3 <= 0 ? 2L : 1L));
        long j6 = this.Bz;
        long j7 = this.By;
        return ai.b(ie2 + ((j3 * (j6 - j7)) / (this.BB - this.BA)), j7, j6 - 1);
    }

    private void P(com.applovin.exoplayer2.e.i iVar) throws IOException {
        while (true) {
            this.Br.T(iVar);
            this.Br.f(iVar, false);
            if (this.Br.BN <= this.Bx) {
                iVar.bH(this.Br.BT + this.Br.BU);
                this.By = iVar.ie();
                this.BA = this.Br.BN;
            } else {
                iVar.ic();
                return;
            }
        }
    }

    long Q(com.applovin.exoplayer2.e.i iVar) throws IOException {
        this.Br.Y();
        if (!this.Br.T(iVar)) {
            throw new EOFException();
        }
        this.Br.f(iVar, false);
        iVar.bH(this.Br.BT + this.Br.BU);
        long j2 = this.Br.BN;
        while ((this.Br.bs & 4) != 4 && this.Br.T(iVar) && iVar.ie() < this.Bt && this.Br.f(iVar, true) && k.a(iVar, this.Br.BT + this.Br.BU)) {
            j2 = this.Br.BN;
        }
        return j2;
    }

    /* renamed from: com.applovin.exoplayer2.e.h.a$a, reason: collision with other inner class name */
    private final class C0036a implements v {
        @Override // com.applovin.exoplayer2.e.v
        public boolean hU() {
            return true;
        }

        private C0036a() {
        }

        @Override // com.applovin.exoplayer2.e.v
        public v.a ai(long j2) {
            return new v.a(new w(j2, ai.b((a.this.Bs + ((a.this.Bu.aF(j2) * (a.this.Bt - a.this.Bs)) / a.this.Bv)) - WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, a.this.Bs, a.this.Bt - 1)));
        }

        @Override // com.applovin.exoplayer2.e.v
        public long dd() {
            return a.this.Bu.aE(a.this.Bv);
        }
    }
}
