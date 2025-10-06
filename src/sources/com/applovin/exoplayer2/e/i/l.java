package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import org.objectweb.asm.Opcodes;

/* loaded from: classes.dex */
public final class l implements j {
    private static final float[] Dr = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private String Ct;
    private final af Dc;
    private final com.applovin.exoplayer2.l.y Dd;
    private final r De;
    private final boolean[] Df;
    private long Dh;
    private long Dk;
    private final a Ds;
    private b Dt;
    private boolean vJ;
    private com.applovin.exoplayer2.e.x wl;

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public l() {
        this(null);
    }

    l(af afVar) {
        this.Dc = afVar;
        this.Df = new boolean[4];
        this.Ds = new a(128);
        this.Dk = C.TIME_UNSET;
        if (afVar != null) {
            this.De = new r(Opcodes.GETSTATIC, 128);
            this.Dd = new com.applovin.exoplayer2.l.y();
        } else {
            this.De = null;
            this.Dd = null;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        com.applovin.exoplayer2.l.v.b(this.Df);
        this.Ds.Y();
        b bVar = this.Dt;
        if (bVar != null) {
            bVar.Y();
        }
        r rVar = this.De;
        if (rVar != null) {
            rVar.Y();
        }
        this.Dh = 0L;
        this.Dk = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        dVar.jy();
        this.Ct = dVar.jA();
        com.applovin.exoplayer2.e.x y = jVar.y(dVar.jz(), 2);
        this.wl = y;
        this.Dt = new b(y);
        af afVar = this.Dc;
        if (afVar != null) {
            afVar.a(jVar, dVar);
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.Dk = j2;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) {
        com.applovin.exoplayer2.l.a.N(this.Dt);
        com.applovin.exoplayer2.l.a.N(this.wl);
        int il = yVar.il();
        int pk = yVar.pk();
        byte[] hO = yVar.hO();
        this.Dh += yVar.pj();
        this.wl.c(yVar, yVar.pj());
        while (true) {
            int a2 = com.applovin.exoplayer2.l.v.a(hO, il, pk, this.Df);
            if (a2 == pk) {
                break;
            }
            int i2 = a2 + 3;
            int i3 = yVar.hO()[i2] & 255;
            int i4 = a2 - il;
            int i5 = 0;
            if (!this.vJ) {
                if (i4 > 0) {
                    this.Ds.e(hO, il, a2);
                }
                if (this.Ds.B(i3, i4 < 0 ? -i4 : 0)) {
                    com.applovin.exoplayer2.e.x xVar = this.wl;
                    a aVar = this.Ds;
                    xVar.j(a(aVar, aVar.Du, (String) com.applovin.exoplayer2.l.a.checkNotNull(this.Ct)));
                    this.vJ = true;
                }
            }
            this.Dt.e(hO, il, a2);
            r rVar = this.De;
            if (rVar != null) {
                if (i4 > 0) {
                    rVar.g(hO, il, a2);
                } else {
                    i5 = -i4;
                }
                if (this.De.cC(i5)) {
                    ((com.applovin.exoplayer2.l.y) ai.R(this.Dd)).l(this.De.EJ, com.applovin.exoplayer2.l.v.i(this.De.EJ, this.De.EK));
                    ((af) ai.R(this.Dc)).a(this.Dk, this.Dd);
                }
                if (i3 == 178 && yVar.hO()[a2 + 2] == 1) {
                    this.De.cB(i3);
                }
            }
            int i6 = pk - a2;
            this.Dt.a(this.Dh - i6, i6, this.vJ);
            this.Dt.g(i3, this.Dk);
            il = i2;
        }
        if (!this.vJ) {
            this.Ds.e(hO, il, pk);
        }
        this.Dt.e(hO, il, pk);
        r rVar2 = this.De;
        if (rVar2 != null) {
            rVar2.g(hO, il, pk);
        }
    }

    private static com.applovin.exoplayer2.v a(a aVar, int i2, String str) {
        byte[] copyOf = Arrays.copyOf(aVar.tf, aVar.fR);
        com.applovin.exoplayer2.l.x xVar = new com.applovin.exoplayer2.l.x(copyOf);
        xVar.fz(i2);
        xVar.fz(4);
        xVar.ph();
        xVar.bR(8);
        if (xVar.ik()) {
            xVar.bR(4);
            xVar.bR(3);
        }
        int bQ = xVar.bQ(4);
        float f2 = 1.0f;
        if (bQ == 15) {
            int bQ2 = xVar.bQ(8);
            int bQ3 = xVar.bQ(8);
            if (bQ3 == 0) {
                com.applovin.exoplayer2.l.q.h("H263Reader", "Invalid aspect ratio");
            } else {
                f2 = bQ2 / bQ3;
            }
        } else {
            float[] fArr = Dr;
            if (bQ < fArr.length) {
                f2 = fArr[bQ];
            } else {
                com.applovin.exoplayer2.l.q.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (xVar.ik()) {
            xVar.bR(2);
            xVar.bR(1);
            if (xVar.ik()) {
                xVar.bR(15);
                xVar.ph();
                xVar.bR(15);
                xVar.ph();
                xVar.bR(15);
                xVar.ph();
                xVar.bR(3);
                xVar.bR(11);
                xVar.ph();
                xVar.bR(15);
                xVar.ph();
            }
        }
        if (xVar.bQ(2) != 0) {
            com.applovin.exoplayer2.l.q.h("H263Reader", "Unhandled video object layer shape");
        }
        xVar.ph();
        int bQ4 = xVar.bQ(16);
        xVar.ph();
        if (xVar.ik()) {
            if (bQ4 == 0) {
                com.applovin.exoplayer2.l.q.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i3 = 0;
                for (int i4 = bQ4 - 1; i4 > 0; i4 >>= 1) {
                    i3++;
                }
                xVar.bR(i3);
            }
        }
        xVar.ph();
        int bQ5 = xVar.bQ(13);
        xVar.ph();
        int bQ6 = xVar.bQ(13);
        xVar.ph();
        xVar.ph();
        return new v.a().g(str).m(MimeTypes.VIDEO_MP4V).J(bQ5).K(bQ6).e(f2).c(Collections.singletonList(copyOf)).bT();
    }

    private static final class a {
        private static final byte[] Do = {0, 0, 1};
        private boolean Dp;
        public int Du;
        private int Z;
        public int fR;
        public byte[] tf;

        public a(int i2) {
            this.tf = new byte[i2];
        }

        public void Y() {
            this.Dp = false;
            this.fR = 0;
            this.Z = 0;
        }

        public boolean B(int i2, int i3) {
            int i4 = this.Z;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i2 == 179 || i2 == 181) {
                                this.fR -= i3;
                                this.Dp = false;
                                return true;
                            }
                        } else if ((i2 & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                            com.applovin.exoplayer2.l.q.h("H263Reader", "Unexpected start code value");
                            Y();
                        } else {
                            this.Du = this.fR;
                            this.Z = 4;
                        }
                    } else if (i2 > 31) {
                        com.applovin.exoplayer2.l.q.h("H263Reader", "Unexpected start code value");
                        Y();
                    } else {
                        this.Z = 3;
                    }
                } else if (i2 != 181) {
                    com.applovin.exoplayer2.l.q.h("H263Reader", "Unexpected start code value");
                    Y();
                } else {
                    this.Z = 2;
                }
            } else if (i2 == 176) {
                this.Z = 1;
                this.Dp = true;
            }
            byte[] bArr = Do;
            e(bArr, 0, bArr.length);
            return false;
        }

        public void e(byte[] bArr, int i2, int i3) {
            if (this.Dp) {
                int i4 = i3 - i2;
                byte[] bArr2 = this.tf;
                int length = bArr2.length;
                int i5 = this.fR;
                if (length < i5 + i4) {
                    this.tf = Arrays.copyOf(bArr2, (i5 + i4) * 2);
                }
                System.arraycopy(bArr, i2, this.tf, this.fR, i4);
                this.fR += i4;
            }
        }
    }

