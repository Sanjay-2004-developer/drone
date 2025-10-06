package com.applovin.exoplayer2.p028e.p038j;

import android.net.Uri;
import android.util.Pair;
import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0934y;
import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1417y;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Map;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.j.a */
/* loaded from: classes.dex */
public final class C1177a implements InterfaceC1133h {

    /* renamed from: vq */
    public static final InterfaceC1182l f3662vq = new InterfaceC1182l() { // from class: com.applovin.exoplayer2.e.j.a$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        /* renamed from: a */
        public /* synthetic */ InterfaceC1133h[] mo3848a(Uri uri, Map map) {
            InterfaceC1133h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.p028e.InterfaceC1182l
        public final InterfaceC1133h[] createExtractors() {
            InterfaceC1133h[] m4452ih;
            m4452ih = C1177a.m4452ih();
            return m4452ih;
        }
    };

    /* renamed from: FY */
    private b f3663FY;

    /* renamed from: vG */
    private InterfaceC1176j f3665vG;

    /* renamed from: vH */
    private InterfaceC1194x f3666vH;

    /* renamed from: FZ */
    private int f3664FZ = -1;

    /* renamed from: yO */
    private long f3667yO = -1;

    /* renamed from: com.applovin.exoplayer2.e.j.a$b */
    private interface b {
        /* renamed from: aI */
        void mo4460aI(long j2);

        /* renamed from: d */
        boolean mo4461d(InterfaceC1143i interfaceC1143i, long j2) throws IOException;

        /* renamed from: h */
        void mo4462h(int i2, long j2) throws C0891ai;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ih */
    public static /* synthetic */ InterfaceC1133h[] m4452ih() {
        return new InterfaceC1133h[]{new C1177a()};
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public boolean mo3845a(InterfaceC1143i interfaceC1143i) throws IOException {
        return C1179c.m4463aa(interfaceC1143i) != null;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: a */
    public void mo3844a(InterfaceC1176j interfaceC1176j) {
        this.f3665vG = interfaceC1176j;
        this.f3666vH = interfaceC1176j.mo3931y(0, 1);
        interfaceC1176j.mo3930ig();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: o */
    public void mo3847o(long j2, long j3) {
        b bVar = this.f3663FY;
        if (bVar != null) {
            bVar.mo4460aI(j3);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1133h
    /* renamed from: b */
    public int mo3846b(InterfaceC1143i interfaceC1143i, C1191u c1191u) throws IOException {
        m4453io();
        if (this.f3663FY == null) {
            C1178b m4463aa = C1179c.m4463aa(interfaceC1143i);
            if (m4463aa == null) {
                throw C0891ai.m2645c("Unsupported or unrecognized wav header.", null);
            }
            if (m4463aa.f3690Gm == 17) {
                this.f3663FY = new a(this.f3665vG, this.f3666vH, m4463aa);
            } else if (m4463aa.f3690Gm == 6) {
                this.f3663FY = new c(this.f3665vG, this.f3666vH, m4463aa, MimeTypes.AUDIO_ALAW, -1);
            } else if (m4463aa.f3690Gm == 7) {
                this.f3663FY = new c(this.f3665vG, this.f3666vH, m4463aa, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int m3195p = C0934y.m3195p(m4463aa.f3690Gm, m4463aa.f3696uG);
                if (m3195p == 0) {
                    throw C0891ai.m2646p("Unsupported WAV format type: " + m4463aa.f3690Gm);
                }
                this.f3663FY = new c(this.f3665vG, this.f3666vH, m4463aa, MimeTypes.AUDIO_RAW, m3195p);
            }
        }
        if (this.f3664FZ == -1) {
            Pair<Long, Long> m4464ab = C1179c.m4464ab(interfaceC1143i);
            this.f3664FZ = ((Long) m4464ab.first).intValue();
            long longValue = ((Long) m4464ab.second).longValue();
            this.f3667yO = longValue;
            this.f3663FY.mo4462h(this.f3664FZ, longValue);
        } else if (interfaceC1143i.mo3926ie() == 0) {
            interfaceC1143i.mo3949bH(this.f3664FZ);
        }
        C1383a.checkState(this.f3667yO != -1);
        return this.f3663FY.mo4461d(interfaceC1143i, this.f3667yO - interfaceC1143i.mo3926ie()) ? -1 : 0;
    }

    /* renamed from: io */
    private void m4453io() {
        C1383a.m5792N(this.f3666vH);
        C1392ai.m5848R(this.f3665vG);
    }

    /* renamed from: com.applovin.exoplayer2.e.j.a$c */
    private static final class c implements b {

        /* renamed from: Gc */
        private final C1178b f3682Gc;

        /* renamed from: Gi */
        private long f3683Gi;

        /* renamed from: Gj */
        private int f3684Gj;

        /* renamed from: Gk */
        private long f3685Gk;

        /* renamed from: Gl */
        private final int f3686Gl;

        /* renamed from: dU */
        private final C1468v f3687dU;

        /* renamed from: vG */
        private final InterfaceC1176j f3688vG;

        /* renamed from: vH */
        private final InterfaceC1194x f3689vH;

        public c(InterfaceC1176j interfaceC1176j, InterfaceC1194x interfaceC1194x, C1178b c1178b, String str, int i2) throws C0891ai {
            this.f3688vG = interfaceC1176j;
            this.f3689vH = interfaceC1194x;
            this.f3682Gc = c1178b;
            int i3 = (c1178b.f3691Gn * c1178b.f3696uG) / 8;
            if (c1178b.f3694Gq != i3) {
                throw C0891ai.m2645c("Expected block size: " + i3 + "; got: " + c1178b.f3694Gq, null);
            }
            int i4 = c1178b.f3692Go * i3 * 8;
            int max = Math.max(i3, (c1178b.f3692Go * i3) / 10);
            this.f3686Gl = max;
            this.f3687dU = new C1468v.a().m6711m(str).m6684G(i4).m6685H(i4).m6686I(max).m6691N(c1178b.f3691Gn).m6692O(c1178b.f3692Go).m6693P(i2).m6702bT();
        }

        @Override // com.applovin.exoplayer2.p028e.p038j.C1177a.b
        /* renamed from: aI */
        public void mo4460aI(long j2) {
            this.f3683Gi = j2;
            this.f3684Gj = 0;
            this.f3685Gk = 0L;
        }

        @Override // com.applovin.exoplayer2.p028e.p038j.C1177a.b
        /* renamed from: h */
        public void mo4462h(int i2, long j2) {
            this.f3688vG.mo3929a(new C1180d(this.f3682Gc, 1, i2, j2));
            this.f3689vH.mo4061j(this.f3687dU);
        }

        @Override // com.applovin.exoplayer2.p028e.p038j.C1177a.b
        /* renamed from: d */
        public boolean mo4461d(InterfaceC1143i interfaceC1143i, long j2) throws IOException {
            int i2;
            int i3;
            long j3 = j2;
            while (j3 > 0 && (i2 = this.f3684Gj) < (i3 = this.f3686Gl)) {
                int mo4056a = this.f3689vH.mo4056a((InterfaceC1362g) interfaceC1143i, (int) Math.min(i3 - i2, j3), true);
                if (mo4056a == -1) {
                    j3 = 0;
                } else {
                    this.f3684Gj += mo4056a;
                    j3 -= mo4056a;
                }
            }
            int i4 = this.f3682Gc.f3694Gq;
            int i5 = this.f3684Gj / i4;
            if (i5 > 0) {
                long m5898e = this.f3683Gi + C1392ai.m5898e(this.f3685Gk, 1000000L, this.f3682Gc.f3692Go);
                int i6 = i5 * i4;
                int i7 = this.f3684Gj - i6;
                this.f3689vH.mo4058a(m5898e, 1, i6, i7, null);
                this.f3685Gk += i5;
                this.f3684Gj = i7;
            }
            return j3 <= 0;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.j.a$a */
    private static final class a implements b {

        /* renamed from: Ga */
        private static final int[] f3668Ga = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: Gb */
        private static final int[] f3669Gb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, Opcodes.D2L, 157, Opcodes.LRETURN, Opcodes.ARRAYLENGTH, 209, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: Gc */
        private final C1178b f3670Gc;

        /* renamed from: Gd */
        private final int f3671Gd;

        /* renamed from: Ge */
        private final byte[] f3672Ge;

        /* renamed from: Gf */
        private final C1417y f3673Gf;

        /* renamed from: Gg */
        private final int f3674Gg;

        /* renamed from: Gh */
        private int f3675Gh;

        /* renamed from: Gi */
        private long f3676Gi;

        /* renamed from: Gj */
        private int f3677Gj;

        /* renamed from: Gk */
        private long f3678Gk;

        /* renamed from: dU */
        private final C1468v f3679dU;

        /* renamed from: vG */
        private final InterfaceC1176j f3680vG;

        /* renamed from: vH */
        private final InterfaceC1194x f3681vH;

        /* renamed from: C */
        private static int m4454C(int i2, int i3) {
            return i2 * 2 * i3;
        }

        public a(InterfaceC1176j interfaceC1176j, InterfaceC1194x interfaceC1194x, C1178b c1178b) throws C0891ai {
            this.f3680vG = interfaceC1176j;
            this.f3681vH = interfaceC1194x;
            this.f3670Gc = c1178b;
            int max = Math.max(1, c1178b.f3692Go / 10);
            this.f3674Gg = max;
            C1417y c1417y = new C1417y(c1178b.f3695Gr);
            c1417y.m6100pq();
            int m6100pq = c1417y.m6100pq();
            this.f3671Gd = m6100pq;
            int i2 = c1178b.f3691Gn;
            int i3 = (((c1178b.f3694Gq - (i2 * 4)) * 8) / (c1178b.f3696uG * i2)) + 1;
            if (m6100pq != i3) {
                throw C0891ai.m2645c("Expected frames per block: " + i3 + "; got: " + m6100pq, null);
            }
            int m5845N = C1392ai.m5845N(max, m6100pq);
            this.f3672Ge = new byte[c1178b.f3694Gq * m5845N];
            this.f3673Gf = new C1417y(m5845N * m4454C(m6100pq, i2));
            int i4 = ((c1178b.f3692Go * c1178b.f3694Gq) * 8) / m6100pq;
            this.f3679dU = new C1468v.a().m6711m(MimeTypes.AUDIO_RAW).m6684G(i4).m6685H(i4).m6686I(m4454C(max, i2)).m6691N(c1178b.f3691Gn).m6692O(c1178b.f3692Go).m6693P(2).m6702bT();
        }

        @Override // com.applovin.exoplayer2.p028e.p038j.C1177a.b
        /* renamed from: aI */
        public void mo4460aI(long j2) {
            this.f3675Gh = 0;
            this.f3676Gi = j2;
            this.f3677Gj = 0;
            this.f3678Gk = 0L;
        }

        @Override // com.applovin.exoplayer2.p028e.p038j.C1177a.b
        /* renamed from: h */
        public void mo4462h(int i2, long j2) {
            this.f3680vG.mo3929a(new C1180d(this.f3670Gc, this.f3671Gd, i2, j2));
            this.f3681vH.mo4061j(this.f3679dU);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0036 -> B:3:0x001c). Please report as a decompilation issue!!! */
        @Override // com.applovin.exoplayer2.p028e.p038j.C1177a.b
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean mo4461d(com.applovin.exoplayer2.p028e.InterfaceC1143i r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f3674Gg
                int r1 = r6.f3677Gj
                int r1 = r6.m4458cF(r1)
                int r0 = r0 - r1
                int r1 = r6.f3671Gd
                int r0 = com.applovin.exoplayer2.p063l.C1392ai.m5845N(r0, r1)
                com.applovin.exoplayer2.e.j.b r1 = r6.f3670Gc
                int r1 = r1.f3694Gq
                int r0 = r0 * r1
                r1 = 0
                r3 = 1
                int r4 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r4 != 0) goto L1e
            L1c:
                r1 = 1
                goto L1f
            L1e:
                r1 = 0
            L1f:
                if (r1 != 0) goto L3f
                int r2 = r6.f3675Gh
                if (r2 >= r0) goto L3f
                int r2 = r0 - r2
                long r4 = (long) r2
                long r4 = java.lang.Math.min(r4, r8)
                int r2 = (int) r4
                byte[] r4 = r6.f3672Ge
                int r5 = r6.f3675Gh
                int r2 = r7.read(r4, r5, r2)
                r4 = -1
                if (r2 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.f3675Gh
                int r4 = r4 + r2
                r6.f3675Gh = r4
                goto L1f
            L3f:
                int r7 = r6.f3675Gh
                com.applovin.exoplayer2.e.j.b r8 = r6.f3670Gc
                int r8 = r8.f3694Gq
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.f3672Ge
                com.applovin.exoplayer2.l.y r9 = r6.f3673Gf
                r6.m4456a(r8, r7, r9)
                int r8 = r6.f3675Gh
                com.applovin.exoplayer2.e.j.b r9 = r6.f3670Gc
                int r9 = r9.f3694Gq
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f3675Gh = r8
                com.applovin.exoplayer2.l.y r7 = r6.f3673Gf
                int r7 = r7.m6094pk()
                com.applovin.exoplayer2.e.x r8 = r6.f3681vH
                com.applovin.exoplayer2.l.y r9 = r6.f3673Gf
                r8.mo4060c(r9, r7)
                int r8 = r6.f3677Gj
                int r8 = r8 + r7
                r6.f3677Gj = r8
                int r7 = r6.m4458cF(r8)
                int r8 = r6.f3674Gg
                if (r7 < r8) goto L77
                r6.m4457cE(r8)
            L77:
                if (r1 == 0) goto L84
                int r7 = r6.f3677Gj
                int r7 = r6.m4458cF(r7)
                if (r7 <= 0) goto L84
                r6.m4457cE(r7)
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p028e.p038j.C1177a.a.mo4461d(com.applovin.exoplayer2.e.i, long):boolean");
        }

        /* renamed from: cE */
        private void m4457cE(int i2) {
            long m5898e = this.f3676Gi + C1392ai.m5898e(this.f3678Gk, 1000000L, this.f3670Gc.f3692Go);
            int m4459cG = m4459cG(i2);
            this.f3681vH.mo4058a(m5898e, 1, m4459cG, this.f3677Gj - m4459cG, null);
            this.f3678Gk += i2;
            this.f3677Gj -= m4459cG;
        }

        /* renamed from: a */
        private void m4456a(byte[] bArr, int i2, C1417y c1417y) {
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < this.f3670Gc.f3691Gn; i4++) {
                    m4455a(bArr, i3, i4, c1417y.m6079hO());
                }
            }
            int m4459cG = m4459cG(this.f3671Gd * i2);
            c1417y.m6077fx(0);
            c1417y.m6074fA(m4459cG);
        }

        /* renamed from: a */
        private void m4455a(byte[] bArr, int i2, int i3, byte[] bArr2) {
            int i4 = this.f3670Gc.f3694Gq;
            int i5 = this.f3670Gc.f3691Gn;
            int i6 = (i2 * i4) + (i3 * 4);
            int i7 = (i5 * 4) + i6;
            int i8 = (i4 / i5) - 4;
            int i9 = (short) (((bArr[i6 + 1] & 255) << 8) | (bArr[i6] & 255));
            int min = Math.min(bArr[i6 + 2] & 255, 88);
            int i10 = f3669Gb[min];
            int i11 = ((i2 * this.f3671Gd * i5) + i3) * 2;
            bArr2[i11] = (byte) (i9 & 255);
            bArr2[i11 + 1] = (byte) (i9 >> 8);
            for (int i12 = 0; i12 < i8 * 2; i12++) {
                int i13 = bArr[((i12 / 8) * i5 * 4) + i7 + ((i12 / 2) % 4)] & 255;
                int i14 = i12 % 2 == 0 ? i13 & 15 : i13 >> 4;
                int i15 = ((((i14 & 7) * 2) + 1) * i10) >> 3;
                if ((i14 & 8) != 0) {
                    i15 = -i15;
                }
                i9 = C1392ai.m5912k(i9 + i15, -32768, 32767);
                i11 += i5 * 2;
                bArr2[i11] = (byte) (i9 & 255);
                bArr2[i11 + 1] = (byte) (i9 >> 8);
                int i16 = min + f3668Ga[i14];
                int[] iArr = f3669Gb;
                min = C1392ai.m5912k(i16, 0, iArr.length - 1);
                i10 = iArr[min];
            }
        }

        /* renamed from: cF */
        private int m4458cF(int i2) {
            return i2 / (this.f3670Gc.f3691Gn * 2);
        }

        /* renamed from: cG */
        private int m4459cG(int i2) {
            return m4454C(i2, this.f3670Gc.f3691Gn);
        }
    }
}
