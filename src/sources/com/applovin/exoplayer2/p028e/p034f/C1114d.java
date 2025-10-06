package com.applovin.exoplayer2.p028e.p034f;

import android.net.Uri;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0927r;
import com.applovin.exoplayer2.p028e.C1118g;
import com.applovin.exoplayer2.p028e.C1188r;
import com.applovin.exoplayer2.p028e.C1189s;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p034f.InterfaceC1115e;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p045e.C1233g;
import com.applovin.exoplayer2.p040g.p045e.C1236j;
import com.applovin.exoplayer2.p040g.p045e.C1238l;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.f.d */
/* loaded from: classes.dex */
public final class C1114d implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3024vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.f.d$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4050ih;
            m4050ih = C1114d.m4050ih();
            return m4050ih;
        }
    };

    /* renamed from: yT */
    private static final C1233g.a f3025yT = new C1233g.a() { // from class: com.applovin.exoplayer2.e.f.d$$ExternalSyntheticLambda1
        @Override // com.applovin.exoplayer2.p040g.p045e.C1233g.a
        public final boolean evaluate(int i2, int i3, int i4, int i5, int i6) {
            boolean m4042a;
            m4042a = C1114d.m4042a(i2, i3, i4, i5, i6);
            return m4042a;
        }
    };

    /* renamed from: dx */
    private C1212a f3026dx;

    /* renamed from: jF */
    private final int f3027jF;

    /* renamed from: tL */
    private long f3028tL;

    /* renamed from: uO */
    private final C1417y f3029uO;

    /* renamed from: vC */
    private long f3030vC;

    /* renamed from: vG */
    private InterfaceC1176j f3031vG;

    /* renamed from: yU */
    private final long f3032yU;

    /* renamed from: yV */
    private final C0927r.a f3033yV;

    /* renamed from: yW */
    private final C1188r f3034yW;

    /* renamed from: yX */
    private final C1189s f3035yX;

    /* renamed from: yY */
    private final InterfaceC1194x f3036yY;

    /* renamed from: yZ */
    private InterfaceC1194x f3037yZ;

    /* renamed from: za */
    private InterfaceC1194x f3038za;

    /* renamed from: zb */
    private int f3039zb;

    /* renamed from: zc */
    private long f3040zc;

    /* renamed from: zd */
    private long f3041zd;

    /* renamed from: ze */
    private int f3042ze;

    /* renamed from: zf */
    private InterfaceC1115e f3043zf;

    /* renamed from: zg */
    private boolean f3044zg;

    /* renamed from: zh */
    private boolean f3045zh;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m4042a(int i2, int i3, int i4, int i5, int i6) {
        return (i3 == 67 && i4 == 79 && i5 == 77 && (i6 == 77 || i2 == 2)) || (i3 == 77 && i4 == 76 && i5 == 76 && (i6 == 84 || i2 == 2));
    }

    /* renamed from: f */
    private static boolean m4048f(int i2, long j2) {
        return ((long) (i2 & (-128000))) == (j2 & (-128000));
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4050ih() {
        return new InterfaceC1133h[]{new C1114d()};
    }

    public C1114d() {
        this(0);
    }

    public C1114d(int i2) {
        this(i2, C7963C.TIME_UNSET);
    }

    public C1114d(int i2, long j2) {
        this.f3027jF = (i2 & 2) != 0 ? i2 | 1 : i2;
        this.f3032yU = j2;
        this.f3029uO = new C1417y(10);
        this.f3033yV = new C0927r.a();
        this.f3034yW = new C1188r();
        this.f3040zc = C7963C.TIME_UNSET;
        this.f3035yX = new C1189s();
        C1118g c1118g = new C1118g();
        this.f3036yY = c1118g;
        this.f3038za = c1118g;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        return m4044c(interfaceC1143i, true);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3031vG = interfaceC1176j;
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(0, 1);
        this.f3037yZ = mo3931y;
        this.f3038za = mo3931y;
        this.f3031vG.mo3930ig();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        this.f3039zb = 0;
        this.f3040zc = C7963C.TIME_UNSET;
        this.f3041zd = 0L;
        this.f3042ze = 0;
        this.f3028tL = j3;
        InterfaceC1115e interfaceC1115e = this.f3043zf;
        if (!(interfaceC1115e instanceof C1112b) || ((C1112b) interfaceC1115e).m4032ar(j3)) {
            return;
        }
        this.f3045zh = true;
        this.f3038za = this.f3036yY;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        m4051io();
        int m4037C = m4037C(interfaceC1143i);
        if (m4037C == -1 && (this.f3043zf instanceof C1112b)) {
            long m4043at = m4043at(this.f3041zd);
            if (this.f3043zf.mo3828dd() != m4043at) {
                ((C1112b) this.f3043zf).m4033as(m4043at);
                this.f3031vG.mo3929a(this.f3043zf);
            }
        }
        return m4037C;
    }

    /* renamed from: iG */
    public void m4052iG() {
        this.f3044zg = true;
    }

    /* renamed from: C */
    private int m4037C(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f3039zb == 0) {
            try {
                m4044c(interfaceC1143i, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f3043zf == null) {
            InterfaceC1115e m4039E = m4039E(interfaceC1143i);
            this.f3043zf = m4039E;
            this.f3031vG.mo3929a(m4039E);
            this.f3038za.mo4061j(new C1468v.a().m6711m(this.f3033yV.f2161eg).m6686I(4096).m6691N(this.f3033yV.f2164mI).m6692O(this.f3033yV.f2159dM).m6694Q(this.f3034yW.f3725dO).m6695R(this.f3034yW.f3726dP).m6701b((this.f3027jF & 8) != 0 ? null : this.f3026dx).m6702bT());
            this.f3030vC = interfaceC1143i.mo3926ie();
        } else if (this.f3030vC != 0) {
            long mo3926ie = interfaceC1143i.mo3926ie();
            long j2 = this.f3030vC;
            if (mo3926ie < j2) {
                interfaceC1143i.mo3949bH((int) (j2 - mo3926ie));
            }
        }
        return m4049g(interfaceC1143i);
    }

    /* renamed from: g */
    private int m4049g(InterfaceC1143i interfaceC1143i) throws IOException {
        if (this.f3042ze == 0) {
            interfaceC1143i.mo3953ic();
            if (m4038D(interfaceC1143i)) {
                return -1;
            }
            this.f3029uO.m6077fx(0);
            int m6107px = this.f3029uO.m6107px();
            if (!m4048f(m6107px, this.f3039zb) || C0927r.m3137aG(m6107px) == -1) {
                interfaceC1143i.mo3949bH(1);
                this.f3039zb = 0;
                return 0;
            }
            this.f3033yV.m3150aK(m6107px);
            if (this.f3040zc == C7963C.TIME_UNSET) {
                this.f3040zc = this.f3043zf.mo4030aq(interfaceC1143i.mo3926ie());
                if (this.f3032yU != C7963C.TIME_UNSET) {
                    this.f3040zc += this.f3032yU - this.f3043zf.mo4030aq(0L);
                }
            }
            this.f3042ze = this.f3033yV.f2162jz;
            InterfaceC1115e interfaceC1115e = this.f3043zf;
            if (interfaceC1115e instanceof C1112b) {
                C1112b c1112b = (C1112b) interfaceC1115e;
                c1112b.m4034s(m4043at(this.f3041zd + this.f3033yV.f2165mJ), interfaceC1143i.mo3926ie() + this.f3033yV.f2162jz);
                if (this.f3045zh && c1112b.m4032ar(this.f3028tL)) {
                    this.f3045zh = false;
                    this.f3038za = this.f3037yZ;
                }
            }
        }
        int mo4056a = this.f3038za.mo4056a((InterfaceC1362g) interfaceC1143i, this.f3042ze, true);
        if (mo4056a == -1) {
            return -1;
        }
        int i2 = this.f3042ze - mo4056a;
        this.f3042ze = i2;
        if (i2 > 0) {
            return 0;
        }
        this.f3038za.mo4058a(m4043at(this.f3041zd), 1, this.f3033yV.f2162jz, 0, null);
        this.f3041zd += this.f3033yV.f2165mJ;
        this.f3042ze = 0;
        return 0;
    }

    /* renamed from: at */
    private long m4043at(long j2) {
        return this.f3040zc + ((j2 * 1000000) / this.f3033yV.f2159dM);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x009e, code lost:
    
        if (r13 == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a0, code lost:
    
        r12.mo3949bH(r2 + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a8, code lost:
    
        r11.f3039zb = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a5, code lost:
    
        r12.mo3953ic();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m4044c(com.applovin.exoplayer2.p028e.InterfaceC1143i r12, boolean r13) throws java.io.IOException {
        /*
            r11 = this;
            if (r13 == 0) goto L6
            r0 = 32768(0x8000, float:4.5918E-41)
            goto L8
        L6:
            r0 = 131072(0x20000, float:1.83671E-40)
        L8:
            r12.mo3953ic()
            long r1 = r12.mo3926ie()
            r3 = 0
            r5 = 0
            r6 = 1
            r7 = 0
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 != 0) goto L42
            int r1 = r11.f3027jF
            r1 = r1 & 8
            if (r1 != 0) goto L20
            r1 = 1
            goto L21
        L20:
            r1 = 0
        L21:
            if (r1 == 0) goto L25
            r1 = r5
            goto L27
        L25:
            com.applovin.exoplayer2.g.e.g$a r1 = com.applovin.exoplayer2.p028e.p034f.C1114d.f3025yT
        L27:
            com.applovin.exoplayer2.e.s r2 = r11.f3035yX
            com.applovin.exoplayer2.g.a r1 = r2.m4510a(r12, r1)
            r11.f3026dx = r1
            if (r1 == 0) goto L36
            com.applovin.exoplayer2.e.r r2 = r11.f3034yW
            r2.m4508e(r1)
        L36:
            long r1 = r12.mo3925id()
            int r2 = (int) r1
            if (r13 != 0) goto L40
            r12.mo3949bH(r2)
        L40:
            r1 = 0
            goto L44
        L42:
            r1 = 0
            r2 = 0
        L44:
            r3 = 0
            r4 = 0
        L46:
            boolean r8 = r11.m4038D(r12)
            if (r8 == 0) goto L55
            if (r3 <= 0) goto L4f
            goto L9e
        L4f:
            java.io.EOFException r12 = new java.io.EOFException
            r12.<init>()
            throw r12
        L55:
            com.applovin.exoplayer2.l.y r8 = r11.f3029uO
            r8.m6077fx(r7)
            com.applovin.exoplayer2.l.y r8 = r11.f3029uO
            int r8 = r8.m6107px()
            if (r1 == 0) goto L69
            long r9 = (long) r1
            boolean r9 = m4048f(r8, r9)
            if (r9 == 0) goto L70
        L69:
            int r9 = com.applovin.exoplayer2.p023b.C0927r.m3137aG(r8)
            r10 = -1
            if (r9 != r10) goto L90
        L70:
            int r1 = r4 + 1
            if (r4 != r0) goto L7e
            if (r13 == 0) goto L77
            return r7
        L77:
            java.lang.String r12 = "Searched too many bytes."
            com.applovin.exoplayer2.ai r12 = com.applovin.exoplayer2.C0891ai.m2645c(r12, r5)
            throw r12
        L7e:
            if (r13 == 0) goto L89
            r12.mo3953ic()
            int r3 = r2 + r1
            r12.mo3950bI(r3)
            goto L8c
        L89:
            r12.mo3949bH(r6)
        L8c:
            r4 = r1
            r1 = 0
            r3 = 0
            goto L46
        L90:
            int r3 = r3 + 1
            if (r3 != r6) goto L9b
            com.applovin.exoplayer2.b.r$a r1 = r11.f3033yV
            r1.m3150aK(r8)
            r1 = r8
            goto Lab
        L9b:
            r8 = 4
            if (r3 != r8) goto Lab
        L9e:
            if (r13 == 0) goto La5
            int r2 = r2 + r4
            r12.mo3949bH(r2)
            goto La8
        La5:
            r12.mo3953ic()
        La8:
            r11.f3039zb = r1
            return r6
        Lab:
            int r9 = r9 + (-4)
            r12.mo3950bI(r9)
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p034f.C1114d.m4044c(com.applovin.exoplayer2.e.i, boolean):boolean");
    }

    /* renamed from: D */
    private boolean m4038D(InterfaceC1143i interfaceC1143i) throws IOException {
        InterfaceC1115e interfaceC1115e = this.f3043zf;
        if (interfaceC1115e != null) {
            long mo4031iF = interfaceC1115e.mo4031iF();
            if (mo4031iF != -1 && interfaceC1143i.mo3925id() > mo4031iF - 4) {
                return true;
            }
        }
        try {
            return !interfaceC1143i.mo3947b(this.f3029uO.m6079hO(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* renamed from: E */
    private InterfaceC1115e m4039E(InterfaceC1143i interfaceC1143i) throws IOException {
        long m4047f;
        long j2;
        InterfaceC1115e m4040F = m4040F(interfaceC1143i);
        C1113c m4041a = m4041a(this.f3026dx, interfaceC1143i.mo3926ie());
        if (this.f3044zg) {
            return new InterfaceC1115e.a();
        }
        if ((this.f3027jF & 4) != 0) {
            if (m4041a != null) {
                m4047f = m4041a.mo3828dd();
                j2 = m4041a.mo4031iF();
            } else if (m4040F != null) {
                m4047f = m4040F.mo3828dd();
                j2 = m4040F.mo4031iF();
            } else {
                m4047f = m4047f(this.f3026dx);
                j2 = -1;
            }
            m4040F = new C1112b(m4047f, interfaceC1143i.mo3926ie(), j2);
        } else if (m4041a != null) {
            m4040F = m4041a;
        } else if (m4040F == null) {
            m4040F = null;
        }
        if (m4040F == null || !(m4040F.mo3829hU() || (this.f3027jF & 1) == 0)) {
            return m4045d(interfaceC1143i, (this.f3027jF & 2) != 0);
        }
        return m4040F;
    }

    /* renamed from: F */
    private InterfaceC1115e m4040F(InterfaceC1143i interfaceC1143i) throws IOException {
        int i2;
        C1417y c1417y = new C1417y(this.f3033yV.f2162jz);
        interfaceC1143i.mo3951c(c1417y.m6079hO(), 0, this.f3033yV.f2162jz);
        if ((this.f3033yV.f2163mH & 1) != 0) {
            if (this.f3033yV.f2164mI != 1) {
                i2 = 36;
            }
            i2 = 21;
        } else {
            if (this.f3033yV.f2164mI == 1) {
                i2 = 13;
            }
            i2 = 21;
        }
        int m4046f = m4046f(c1417y, i2);
        if (m4046f != 1483304551 && m4046f != 1231971951) {
            if (m4046f == 1447187017) {
                C1116f m4053a = C1116f.m4053a(interfaceC1143i.mo3927if(), interfaceC1143i.mo3926ie(), this.f3033yV, c1417y);
                interfaceC1143i.mo3949bH(this.f3033yV.f2162jz);
                return m4053a;
            }
            interfaceC1143i.mo3953ic();
            return null;
        }
        C1117g m4054b = C1117g.m4054b(interfaceC1143i.mo3927if(), interfaceC1143i.mo3926ie(), this.f3033yV, c1417y);
        if (m4054b != null && !this.f3034yW.m4509ij()) {
            interfaceC1143i.mo3953ic();
            interfaceC1143i.mo3950bI(i2 + Opcodes.F2D);
            interfaceC1143i.mo3951c(this.f3029uO.m6079hO(), 0, 3);
            this.f3029uO.m6077fx(0);
            this.f3034yW.m4507bP(this.f3029uO.m6103pt());
        }
        interfaceC1143i.mo3949bH(this.f3033yV.f2162jz);
        return (m4054b == null || m4054b.mo3829hU() || m4046f != 1231971951) ? m4054b : m4045d(interfaceC1143i, false);
    }

    /* renamed from: d */
    private InterfaceC1115e m4045d(InterfaceC1143i interfaceC1143i, boolean z) throws IOException {
        interfaceC1143i.mo3951c(this.f3029uO.m6079hO(), 0, 4);
        this.f3029uO.m6077fx(0);
        this.f3033yV.m3150aK(this.f3029uO.m6107px());
        return new C1111a(interfaceC1143i.mo3927if(), interfaceC1143i.mo3926ie(), this.f3033yV, z);
    }

    /* renamed from: io */
    private void m4051io() {
        C1383a.m5792N(this.f3037yZ);
        C1392ai.m5848R(this.f3031vG);
    }

    /* renamed from: f */
    private static int m4046f(C1417y c1417y, int i2) {
        if (c1417y.m6094pk() >= i2 + 4) {
            c1417y.m6077fx(i2);
            int m6107px = c1417y.m6107px();
            if (m6107px == 1483304551 || m6107px == 1231971951) {
                return m6107px;
            }
        }
        if (c1417y.m6094pk() < 40) {
            return 0;
        }
        c1417y.m6077fx(36);
        return c1417y.m6107px() == 1447187017 ? 1447187017 : 0;
    }

    /* renamed from: a */
    private static C1113c m4041a(C1212a c1212a, long j2) {
        if (c1212a == null) {
            return null;
        }
        int m4755kD = c1212a.m4755kD();
        for (int i2 = 0; i2 < m4755kD; i2++) {
            C1212a.a m4753de = c1212a.m4753de(i2);
            if (m4753de instanceof C1236j) {
                return C1113c.m4036a(j2, (C1236j) m4753de, m4047f(c1212a));
            }
        }
        return null;
    }

    /* renamed from: f */
    private static long m4047f(C1212a c1212a) {
        if (c1212a == null) {
            return C7963C.TIME_UNSET;
        }
        int m4755kD = c1212a.m4755kD();
        for (int i2 = 0; i2 < m4755kD; i2++) {
            C1212a.a m4753de = c1212a.m4753de(i2);
            if (m4753de instanceof C1238l) {
                C1238l c1238l = (C1238l) m4753de;
                if (c1238l.f3997do.equals("TLEN")) {
                    return C1253h.m4880g(Long.parseLong(c1238l.f4007Jn));
                }
            }
        }
        return C7963C.TIME_UNSET;
    }
}
