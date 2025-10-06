package com.applovin.exoplayer2.p028e.p030b;

import android.net.Uri;
import com.applovin.exoplayer2.p028e.C1183m;
import com.applovin.exoplayer2.p028e.C1184n;
import com.applovin.exoplayer2.p028e.C1185o;
import com.applovin.exoplayer2.p028e.C1186p;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.b.b */
/* loaded from: classes.dex */
public final class C1090b implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f2782vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.b.b$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m3880ih;
            m3880ih = C1090b.m3880ih();
            return m3880ih;
        }
    };

    /* renamed from: Z */
    private int f2783Z;

    /* renamed from: uD */
    private int f2784uD;

    /* renamed from: uz */
    private C1186p f2785uz;

    /* renamed from: vG */
    private InterfaceC1176j f2786vG;

    /* renamed from: vH */
    private InterfaceC1194x f2787vH;

    /* renamed from: vK */
    private int f2788vK;

    /* renamed from: vL */
    private final C1183m.a f2789vL;

    /* renamed from: vM */
    private final byte[] f2790vM;

    /* renamed from: vN */
    private final C1417y f2791vN;

    /* renamed from: vO */
    private final boolean f2792vO;

    /* renamed from: vP */
    private C1212a f2793vP;

    /* renamed from: vQ */
    private C1089a f2794vQ;

    /* renamed from: vR */
    private int f2795vR;

    /* renamed from: vS */
    private long f2796vS;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m3880ih() {
        return new InterfaceC1133h[]{new C1090b()};
    }

    public C1090b() {
        this(0);
    }

    public C1090b(int i2) {
        this.f2790vM = new byte[42];
        this.f2791vN = new C1417y(new byte[32768], 0);
        this.f2792vO = (i2 & 1) != 0;
        this.f2789vL = new C1183m.a();
        this.f2783Z = 0;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        C1184n.m4483a(interfaceC1143i, false);
        return C1184n.m4488b(interfaceC1143i);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f2786vG = interfaceC1176j;
        this.f2787vH = interfaceC1176j.mo3931y(0, 1);
        interfaceC1176j.mo3930ig();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        int i2 = this.f2783Z;
        if (i2 == 0) {
            m3882j(interfaceC1143i);
            return 0;
        }
        if (i2 == 1) {
            m3883k(interfaceC1143i);
            return 0;
        }
        if (i2 == 2) {
            m3879c(interfaceC1143i);
            return 0;
        }
        if (i2 == 3) {
            m3884l(interfaceC1143i);
            return 0;
        }
        if (i2 == 4) {
            m3885m(interfaceC1143i);
            return 0;
        }
        if (i2 == 5) {
            return m3878c(interfaceC1143i, c1191u);
        }
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        if (j2 == 0) {
            this.f2783Z = 0;
        } else {
            C1089a c1089a = this.f2794vQ;
            if (c1089a != null) {
                c1089a.m3817ag(j3);
            }
        }
        this.f2796vS = j3 != 0 ? -1L : 0L;
        this.f2795vR = 0;
        this.f2791vN.m6069U(0);
    }

    /* renamed from: j */
    private void m3882j(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f2793vP = C1184n.m4487b(interfaceC1143i, !this.f2792vO);
        this.f2783Z = 1;
    }

    /* renamed from: k */
    private void m3883k(InterfaceC1143i interfaceC1143i) throws IOException {
        byte[] bArr = this.f2790vM;
        interfaceC1143i.mo3951c(bArr, 0, bArr.length);
        interfaceC1143i.mo3953ic();
        this.f2783Z = 2;
    }

    /* renamed from: c */
    private void m3879c(InterfaceC1143i interfaceC1143i) throws IOException {
        C1184n.m4490c(interfaceC1143i);
        this.f2783Z = 3;
    }

    /* renamed from: l */
    private void m3884l(InterfaceC1143i interfaceC1143i) throws IOException {
        C1184n.a aVar = new C1184n.a(this.f2785uz);
        boolean z = false;
        while (!z) {
            z = C1184n.m4484a(interfaceC1143i, aVar);
            this.f2785uz = (C1186p) C1392ai.m5848R(aVar.f3706uz);
        }
        C1383a.checkNotNull(this.f2785uz);
        this.f2784uD = Math.max(this.f2785uz.f3714uD, 6);
        ((InterfaceC1194x) C1392ai.m5848R(this.f2787vH)).mo4061j(this.f2785uz.m4499a(this.f2790vM, this.f2793vP));
        this.f2783Z = 4;
    }

    /* renamed from: m */
    private void m3885m(InterfaceC1143i interfaceC1143i) throws IOException {
        this.f2788vK = C1184n.m4491d(interfaceC1143i);
        ((InterfaceC1176j) C1392ai.m5848R(this.f2786vG)).mo3929a(m3886r(interfaceC1143i.mo3926ie(), interfaceC1143i.mo3927if()));
        this.f2783Z = 5;
    }

    /* renamed from: c */
    private int m3878c(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        boolean z;
        C1383a.checkNotNull(this.f2787vH);
        C1383a.checkNotNull(this.f2785uz);
        C1089a c1089a = this.f2794vQ;
        if (c1089a != null && c1089a.m3821hT()) {
            return this.f2794vQ.m3814a(interfaceC1143i, c1191u);
        }
        if (this.f2796vS == -1) {
            this.f2796vS = C1183m.m4474a(interfaceC1143i, this.f2785uz);
            return 0;
        }
        int m6094pk = this.f2791vN.m6094pk();
        if (m6094pk < 32768) {
            int read = interfaceC1143i.read(this.f2791vN.m6079hO(), m6094pk, 32768 - m6094pk);
            z = read == -1;
            if (!z) {
                this.f2791vN.m6074fA(m6094pk + read);
            } else if (this.f2791vN.m6093pj() == 0) {
                m3881ip();
                return -1;
            }
        } else {
            z = false;
        }
        int m6080il = this.f2791vN.m6080il();
        int i2 = this.f2795vR;
        int i3 = this.f2784uD;
        if (i2 < i3) {
            C1417y c1417y = this.f2791vN;
            c1417y.m6078fz(Math.min(i3 - i2, c1417y.m6093pj()));
        }
        long m3877a = m3877a(this.f2791vN, z);
        int m6080il2 = this.f2791vN.m6080il() - m6080il;
        this.f2791vN.m6077fx(m6080il);
        this.f2787vH.mo4060c(this.f2791vN, m6080il2);
        this.f2795vR += m6080il2;
        if (m3877a != -1) {
            m3881ip();
            this.f2795vR = 0;
            this.f2796vS = m3877a;
        }
        if (this.f2791vN.m6093pj() < 16) {
            int m6093pj = this.f2791vN.m6093pj();
            System.arraycopy(this.f2791vN.m6079hO(), this.f2791vN.m6080il(), this.f2791vN.m6079hO(), 0, m6093pj);
            this.f2791vN.m6077fx(0);
            this.f2791vN.m6074fA(m6093pj);
        }
        return 0;
    }

    /* renamed from: r */
    private InterfaceC1192v m3886r(long j2, long j3) {
        C1383a.checkNotNull(this.f2785uz);
        if (this.f2785uz.f3720uJ != null) {
            return new C1185o(this.f2785uz, j2);
        }
        if (j3 != -1 && this.f2785uz.f3719uI > 0) {
            C1089a c1089a = new C1089a(this.f2785uz, this.f2788vK, j2, j3);
            this.f2794vQ = c1089a;
            return c1089a.m3820hS();
        }
        return new InterfaceC1192v.b(this.f2785uz.m4502dd());
    }

    /* renamed from: a */
    private long m3877a(C1417y c1417y, boolean z) {
        boolean z2;
        C1383a.checkNotNull(this.f2785uz);
        int m6080il = c1417y.m6080il();
        while (m6080il <= c1417y.m6094pk() - 16) {
            c1417y.m6077fx(m6080il);
            if (C1183m.m4478a(c1417y, this.f2785uz, this.f2788vK, this.f2789vL)) {
                c1417y.m6077fx(m6080il);
                return this.f2789vL.f3705uy;
            }
            m6080il++;
        }
        if (z) {
            while (m6080il <= c1417y.m6094pk() - this.f2784uD) {
                c1417y.m6077fx(m6080il);
                try {
                    z2 = C1183m.m4478a(c1417y, this.f2785uz, this.f2788vK, this.f2789vL);
                } catch (IndexOutOfBoundsException unused) {
                    z2 = false;
                }
                if (c1417y.m6080il() <= c1417y.m6094pk() ? z2 : false) {
                    c1417y.m6077fx(m6080il);
                    return this.f2789vL.f3705uy;
                }
                m6080il++;
            }
            c1417y.m6077fx(c1417y.m6094pk());
            return -1L;
        }
        c1417y.m6077fx(m6080il);
        return -1L;
    }

    /* renamed from: ip */
    private void m3881ip() {
        ((InterfaceC1194x) C1392ai.m5848R(this.f2787vH)).mo4058a((this.f2796vS * 1000000) / ((C1186p) C1392ai.m5848R(this.f2785uz)).f3709dM, 1, this.f2795vR, 0, null);
    }
}