    private static final class b {
        private long Da;
        private long Dl;
        private boolean Dm;
        private boolean Dv;
        private boolean Dw;
        private int Dx;
        private int Dy;
        private final com.applovin.exoplayer2.e.x wl;

        public b(com.applovin.exoplayer2.e.x xVar) {
            this.wl = xVar;
        }

        public void Y() {
            this.Dv = false;
            this.Dw = false;
            this.Dm = false;
            this.Dx = -1;
        }

        public void g(int i2, long j2) {
            this.Dx = i2;
            this.Dm = false;
            this.Dv = i2 == 182 || i2 == 179;
            this.Dw = i2 == 182;
            this.Dy = 0;
            this.Da = j2;
        }

        public void e(byte[] bArr, int i2, int i3) {
            if (this.Dw) {
                int i4 = this.Dy;
                int i5 = (i2 + 1) - i4;
                if (i5 < i3) {
                    this.Dm = ((bArr[i5] & 192) >> 6) == 0;
                    this.Dw = false;
                } else {
                    this.Dy = i4 + (i3 - i2);
                }
            }
        }

        public void a(long j2, int i2, boolean z) {
            if (this.Dx == 182 && z && this.Dv) {
                long j3 = this.Da;
                if (j3 != C.TIME_UNSET) {
                    this.wl.a(j3, this.Dm ? 1 : 0, (int) (j2 - this.Dl), i2, null);
                }
            }
            if (this.Dx != 179) {
                this.Dl = j2;
            }
        }
    }
}
