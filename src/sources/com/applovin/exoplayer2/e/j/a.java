package com.applovin.exoplayer2.e.j;

import android.net.Uri;
import android.util.Pair;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.y;
import com.applovin.exoplayer2.e.h;
import com.applovin.exoplayer2.e.i;
import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.l;
import com.applovin.exoplayer2.e.u;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.k.g;
import com.applovin.exoplayer2.v;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Map;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
public final class a implements h {
    public static final l vq = new l() { // from class: com.applovin.exoplayer2.e.j.a$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.e.l
        public /* synthetic */ h[] a(Uri uri, Map map) {
            h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.e.l
        public final h[] createExtractors() {
            h[] ih;
            ih = a.ih();
            return ih;
        }
    };
    private b FY;
    private j vG;
    private x vH;
    private int FZ = -1;
    private long yO = -1;

    private interface b {
        void aI(long j2);

        boolean d(i iVar, long j2) throws IOException;

        void h(int i2, long j2) throws ai;
    }

    @Override // com.applovin.exoplayer2.e.h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ h[] ih() {
        return new h[]{new a()};
    }

    @Override // com.applovin.exoplayer2.e.h
    public boolean a(i iVar) throws IOException {
        return com.applovin.exoplayer2.e.j.c.aa(iVar) != null;
    }

    @Override // com.applovin.exoplayer2.e.h
    public void a(j jVar) {
        this.vG = jVar;
        this.vH = jVar.y(0, 1);
        jVar.ig();
    }

    @Override // com.applovin.exoplayer2.e.h
    public void o(long j2, long j3) {
        b bVar = this.FY;
        if (bVar != null) {
            bVar.aI(j3);
        }
    }

