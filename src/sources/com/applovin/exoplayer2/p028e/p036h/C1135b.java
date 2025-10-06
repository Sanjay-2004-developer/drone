package com.applovin.exoplayer2.p028e.p036h;

import com.applovin.exoplayer2.p028e.C1183m;
import com.applovin.exoplayer2.p028e.C1184n;
import com.applovin.exoplayer2.p028e.C1185o;
import com.applovin.exoplayer2.p028e.C1186p;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.p036h.AbstractC1141h;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.h.b */
/* loaded from: classes.dex */
final class C1135b extends AbstractC1141h {

    /* renamed from: BD */
    private C1186p f3246BD;

    /* renamed from: BE */
    private a f3247BE;

    C1135b() {
    }

    /* renamed from: F */
    public static boolean m4233F(C1417y c1417y) {
        return c1417y.m6093pj() >= 5 && c1417y.m6098po() == 127 && c1417y.m6105pv() == 1179402563;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: e */
    protected void mo4237e(boolean z) {
        super.mo4237e(z);
        if (z) {
            this.f3246BD = null;
            this.f3247BE = null;
        }
    }

    /* renamed from: A */
    private static boolean m4232A(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: G */
    protected long mo4235G(C1417y c1417y) {
        if (m4232A(c1417y.m6079hO())) {
            return m4234H(c1417y);
        }
        return -1L;
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: a */
    protected boolean mo4236a(C1417y c1417y, long j2, AbstractC1141h.a aVar) {
        byte[] m6079hO = c1417y.m6079hO();
        C1186p c1186p = this.f3246BD;
        if (c1186p == null) {
            C1186p c1186p2 = new C1186p(m6079hO, 17);
            this.f3246BD = c1186p2;
            aVar.f3288dU = c1186p2.m4499a(Arrays.copyOfRange(m6079hO, 9, c1417y.m6094pk()), (C1212a) null);
            return true;
        }
        if ((m6079hO[0] & Byte.MAX_VALUE) == 3) {
            C1186p.a m4486b = C1184n.m4486b(c1417y);
            C1186p m4498a = c1186p.m4498a(m4486b);
            this.f3246BD = m4498a;
            this.f3247BE = new a(m4498a, m4486b);
            return true;
        }
        if (!m4232A(m6079hO)) {
            return true;
        }
        a aVar2 = this.f3247BE;
        if (aVar2 != null) {
            aVar2.m4238aD(j2);
            aVar.f3287BZ = this.f3247BE;
        }
        C1383a.checkNotNull(aVar.f3288dU);
        return false;
    }

    /* renamed from: H */
    private int m4234H(C1417y c1417y) {
        int i2 = (c1417y.m6079hO()[2] & 255) >> 4;
        if (i2 == 6 || i2 == 7) {
            c1417y.m6078fz(4);
            c1417y.m6092pK();
        }
        int m4473a = C1183m.m4473a(c1417y, i2);
        c1417y.m6077fx(0);
        return m4473a;
    }

    /* renamed from: com.applovin.exoplayer2.e.h.b$a */
    private static final class a implements InterfaceC1139f {

        /* renamed from: BD */
        private C1186p f3248BD;

        /* renamed from: uJ */
        private C1186p.a f3251uJ;

        /* renamed from: uA */
        private long f3250uA = -1;

        /* renamed from: BF */
        private long f3249BF = -1;

        public a(C1186p c1186p, C1186p.a aVar) {
            this.f3248BD = c1186p;
            this.f3251uJ = aVar;
        }

        /* renamed from: aD */
        public void m4238aD(long j2) {
            this.f3250uA = j2;
        }

        @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
        /* renamed from: N */
        public long mo4227N(InterfaceC1143i interfaceC1143i) {
            long j2 = this.f3249BF;
            if (j2 < 0) {
                return -1L;
            }
            long j3 = -(j2 + 2);
            this.f3249BF = -1L;
            return j3;
        }

        @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
        /* renamed from: aC */
        public void mo4229aC(long j2) {
            long[] jArr = this.f3251uJ.f3721uK;
            this.f3249BF = jArr[C1392ai.m5853a(jArr, j2, true, true)];
        }

        @Override // com.applovin.exoplayer2.p028e.p036h.InterfaceC1139f
        /* renamed from: iX */
        public InterfaceC1192v mo4231iX() {
            C1383a.checkState(this.f3250uA != -1);
            return new C1185o(this.f3248BD, this.f3250uA);
        }
    }
}
