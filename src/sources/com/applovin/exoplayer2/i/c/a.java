package com.applovin.exoplayer2.i.c;

import android.graphics.Bitmap;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.d;
import com.applovin.exoplayer2.i.f;
import com.applovin.exoplayer2.i.h;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class a extends d {
    private final y Rd;
    private final C0048a Re;
    private Inflater Rf;
    private final y vN;

    public a() {
        super("PgsDecoder");
        this.vN = new y();
        this.Rd = new y();
        this.Re = new C0048a();
    }

    @Override // com.applovin.exoplayer2.i.d
    protected f c(byte[] bArr, int i2, boolean z) throws h {
        this.vN.l(bArr, i2);
        ac(this.vN);
        this.Re.Y();
        ArrayList arrayList = new ArrayList();
        while (this.vN.pj() >= 3) {
            com.applovin.exoplayer2.i.a a2 = a(this.vN, this.Re);
            if (a2 != null) {
                arrayList.add(a2);
            }
        }
        return new b(Collections.unmodifiableList(arrayList));
    }

    private void ac(y yVar) {
        if (yVar.pj() <= 0 || yVar.pm() != 120) {
            return;
        }
        if (this.Rf == null) {
            this.Rf = new Inflater();
        }
        if (ai.a(yVar, this.Rd, this.Rf)) {
            yVar.l(this.Rd.hO(), this.Rd.pk());
        }
    }

    private static com.applovin.exoplayer2.i.a a(y yVar, C0048a c0048a) {
        int pk = yVar.pk();
        int po = yVar.po();
        int pp = yVar.pp();
        int il = yVar.il() + pp;
        com.applovin.exoplayer2.i.a aVar = null;
        if (il > pk) {
            yVar.fx(pk);
            return null;
        }
        if (po == 128) {
            aVar = c0048a.lU();
            c0048a.Y();
        } else {
            switch (po) {
                case 20:
                    c0048a.A(yVar, pp);
                    break;
                case 21:
                    c0048a.B(yVar, pp);
                    break;
                case 22:
                    c0048a.C(yVar, pp);
                    break;
            }
        }
        yVar.fx(il);
        return aVar;
    }

    /* renamed from: com.applovin.exoplayer2.i.c.a$a, reason: collision with other inner class name */
    private static final class C0048a {
        private final y Rg = new y();
        private final int[] Rh = new int[256];
        private boolean Ri;
        private int Rj;
        private int Rk;
        private int Rl;
        private int Rm;
        private int Rn;
        private int Ro;

        /* JADX INFO: Access modifiers changed from: private */
        public void A(y yVar, int i2) {
            if (i2 % 5 != 2) {
                return;
            }
            yVar.fz(2);
            Arrays.fill(this.Rh, 0);
            int i3 = i2 / 5;
            for (int i4 = 0; i4 < i3; i4++) {
                int po = yVar.po();
                int po2 = yVar.po();
                int po3 = yVar.po();
                int po4 = yVar.po();
                double d2 = po2;
                double d3 = po3 - 128;
                double d4 = po4 - 128;
                this.Rh[po] = (ai.k((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255) << 8) | (yVar.po() << 24) | (ai.k((int) ((1.402d * d3) + d2), 0, 255) << 16) | ai.k((int) (d2 + (d4 * 1.772d)), 0, 255);
            }
            this.Ri = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void B(y yVar, int i2) {
            int pt;
            if (i2 < 4) {
                return;
            }
            yVar.fz(3);
            int i3 = i2 - 4;
            if ((yVar.po() & 128) != 0) {
                if (i3 < 7 || (pt = yVar.pt()) < 4) {
                    return;
                }
                this.Rn = yVar.pp();
                this.Ro = yVar.pp();
                this.Rg.U(pt - 4);
                i3 -= 7;
            }
            int il = this.Rg.il();
            int pk = this.Rg.pk();
            if (il >= pk || i3 <= 0) {
                return;
            }
            int min = Math.min(i3, pk - il);
            yVar.r(this.Rg.hO(), il, min);
            this.Rg.fx(il + min);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C(y yVar, int i2) {
            if (i2 < 19) {
                return;
            }
            this.Rj = yVar.pp();
            this.Rk = yVar.pp();
            yVar.fz(11);
            this.Rl = yVar.pp();
            this.Rm = yVar.pp();
        }

        public com.applovin.exoplayer2.i.a lU() {
            int i2;
            if (this.Rj == 0 || this.Rk == 0 || this.Rn == 0 || this.Ro == 0 || this.Rg.pk() == 0 || this.Rg.il() != this.Rg.pk() || !this.Ri) {
                return null;
            }
            this.Rg.fx(0);
            int i3 = this.Rn * this.Ro;
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int po = this.Rg.po();
                if (po != 0) {
                    i2 = i4 + 1;
                    iArr[i4] = this.Rh[po];
                } else {
                    int po2 = this.Rg.po();
                    if (po2 != 0) {
                        i2 = ((po2 & 64) == 0 ? po2 & 63 : ((po2 & 63) << 8) | this.Rg.po()) + i4;
                        Arrays.fill(iArr, i4, i2, (po2 & 128) == 0 ? 0 : this.Rh[this.Rg.po()]);
                    }
                }
                i4 = i2;
            }
            return new a.C0043a().a(Bitmap.createBitmap(iArr, this.Rn, this.Ro, Bitmap.Config.ARGB_8888)).o(this.Rl / this.Rj).eg(0).b(this.Rm / this.Rk, 0).ef(0).p(this.Rn / this.Rj).q(this.Ro / this.Rk).lU();
        }

        public void Y() {
            this.Rj = 0;
            this.Rk = 0;
            this.Rl = 0;
            this.Rm = 0;
            this.Rn = 0;
            this.Ro = 0;
            this.Rg.U(0);
            this.Ri = false;
        }
    }
}