    @Override // com.applovin.exoplayer2.e.h
    public int b(i iVar, u uVar) throws IOException {
        io();
        if (this.FY == null) {
            com.applovin.exoplayer2.e.j.b aa = com.applovin.exoplayer2.e.j.c.aa(iVar);
            if (aa == null) {
                throw ai.c("Unsupported or unrecognized wav header.", null);
            }
            if (aa.Gm == 17) {
                this.FY = new C0038a(this.vG, this.vH, aa);
            } else if (aa.Gm == 6) {
                this.FY = new c(this.vG, this.vH, aa, MimeTypes.AUDIO_ALAW, -1);
            } else if (aa.Gm == 7) {
                this.FY = new c(this.vG, this.vH, aa, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int p2 = y.p(aa.Gm, aa.uG);
                if (p2 == 0) {
                    throw ai.p("Unsupported WAV format type: " + aa.Gm);
                }
                this.FY = new c(this.vG, this.vH, aa, MimeTypes.AUDIO_RAW, p2);
            }
        }
        if (this.FZ == -1) {
            Pair<Long, Long> ab = com.applovin.exoplayer2.e.j.c.ab(iVar);
            this.FZ = ((Long) ab.first).intValue();
            long longValue = ((Long) ab.second).longValue();
            this.yO = longValue;
            this.FY.h(this.FZ, longValue);
        } else if (iVar.ie() == 0) {
            iVar.bH(this.FZ);
        }
        com.applovin.exoplayer2.l.a.checkState(this.yO != -1);
        return this.FY.d(iVar, this.yO - iVar.ie()) ? -1 : 0;
    }

    private void io() {
        com.applovin.exoplayer2.l.a.N(this.vH);
        com.applovin.exoplayer2.l.ai.R(this.vG);
    }

    private static final class c implements b {
        private final com.applovin.exoplayer2.e.j.b Gc;
        private long Gi;
        private int Gj;
        private long Gk;
        private final int Gl;
        private final v dU;
        private final j vG;
        private final x vH;

        public c(j jVar, x xVar, com.applovin.exoplayer2.e.j.b bVar, String str, int i2) throws ai {
            this.vG = jVar;
            this.vH = xVar;
            this.Gc = bVar;
            int i3 = (bVar.Gn * bVar.uG) / 8;
            if (bVar.Gq != i3) {
                throw ai.c("Expected block size: " + i3 + "; got: " + bVar.Gq, null);
            }
            int i4 = bVar.Go * i3 * 8;
            int max = Math.max(i3, (bVar.Go * i3) / 10);
            this.Gl = max;
            this.dU = new v.a().m(str).G(i4).H(i4).I(max).N(bVar.Gn).O(bVar.Go).P(i2).bT();
        }

        @Override // com.applovin.exoplayer2.e.j.a.b
        public void aI(long j2) {
            this.Gi = j2;
            this.Gj = 0;
            this.Gk = 0L;
        }

        @Override // com.applovin.exoplayer2.e.j.a.b
        public void h(int i2, long j2) {
            this.vG.a(new d(this.Gc, 1, i2, j2));
            this.vH.j(this.dU);
        }

        @Override // com.applovin.exoplayer2.e.j.a.b
        public boolean d(i iVar, long j2) throws IOException {
            int i2;
            int i3;
            long j3 = j2;
            while (j3 > 0 && (i2 = this.Gj) < (i3 = this.Gl)) {
                int a2 = this.vH.a((g) iVar, (int) Math.min(i3 - i2, j3), true);
                if (a2 == -1) {
                    j3 = 0;
                } else {
                    this.Gj += a2;
                    j3 -= a2;
                }
            }
            int i4 = this.Gc.Gq;
            int i5 = this.Gj / i4;
            if (i5 > 0) {
                long e2 = this.Gi + com.applovin.exoplayer2.l.ai.e(this.Gk, 1000000L, this.Gc.Go);
                int i6 = i5 * i4;
                int i7 = this.Gj - i6;
                this.vH.a(e2, 1, i6, i7, null);
                this.Gk += i5;
                this.Gj = i7;
            }
            return j3 <= 0;
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.j.a$a, reason: collision with other inner class name */
    private static final class C0038a implements b {
        private static final int[] Ga = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        private static final int[] Gb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, Opcodes.D2L, 157, Opcodes.LRETURN, Opcodes.ARRAYLENGTH, 209, 230, 253, 279, 307, 337, 371, TTAdConstant.DOWNLOAD_URL_CODE, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        private final com.applovin.exoplayer2.e.j.b Gc;
        private final int Gd;
        private final byte[] Ge;
        private final com.applovin.exoplayer2.l.y Gf;
        private final int Gg;
        private int Gh;
        private long Gi;
        private int Gj;
        private long Gk;
        private final v dU;
        private final j vG;
        private final x vH;

        private static int C(int i2, int i3) {
            return i2 * 2 * i3;
        }

        public C0038a(j jVar, x xVar, com.applovin.exoplayer2.e.j.b bVar) throws ai {
            this.vG = jVar;
            this.vH = xVar;
            this.Gc = bVar;
            int max = Math.max(1, bVar.Go / 10);
            this.Gg = max;
            com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(bVar.Gr);
            yVar.pq();
            int pq = yVar.pq();
            this.Gd = pq;
            int i2 = bVar.Gn;
            int i3 = (((bVar.Gq - (i2 * 4)) * 8) / (bVar.uG * i2)) + 1;
            if (pq != i3) {
                throw ai.c("Expected frames per block: " + i3 + "; got: " + pq, null);
            }
            int N = com.applovin.exoplayer2.l.ai.N(max, pq);
            this.Ge = new byte[bVar.Gq * N];
            this.Gf = new com.applovin.exoplayer2.l.y(N * C(pq, i2));
            int i4 = ((bVar.Go * bVar.Gq) * 8) / pq;
            this.dU = new v.a().m(MimeTypes.AUDIO_RAW).G(i4).H(i4).I(C(max, i2)).N(bVar.Gn).O(bVar.Go).P(2).bT();
        }

        @Override // com.applovin.exoplayer2.e.j.a.b
        public void aI(long j2) {
            this.Gh = 0;
            this.Gi = j2;
            this.Gj = 0;
            this.Gk = 0L;
        }

        @Override // com.applovin.exoplayer2.e.j.a.b
        public void h(int i2, long j2) {
            this.vG.a(new d(this.Gc, this.Gd, i2, j2));
            this.vH.j(this.dU);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0036 -> B:3:0x001c). Please report as a decompilation issue!!! */
        @Override // com.applovin.exoplayer2.e.j.a.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean d(com.applovin.exoplayer2.e.i r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.Gg
                int r1 = r6.Gj
                int r1 = r6.cF(r1)
                int r0 = r0 - r1
                int r1 = r6.Gd
                int r0 = com.applovin.exoplayer2.l.ai.N(r0, r1)
                com.applovin.exoplayer2.e.j.b r1 = r6.Gc
                int r1 = r1.Gq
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
                int r2 = r6.Gh
                if (r2 >= r0) goto L3f
                int r2 = r0 - r2
                long r4 = (long) r2
                long r4 = java.lang.Math.min(r4, r8)
                int r2 = (int) r4
                byte[] r4 = r6.Ge
                int r5 = r6.Gh
                int r2 = r7.read(r4, r5, r2)
                r4 = -1
                if (r2 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.Gh
                int r4 = r4 + r2
                r6.Gh = r4
                goto L1f
            L3f:
                int r7 = r6.Gh
                com.applovin.exoplayer2.e.j.b r8 = r6.Gc
                int r8 = r8.Gq
                int r7 = r7 / r8
                if (r7 <= 0) goto L77
                byte[] r8 = r6.Ge
                com.applovin.exoplayer2.l.y r9 = r6.Gf
                r6.a(r8, r7, r9)
                int r8 = r6.Gh
                com.applovin.exoplayer2.e.j.b r9 = r6.Gc
                int r9 = r9.Gq
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.Gh = r8
                com.applovin.exoplayer2.l.y r7 = r6.Gf
                int r7 = r7.pk()
                com.applovin.exoplayer2.e.x r8 = r6.vH
                com.applovin.exoplayer2.l.y r9 = r6.Gf
                r8.c(r9, r7)
                int r8 = r6.Gj
                int r8 = r8 + r7
                r6.Gj = r8
                int r7 = r6.cF(r8)
                int r8 = r6.Gg
                if (r7 < r8) goto L77
                r6.cE(r8)
            L77:
                if (r1 == 0) goto L84
                int r7 = r6.Gj
                int r7 = r6.cF(r7)
                if (r7 <= 0) goto L84
                r6.cE(r7)
            L84:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.e.j.a.C0038a.d(com.applovin.exoplayer2.e.i, long):boolean");
        }

        private void cE(int i2) {
            long e2 = this.Gi + com.applovin.exoplayer2.l.ai.e(this.Gk, 1000000L, this.Gc.Go);
            int cG = cG(i2);
            this.vH.a(e2, 1, cG, this.Gj - cG, null);
            this.Gk += i2;
            this.Gj -= cG;
        }

        private void a(byte[] bArr, int i2, com.applovin.exoplayer2.l.y yVar) {
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < this.Gc.Gn; i4++) {
                    a(bArr, i3, i4, yVar.hO());
                }
            }
            int cG = cG(this.Gd * i2);
            yVar.fx(0);
            yVar.fA(cG);
        }

        private void a(byte[] bArr, int i2, int i3, byte[] bArr2) {
            int i4 = this.Gc.Gq;
            int i5 = this.Gc.Gn;
            int i6 = (i2 * i4) + (i3 * 4);
            int i7 = (i5 * 4) + i6;
            int i8 = (i4 / i5) - 4;
            int i9 = (short) (((bArr[i6 + 1] & 255) << 8) | (bArr[i6] & 255));
            int min = Math.min(bArr[i6 + 2] & 255, 88);
            int i10 = Gb[min];
            int i11 = ((i2 * this.Gd * i5) + i3) * 2;
            bArr2[i11] = (byte) (i9 & 255);
            bArr2[i11 + 1] = (byte) (i9 >> 8);
            for (int i12 = 0; i12 < i8 * 2; i12++) {
                int i13 = bArr[((i12 / 8) * i5 * 4) + i7 + ((i12 / 2) % 4)] & 255;
                int i14 = i12 % 2 == 0 ? i13 & 15 : i13 >> 4;
                int i15 = ((((i14 & 7) * 2) + 1) * i10) >> 3;
                if ((i14 & 8) != 0) {
                    i15 = -i15;
                }
                i9 = com.applovin.exoplayer2.l.ai.k(i9 + i15, -32768, 32767);
                i11 += i5 * 2;
                bArr2[i11] = (byte) (i9 & 255);
                bArr2[i11 + 1] = (byte) (i9 >> 8);
                int i16 = min + Ga[i14];
                int[] iArr = Gb;
                min = com.applovin.exoplayer2.l.ai.k(i16, 0, iArr.length - 1);
                i10 = iArr[min];
            }
        }

        private int cF(int i2) {
            return i2 / (this.Gc.Gn * 2);
        }

        private int cG(int i2) {
            return C(i2, this.Gc.Gn);
        }
    }
}
