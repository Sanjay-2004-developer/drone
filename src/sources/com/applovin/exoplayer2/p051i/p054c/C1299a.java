package com.applovin.exoplayer2.p051i.p054c;

import android.graphics.Bitmap;
import com.applovin.exoplayer2.p051i.AbstractC1301d;
import com.applovin.exoplayer2.p051i.C1289a;
import com.applovin.exoplayer2.p051i.C1324h;
import com.applovin.exoplayer2.p051i.InterfaceC1312f;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

/* renamed from: com.applovin.exoplayer2.i.c.a */
/* loaded from: classes.dex */
public final class C1299a extends AbstractC1301d {

    /* renamed from: Rd */
    private final C1417y f4546Rd;

    /* renamed from: Re */
    private final a f4547Re;

    /* renamed from: Rf */
    private Inflater f4548Rf;

    /* renamed from: vN */
    private final C1417y f4549vN;

    public C1299a() {
        super("PgsDecoder");
        this.f4549vN = new C1417y();
        this.f4546Rd = new C1417y();
        this.f4547Re = new a();
    }

    @Override // com.applovin.exoplayer2.p051i.AbstractC1301d
    /* renamed from: c */
    protected InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) throws C1324h {
        this.f4549vN.m6081l(bArr, i2);
        m5297ac(this.f4549vN);
        this.f4547Re.m5304Y();
        ArrayList arrayList = new ArrayList();
        while (this.f4549vN.m6093pj() >= 3) {
            C1289a m5296a = m5296a(this.f4549vN, this.f4547Re);
            if (m5296a != null) {
                arrayList.add(m5296a);
            }
        }
        return new C1300b(Collections.unmodifiableList(arrayList));
    }

    /* renamed from: ac */
    private void m5297ac(C1417y c1417y) {
        if (c1417y.m6093pj() <= 0 || c1417y.m6096pm() != 120) {
            return;
        }
        if (this.f4548Rf == null) {
            this.f4548Rf = new Inflater();
        }
        if (C1392ai.m5869a(c1417y, this.f4546Rd, this.f4548Rf)) {
            c1417y.m6081l(this.f4546Rd.m6079hO(), this.f4546Rd.m6094pk());
        }
    }

    /* renamed from: a */
    private static C1289a m5296a(C1417y c1417y, a aVar) {
        int m6094pk = c1417y.m6094pk();
        int m6098po = c1417y.m6098po();
        int m6099pp = c1417y.m6099pp();
        int m6080il = c1417y.m6080il() + m6099pp;
        C1289a c1289a = null;
        if (m6080il > m6094pk) {
            c1417y.m6077fx(m6094pk);
            return null;
        }
        if (m6098po == 128) {
            c1289a = aVar.m5305lU();
            aVar.m5304Y();
        } else {
            switch (m6098po) {
                case 20:
                    aVar.m5298A(c1417y, m6099pp);
                    break;
                case 21:
                    aVar.m5299B(c1417y, m6099pp);
                    break;
                case 22:
                    aVar.m5300C(c1417y, m6099pp);
                    break;
            }
        }
        c1417y.m6077fx(m6080il);
        return c1289a;
    }

    /* renamed from: com.applovin.exoplayer2.i.c.a$a */
    private static final class a {

        /* renamed from: Rg */
        private final C1417y f4550Rg = new C1417y();

        /* renamed from: Rh */
        private final int[] f4551Rh = new int[256];

        /* renamed from: Ri */
        private boolean f4552Ri;

        /* renamed from: Rj */
        private int f4553Rj;

        /* renamed from: Rk */
        private int f4554Rk;

        /* renamed from: Rl */
        private int f4555Rl;

        /* renamed from: Rm */
        private int f4556Rm;

        /* renamed from: Rn */
        private int f4557Rn;

        /* renamed from: Ro */
        private int f4558Ro;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: A */
        public void m5298A(C1417y c1417y, int i2) {
            if (i2 % 5 != 2) {
                return;
            }
            c1417y.m6078fz(2);
            Arrays.fill(this.f4551Rh, 0);
            int i3 = i2 / 5;
            for (int i4 = 0; i4 < i3; i4++) {
                int m6098po = c1417y.m6098po();
                int m6098po2 = c1417y.m6098po();
                int m6098po3 = c1417y.m6098po();
                int m6098po4 = c1417y.m6098po();
                double d2 = m6098po2;
                double d3 = m6098po3 - 128;
                double d4 = m6098po4 - 128;
                this.f4551Rh[m6098po] = (C1392ai.m5912k((int) ((d2 - (0.34414d * d4)) - (d3 * 0.71414d)), 0, 255) << 8) | (c1417y.m6098po() << 24) | (C1392ai.m5912k((int) ((1.402d * d3) + d2), 0, 255) << 16) | C1392ai.m5912k((int) (d2 + (d4 * 1.772d)), 0, 255);
            }
            this.f4552Ri = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: B */
        public void m5299B(C1417y c1417y, int i2) {
            int m6103pt;
            if (i2 < 4) {
                return;
            }
            c1417y.m6078fz(3);
            int i3 = i2 - 4;
            if ((c1417y.m6098po() & 128) != 0) {
                if (i3 < 7 || (m6103pt = c1417y.m6103pt()) < 4) {
                    return;
                }
                this.f4557Rn = c1417y.m6099pp();
                this.f4558Ro = c1417y.m6099pp();
                this.f4550Rg.m6069U(m6103pt - 4);
                i3 -= 7;
            }
            int m6080il = this.f4550Rg.m6080il();
            int m6094pk = this.f4550Rg.m6094pk();
            if (m6080il >= m6094pk || i3 <= 0) {
                return;
            }
            int min = Math.min(i3, m6094pk - m6080il);
            c1417y.m6110r(this.f4550Rg.m6079hO(), m6080il, min);
            this.f4550Rg.m6077fx(m6080il + min);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: C */
        public void m5300C(C1417y c1417y, int i2) {
            if (i2 < 19) {
                return;
            }
            this.f4553Rj = c1417y.m6099pp();
            this.f4554Rk = c1417y.m6099pp();
            c1417y.m6078fz(11);
            this.f4555Rl = c1417y.m6099pp();
            this.f4556Rm = c1417y.m6099pp();
        }

        /* renamed from: lU */
        public C1289a m5305lU() {
            int i2;
            if (this.f4553Rj == 0 || this.f4554Rk == 0 || this.f4557Rn == 0 || this.f4558Ro == 0 || this.f4550Rg.m6094pk() == 0 || this.f4550Rg.m6080il() != this.f4550Rg.m6094pk() || !this.f4552Ri) {
                return null;
            }
            this.f4550Rg.m6077fx(0);
            int i3 = this.f4557Rn * this.f4558Ro;
            int[] iArr = new int[i3];
            int i4 = 0;
            while (i4 < i3) {
                int m6098po = this.f4550Rg.m6098po();
                if (m6098po != 0) {
                    i2 = i4 + 1;
                    iArr[i4] = this.f4551Rh[m6098po];
                } else {
                    int m6098po2 = this.f4550Rg.m6098po();
                    if (m6098po2 != 0) {
                        i2 = ((m6098po2 & 64) == 0 ? m6098po2 & 63 : ((m6098po2 & 63) << 8) | this.f4550Rg.m6098po()) + i4;
                        Arrays.fill(iArr, i4, i2, (m6098po2 & 128) == 0 ? 0 : this.f4551Rh[this.f4550Rg.m6098po()]);
                    }
                }
                i4 = i2;
            }
            return new C1289a.a().m5191a(Bitmap.createBitmap(iArr, this.f4557Rn, this.f4558Ro, Bitmap.Config.ARGB_8888)).m5206o(this.f4555Rl / this.f4553Rj).m5197eg(0).m5193b(this.f4556Rm / this.f4554Rk, 0).m5196ef(0).m5207p(this.f4557Rn / this.f4553Rj).m5208q(this.f4558Ro / this.f4554Rk).m5204lU();
        }

        /* renamed from: Y */
        public void m5304Y() {
            this.f4553Rj = 0;
            this.f4554Rk = 0;
            this.f4555Rl = 0;
            this.f4556Rm = 0;
            this.f4557Rn = 0;
            this.f4558Ro = 0;
            this.f4550Rg.m6069U(0);
            this.f4552Ri = false;
        }
    }
}
