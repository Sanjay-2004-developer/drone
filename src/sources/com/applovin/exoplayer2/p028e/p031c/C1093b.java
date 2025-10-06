package com.applovin.exoplayer2.p028e.p031c;

import android.net.Uri;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.e.c.b */
/* loaded from: classes.dex */
public final class C1093b implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f2807vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.c.b$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m3890ih;
            m3890ih = C1093b.m3890ih();
            return m3890ih;
        }
    };

    /* renamed from: vG */
    private InterfaceC1176j f2810vG;

    /* renamed from: wa */
    private boolean f2815wa;

    /* renamed from: wb */
    private long f2816wb;

    /* renamed from: wc */
    private int f2817wc;

    /* renamed from: wd */
    private int f2818wd;

    /* renamed from: we */
    private int f2819we;

    /* renamed from: wf */
    private long f2820wf;

    /* renamed from: wg */
    private boolean f2821wg;

    /* renamed from: wh */
    private C1092a f2822wh;

    /* renamed from: wi */
    private C1096e f2823wi;

    /* renamed from: uO */
    private final C1417y f2809uO = new C1417y(4);

    /* renamed from: vW */
    private final C1417y f2811vW = new C1417y(9);

    /* renamed from: vX */
    private final C1417y f2812vX = new C1417y(11);

    /* renamed from: vY */
    private final C1417y f2813vY = new C1417y();

    /* renamed from: vZ */
    private final C1094c f2814vZ = new C1094c();

    /* renamed from: Z */
    private int f2808Z = 1;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m3890ih() {
        return new InterfaceC1133h[]{new C1093b()};
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        interfaceC1143i.mo3951c(this.f2809uO.m6079hO(), 0, 3);
        this.f2809uO.m6077fx(0);
        if (this.f2809uO.m6103pt() != 4607062) {
            return false;
        }
        interfaceC1143i.mo3951c(this.f2809uO.m6079hO(), 0, 2);
        this.f2809uO.m6077fx(0);
        if ((this.f2809uO.m6099pp() & 250) != 0) {
            return false;
        }
        interfaceC1143i.mo3951c(this.f2809uO.m6079hO(), 0, 4);
        this.f2809uO.m6077fx(0);
        int m6107px = this.f2809uO.m6107px();
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3950bI(m6107px);
        interfaceC1143i.mo3951c(this.f2809uO.m6079hO(), 0, 4);
        this.f2809uO.m6077fx(0);
        return this.f2809uO.m6107px() == 0;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f2810vG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        if (j2 == 0) {
            this.f2808Z = 1;
            this.f2815wa = false;
        } else {
            this.f2808Z = 3;
        }
        this.f2817wc = 0;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        C1383a.m5792N(this.f2810vG);
        while (true) {
            int i2 = this.f2808Z;
            if (i2 != 1) {
                if (i2 == 2) {
                    m3894o(interfaceC1143i);
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (m3896q(interfaceC1143i)) {
                            return 0;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (!m3895p(interfaceC1143i)) {
                    return -1;
                }
            } else if (!m3893n(interfaceC1143i)) {
                return -1;
            }
        }
    }

    /* renamed from: n */
    private boolean m3893n(InterfaceC1143i interfaceC1143i) throws IOException {
        if (!interfaceC1143i.mo3945a(this.f2811vW.m6079hO(), 0, 9, true)) {
            return false;
        }
        this.f2811vW.m6077fx(0);
        this.f2811vW.m6078fz(4);
        int m6098po = this.f2811vW.m6098po();
        boolean z = (m6098po & 4) != 0;
        boolean z2 = (m6098po & 1) != 0;
        if (z && this.f2822wh == null) {
            this.f2822wh = new C1092a(this.f2810vG.mo3931y(8, 1));
        }
        if (z2 && this.f2823wi == null) {
            this.f2823wi = new C1096e(this.f2810vG.mo3931y(9, 2));
        }
        this.f2810vG.mo3930ig();
        this.f2817wc = (this.f2811vW.m6107px() - 9) + 4;
        this.f2808Z = 2;
        return true;
    }

    /* renamed from: o */
    private void m3894o(InterfaceC1143i interfaceC1143i) throws IOException {
        interfaceC1143i.mo3949bH(this.f2817wc);
        this.f2817wc = 0;
        this.f2808Z = 3;
    }

    /* renamed from: p */
    private boolean m3895p(InterfaceC1143i interfaceC1143i) throws IOException {
        if (!interfaceC1143i.mo3945a(this.f2812vX.m6079hO(), 0, 11, true)) {
            return false;
        }
        this.f2812vX.m6077fx(0);
        this.f2818wd = this.f2812vX.m6098po();
        this.f2819we = this.f2812vX.m6103pt();
        this.f2820wf = this.f2812vX.m6103pt();
        this.f2820wf = ((this.f2812vX.m6098po() << 24) | this.f2820wf) * 1000;
        this.f2812vX.m6078fz(3);
        this.f2808Z = 4;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008b  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m3896q(com.applovin.exoplayer2.p028e.InterfaceC1143i r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.m3892ir()
            int r2 = r9.f2818wd
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            com.applovin.exoplayer2.e.c.a r3 = r9.f2822wh
            if (r3 == 0) goto L23
            r9.m3891iq()
            com.applovin.exoplayer2.e.c.a r2 = r9.f2822wh
            com.applovin.exoplayer2.l.y r10 = r9.m3897r(r10)
            boolean r10 = r2.m3910b(r10, r0)
        L21:
            r0 = 1
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            com.applovin.exoplayer2.e.c.e r3 = r9.f2823wi
            if (r3 == 0) goto L39
            r9.m3891iq()
            com.applovin.exoplayer2.e.c.e r2 = r9.f2823wi
            com.applovin.exoplayer2.l.y r10 = r9.m3897r(r10)
            boolean r10 = r2.m3910b(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f2821wg
            if (r2 != 0) goto L6e
            com.applovin.exoplayer2.e.c.c r2 = r9.f2814vZ
            com.applovin.exoplayer2.l.y r10 = r9.m3897r(r10)
            boolean r10 = r2.m3910b(r10, r0)
            com.applovin.exoplayer2.e.c.c r0 = r9.f2814vZ
            long r0 = r0.m3907dd()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            com.applovin.exoplayer2.e.j r2 = r9.f2810vG
            com.applovin.exoplayer2.e.t r3 = new com.applovin.exoplayer2.e.t
            com.applovin.exoplayer2.e.c.c r7 = r9.f2814vZ
            long[] r7 = r7.m3909it()
            com.applovin.exoplayer2.e.c.c r8 = r9.f2814vZ
            long[] r8 = r8.m3908is()
            r3.<init>(r7, r8, r0)
            r2.mo3929a(r3)
            r9.f2821wg = r6
            goto L21
        L6e:
            int r0 = r9.f2819we
            r10.mo3949bH(r0)
            r10 = 0
            r0 = 0
        L75:
            boolean r1 = r9.f2815wa
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f2815wa = r6
            com.applovin.exoplayer2.e.c.c r10 = r9.f2814vZ
            long r1 = r10.m3907dd()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f2820wf
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f2816wb = r1
        L8f:
            r10 = 4
            r9.f2817wc = r10
            r10 = 2
            r9.f2808Z = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p031c.C1093b.m3896q(com.applovin.exoplayer2.e.i):boolean");
    }

    /* renamed from: r */
    private C1417y m3897r(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f2819we > this.f2813vY.m6095pl()) {
            C1417y c1417y = this.f2813vY;
            c1417y.m6081l(new byte[Math.max(c1417y.m6095pl() * 2, this.f2819we)], 0);
        } else {
            this.f2813vY.m6077fx(0);
        }
        this.f2813vY.m6074fA(this.f2819we);
        interfaceC1143i.mo3944a(this.f2813vY.m6079hO(), 0, this.f2819we);
        return this.f2813vY;
    }

    /* renamed from: iq */
    private void m3891iq() {
        if (this.f2821wg) {
            return;
        }
        this.f2810vG.mo3929a(new InterfaceC1192v.b(C7963C.TIME_UNSET));
        this.f2821wg = true;
    }

    /* renamed from: ir */
    private long m3892ir() {
        if (this.f2815wa) {
            return this.f2816wb + this.f2820wf;
        }
        if (this.f2814vZ.m3907dd() == C7963C.TIME_UNSET) {
            return 0L;
        }
        return this.f2820wf;
    }
}
