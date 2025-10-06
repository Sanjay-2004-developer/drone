package com.applovin.exoplayer2.p028e.p036h;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.h.h */
/* loaded from: classes.dex */
abstract class AbstractC1141h {

    /* renamed from: BZ */
    private InterfaceC1139f f3275BZ;

    /* renamed from: Bs */
    private long f3276Bs;

    /* renamed from: Bx */
    private long f3277Bx;

    /* renamed from: Ca */
    private long f3278Ca;

    /* renamed from: Cc */
    private long f3280Cc;

    /* renamed from: Cd */
    private boolean f3281Cd;

    /* renamed from: Ce */
    private boolean f3282Ce;

    /* renamed from: Z */
    private int f3283Z;

    /* renamed from: dM */
    private int f3284dM;

    /* renamed from: vG */
    private InterfaceC1176j f3285vG;

    /* renamed from: vH */
    private InterfaceC1194x f3286vH;

    /* renamed from: BY */
    private final C1137d f3274BY = new C1137d();

    /* renamed from: Cb */
    private a f3279Cb = new a();

    /* renamed from: G */
    protected abstract long mo4235G(C1417y c1417y);

    /* renamed from: a */
    protected abstract boolean mo4236a(C1417y c1417y, long j2, a aVar) throws IOException;

    /* renamed from: com.applovin.exoplayer2.e.h.h$a */
    static class a {

        /* renamed from: BZ */
        InterfaceC1139f f3287BZ;

        /* renamed from: dU */
        C1468v f3288dU;

        a() {
        }
    }

    /* renamed from: a */
    void m4258a(InterfaceC1176j interfaceC1176j, InterfaceC1194x interfaceC1194x) {
        this.f3285vG = interfaceC1176j;
        this.f3286vH = interfaceC1194x;
        mo4237e(true);
    }

    /* renamed from: e */
    protected void mo4237e(boolean z) {
        if (z) {
            this.f3279Cb = new a();
            this.f3276Bs = 0L;
            this.f3283Z = 0;
        } else {
            this.f3283Z = 1;
        }
        this.f3277Bx = -1L;
        this.f3278Ca = 0L;
    }

    /* renamed from: o */
    final void m4263o(long j2, long j3) {
        this.f3274BY.m4244Y();
        if (j2 == 0) {
            mo4237e(!this.f3281Cd);
        } else if (this.f3283Z != 0) {
            this.f3277Bx = m4260aF(j3);
            ((InterfaceC1139f) C1392ai.m5848R(this.f3275BZ)).mo4229aC(this.f3277Bx);
            this.f3283Z = 2;
        }
    }

    /* renamed from: b */
    final int m4262b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        m4257io();
        int i2 = this.f3283Z;
        if (i2 == 0) {
            return m4255V(interfaceC1143i);
        }
        if (i2 == 1) {
            interfaceC1143i.mo3949bH((int) this.f3276Bs);
            this.f3283Z = 2;
            return 0;
        }
        if (i2 == 2) {
            C1392ai.m5848R(this.f3275BZ);
            return m4256i(interfaceC1143i, c1191u);
        }
        if (i2 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    /* renamed from: io */
    private void m4257io() {
        C1383a.m5792N(this.f3286vH);
        C1392ai.m5848R(this.f3285vG);
    }

    /* renamed from: U */
    private boolean m4254U(InterfaceC1143i interfaceC1143i) throws IOException {
        while (this.f3274BY.m4243S(interfaceC1143i)) {
            this.f3280Cc = interfaceC1143i.mo3926ie() - this.f3276Bs;
            if (!mo4236a(this.f3274BY.m4246iZ(), this.f3276Bs, this.f3279Cb)) {
                return true;
            }
            this.f3276Bs = interfaceC1143i.mo3926ie();
        }
        this.f3283Z = 3;
        return false;
    }

    /* renamed from: V */
    private int m4255V(InterfaceC1143i interfaceC1143i) throws IOException {
        if (!m4254U(interfaceC1143i)) {
            return -1;
        }
        this.f3284dM = this.f3279Cb.f3288dU.f5521dM;
        if (!this.f3282Ce) {
            this.f3286vH.mo4061j(this.f3279Cb.f3288dU);
            this.f3282Ce = true;
        }
        if (this.f3279Cb.f3287BZ != null) {
            this.f3275BZ = this.f3279Cb.f3287BZ;
        } else if (interfaceC1143i.mo3927if() == -1) {
            this.f3275BZ = new b();
        } else {
            C1138e m4245iY = this.f3274BY.m4245iY();
            this.f3275BZ = new C1134a(this, this.f3276Bs, interfaceC1143i.mo3927if(), m4245iY.f3267BT + m4245iY.f3268BU, m4245iY.f3262BN, (m4245iY.f3270bs & 4) != 0);
        }
        this.f3283Z = 2;
        this.f3274BY.m4247ja();
        return 0;
    }

    /* renamed from: i */
    private int m4256i(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        long mo4227N = this.f3275BZ.mo4227N(interfaceC1143i);
        if (mo4227N >= 0) {
            c1191u.f3732uc = mo4227N;
            return 1;
        }
        if (mo4227N < -1) {
            mo4261aG(-(mo4227N + 2));
        }
        if (!this.f3281Cd) {
            this.f3285vG.mo3929a((InterfaceC1192v) C1383a.m5792N(this.f3275BZ.mo4231iX()));
            this.f3281Cd = true;
        }
        if (this.f3280Cc > 0 || this.f3274BY.m4243S(interfaceC1143i)) {
            this.f3280Cc = 0L;
            C1417y m4246iZ = this.f3274BY.m4246iZ();
            long mo4235G = mo4235G(m4246iZ);
            if (mo4235G >= 0) {
                long j2 = this.f3278Ca;
                if (j2 + mo4235G >= this.f3277Bx) {
                    long m4259aE = m4259aE(j2);
                    this.f3286vH.mo4060c(m4246iZ, m4246iZ.m6094pk());
                    this.f3286vH.mo4058a(m4259aE, 1, m4246iZ.m6094pk(), 0, null);
                    this.f3277Bx = -1L;
                }
            }
            this.f3278Ca += mo4235G;
            return 0;
        }
        this.f3283Z = 3;
        return -1;
    }

    /* renamed from: aE */
    protected long m4259aE(long j2) {
        return (j2 * 1000000) / this.f3284dM;
    }

    /* renamed from: aF */
    protected long m4260aF(long j2) {
        return (this.f3284dM * j2) / 1000000;
    }

    /* renamed from: aG */
    protected void mo4261aG(long j2) {
        this.f3278Ca = j2;
    }

    /* renamed from: com.applovin.exoplayer2.e.h.h$b */
    private static final class b implements InterfaceC1139f {
        @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
        /* renamed from: N */
        public long mo4227N(InterfaceC1143i interfaceC1143i) {
            return -1L;
        }

        @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
        /* renamed from: aC */
        public void mo4229aC(long j2) {
        }

        private b() {
        }

        @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
        /* renamed from: iX */
        public InterfaceC1192v mo4231iX() {
            return new InterfaceC1192v.b(C7963C.TIME_UNSET);
        }
    }
}
