package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.g.m */
/* loaded from: classes.dex */
final class C1131m {

    /* renamed from: AY */
    public C1121c f3206AY;

    /* renamed from: AZ */
    public long f3207AZ;

    /* renamed from: Ba */
    public long f3208Ba;

    /* renamed from: Bb */
    public long f3209Bb;

    /* renamed from: Bc */
    public int f3210Bc;

    /* renamed from: Bj */
    public boolean f3217Bj;

    /* renamed from: Bl */
    public C1130l f3219Bl;

    /* renamed from: Bn */
    public boolean f3221Bn;

    /* renamed from: Bo */
    public long f3222Bo;

    /* renamed from: Bp */
    public boolean f3223Bp;

    /* renamed from: jA */
    public int f3224jA;

    /* renamed from: Bd */
    public long[] f3211Bd = new long[0];

    /* renamed from: Be */
    public int[] f3212Be = new int[0];

    /* renamed from: Bf */
    public int[] f3213Bf = new int[0];

    /* renamed from: Bg */
    public int[] f3214Bg = new int[0];

    /* renamed from: Bh */
    public long[] f3215Bh = new long[0];

    /* renamed from: Bi */
    public boolean[] f3216Bi = new boolean[0];

    /* renamed from: Bk */
    public boolean[] f3218Bk = new boolean[0];

    /* renamed from: Bm */
    public final C1417y f3220Bm = new C1417y();

    /* renamed from: Y */
    public void m4215Y() {
        this.f3210Bc = 0;
        this.f3222Bo = 0L;
        this.f3223Bp = false;
        this.f3217Bj = false;
        this.f3221Bn = false;
        this.f3219Bl = null;
    }

    /* renamed from: A */
    public void m4212A(int i2, int i3) {
        this.f3210Bc = i2;
        this.f3224jA = i3;
        if (this.f3212Be.length < i2) {
            this.f3211Bd = new long[i2];
            this.f3212Be = new int[i2];
        }
        if (this.f3213Bf.length < i3) {
            int i4 = (i3 * 125) / 100;
            this.f3213Bf = new int[i4];
            this.f3214Bg = new int[i4];
            this.f3215Bh = new long[i4];
            this.f3216Bi = new boolean[i4];
            this.f3218Bk = new boolean[i4];
        }
    }

    /* renamed from: cq */
    public void m4216cq(int i2) {
        this.f3220Bm.m6069U(i2);
        this.f3217Bj = true;
        this.f3221Bn = true;
    }

    /* renamed from: M */
    public void m4214M(InterfaceC1143i interfaceC1143i) throws IOException {
        interfaceC1143i.mo3944a(this.f3220Bm.m6079hO(), 0, this.f3220Bm.m6094pk());
        this.f3220Bm.m6077fx(0);
        this.f3221Bn = false;
    }

    /* renamed from: E */
    public void m4213E(C1417y c1417y) {
        c1417y.m6110r(this.f3220Bm.m6079hO(), 0, this.f3220Bm.m6094pk());
        this.f3220Bm.m6077fx(0);
        this.f3221Bn = false;
    }

    /* renamed from: cr */
    public long m4217cr(int i2) {
        return this.f3215Bh[i2] + this.f3214Bg[i2];
    }

    /* renamed from: cs */
    public boolean m4218cs(int i2) {
        return this.f3217Bj && this.f3218Bk[i2];
    }
}
