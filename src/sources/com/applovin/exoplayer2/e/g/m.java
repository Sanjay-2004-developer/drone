package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.l.y;
import java.io.IOException;

/* loaded from: classes.dex */
final class m {
    public c AY;
    public long AZ;
    public long Ba;
    public long Bb;
    public int Bc;
    public boolean Bj;
    public l Bl;
    public boolean Bn;
    public long Bo;
    public boolean Bp;
    public int jA;
    public long[] Bd = new long[0];
    public int[] Be = new int[0];
    public int[] Bf = new int[0];
    public int[] Bg = new int[0];
    public long[] Bh = new long[0];
    public boolean[] Bi = new boolean[0];
    public boolean[] Bk = new boolean[0];
    public final y Bm = new y();

    public void Y() {
        this.Bc = 0;
        this.Bo = 0L;
        this.Bp = false;
        this.Bj = false;
        this.Bn = false;
        this.Bl = null;
    }

    public void A(int i2, int i3) {
        this.Bc = i2;
        this.jA = i3;
        if (this.Be.length < i2) {
            this.Bd = new long[i2];
            this.Be = new int[i2];
        }
        if (this.Bf.length < i3) {
            int i4 = (i3 * 125) / 100;
            this.Bf = new int[i4];
            this.Bg = new int[i4];
            this.Bh = new long[i4];
            this.Bi = new boolean[i4];
            this.Bk = new boolean[i4];
        }
    }

    public void cq(int i2) {
        this.Bm.U(i2);
        this.Bj = true;
        this.Bn = true;
    }

    public void M(com.applovin.exoplayer2.e.i iVar) throws IOException {
        iVar.a(this.Bm.hO(), 0, this.Bm.pk());
        this.Bm.fx(0);
        this.Bn = false;
    }

    public void E(y yVar) {
        yVar.r(this.Bm.hO(), 0, this.Bm.pk());
        this.Bm.fx(0);
        this.Bn = false;
    }

    public long cr(int i2) {
        return this.Bh[i2] + this.Bg[i2];
    }

    public boolean cs(int i2) {
        return this.Bj && this.Bk[i2];
    }
}
