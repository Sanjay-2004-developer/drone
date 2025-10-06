package com.applovin.exoplayer2.p028e.p037i;

import android.net.Uri;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.p028e.C1097d;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.i.e */
/* loaded from: classes.dex */
public final class C1154e implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3386vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.i.e$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4336ih;
            m4336ih = C1154e.m4336ih();
            return m4336ih;
        }
    };

    /* renamed from: CA */
    private final C1155f f3387CA;

    /* renamed from: CB */
    private final C1417y f3388CB;

    /* renamed from: CC */
    private final C1416x f3389CC;

    /* renamed from: CD */
    private long f3390CD;

    /* renamed from: CE */
    private long f3391CE;

    /* renamed from: CF */
    private int f3392CF;

    /* renamed from: CG */
    private boolean f3393CG;

    /* renamed from: Cq */
    private boolean f3394Cq;

    /* renamed from: jF */
    private final int f3395jF;

    /* renamed from: uO */
    private final C1417y f3396uO;

    /* renamed from: vB */
    private boolean f3397vB;

    /* renamed from: vG */
    private InterfaceC1176j f3398vG;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4336ih() {
        return new InterfaceC1133h[]{new C1154e()};
    }

    public C1154e() {
        this(0);
    }

    public C1154e(int i2) {
        this.f3395jF = (i2 & 2) != 0 ? i2 | 1 : i2;
        this.f3387CA = new C1155f(true);
        this.f3388CB = new C1417y(2048);
        this.f3392CF = -1;
        this.f3391CE = -1L;
        C1417y c1417y = new C1417y(10);
        this.f3396uO = c1417y;
        this.f3389CC = new C1416x(c1417y.m6079hO());
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        int m4331W = m4331W(interfaceC1143i);
        int i2 = m4331W;
        int i3 = 0;
        int i4 = 0;
        do {
            interfaceC1143i.mo3951c(this.f3396uO.m6079hO(), 0, 2);
            this.f3396uO.m6077fx(0);
            if (C1155f.m4344cu(this.f3396uO.m6099pp())) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                interfaceC1143i.mo3951c(this.f3396uO.m6079hO(), 0, 4);
                this.f3389CC.m6056fx(14);
                int m6054bQ = this.f3389CC.m6054bQ(13);
                if (m6054bQ <= 6) {
                    i2++;
                    interfaceC1143i.mo3953ic();
                    interfaceC1143i.mo3950bI(i2);
                } else {
                    interfaceC1143i.mo3950bI(m6054bQ - 6);
                    i4 += m6054bQ;
                }
            } else {
                i2++;
                interfaceC1143i.mo3953ic();
                interfaceC1143i.mo3950bI(i2);
            }
            i3 = 0;
            i4 = 0;
        } while (i2 - m4331W < 8192);
        return false;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3398vG = interfaceC1176j;
        this.f3387CA.mo4323a(interfaceC1176j, new InterfaceC1148ad.d(0, 1));
        interfaceC1176j.mo3930ig();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f3394Cq = false;
        this.f3387CA.mo4325jb();
        this.f3390CD = j3;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        C1383a.m5792N(this.f3398vG);
        long mo3927if = interfaceC1143i.mo3927if();
        int i2 = this.f3395jF;
        if (((i2 & 2) == 0 && ((i2 & 1) == 0 || mo3927if == -1)) ? false : true) {
            m4332X(interfaceC1143i);
        }
        int read = interfaceC1143i.read(this.f3388CB.m6079hO(), 0, 2048);
        boolean z = read == -1;
        m4334c(mo3927if, z);
        if (z) {
            return -1;
        }
        this.f3388CB.m6077fx(0);
        this.f3388CB.m6074fA(read);
        if (!this.f3394Cq) {
            this.f3387CA.mo4324e(this.f3390CD, 4);
            this.f3394Cq = true;
        }
        this.f3387CA.mo4322K(this.f3388CB);
        return 0;
    }

    /* renamed from: W */
    private int m4331W(InterfaceC1143i interfaceC1143i) throws IOException {
        int i2 = 0;
        while (true) {
            interfaceC1143i.mo3951c(this.f3396uO.m6079hO(), 0, 10);
            this.f3396uO.m6077fx(0);
            if (this.f3396uO.m6103pt() != 4801587) {
                break;
            }
            this.f3396uO.m6078fz(3);
            int m6084pC = this.f3396uO.m6084pC();
            i2 += m6084pC + 10;
            interfaceC1143i.mo3950bI(m6084pC);
        }
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3950bI(i2);
        if (this.f3391CE == -1) {
            this.f3391CE = i2;
        }
        return i2;
    }

    /* renamed from: c */
    private void m4334c(long j2, boolean z) {
        if (this.f3397vB) {
            return;
        }
        boolean z2 = (this.f3395jF & 1) != 0 && this.f3392CF > 0;
        if (z2 && this.f3387CA.m4354je() == C7963C.TIME_UNSET && !z) {
            return;
        }
        if (z2 && this.f3387CA.m4354je() != C7963C.TIME_UNSET) {
            this.f3398vG.mo3929a(m4333b(j2, (this.f3395jF & 2) != 0));
        } else {
            this.f3398vG.mo3929a(new InterfaceC1192v.b(C7963C.TIME_UNSET));
        }
        this.f3397vB = true;
    }

    /* renamed from: X */
    private void m4332X(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f3393CG) {
            return;
        }
        this.f3392CF = -1;
        interfaceC1143i.mo3953ic();
        long j2 = 0;
        if (interfaceC1143i.mo3926ie() == 0) {
            m4331W(interfaceC1143i);
        }
        int i2 = 0;
        int i3 = 0;
        while (interfaceC1143i.mo3947b(this.f3396uO.m6079hO(), 0, 2, true)) {
            try {
                this.f3396uO.m6077fx(0);
                if (!C1155f.m4344cu(this.f3396uO.m6099pp())) {
                    break;
                }
                if (!interfaceC1143i.mo3947b(this.f3396uO.m6079hO(), 0, 4, true)) {
                    break;
                }
                this.f3389CC.m6056fx(14);
                int m6054bQ = this.f3389CC.m6054bQ(13);
                if (m6054bQ <= 6) {
                    this.f3393CG = true;
                    throw C0891ai.m2645c("Malformed ADTS stream", null);
                }
                j2 += m6054bQ;
                i3++;
                if (i3 != 1000 && interfaceC1143i.mo3954j(m6054bQ - 6, true)) {
                }
                break;
            } catch (EOFException unused) {
            }
        }
        i2 = i3;
        interfaceC1143i.mo3953ic();
        if (i2 > 0) {
            this.f3392CF = (int) (j2 / i2);
        } else {
            this.f3392CF = -1;
        }
        this.f3393CG = true;
    }

    /* renamed from: b */
    private InterfaceC1192v m4333b(long j2, boolean z) {
        return new C1097d(j2, this.f3391CE, m4335d(this.f3392CF, this.f3387CA.m4354je()), this.f3392CF, z);
    }

    /* renamed from: d */
    private static int m4335d(int i2, long j2) {
        return (int) (((i2 * 8) * 1000000) / j2);
    }
}
