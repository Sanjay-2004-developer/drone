package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1414v;
import com.applovin.exoplayer2.p063l.C1416x;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p382ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;
import org.objectweb.asm.Opcodes;

/* renamed from: com.applovin.exoplayer2.e.i.l */
/* loaded from: classes.dex */
public final class C1161l implements InterfaceC1159j {

    /* renamed from: Dr */
    private static final float[] f3462Dr = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: Ct */
    private String f3463Ct;

    /* renamed from: Dc */
    private final C1150af f3464Dc;

    /* renamed from: Dd */
    private final C1417y f3465Dd;

    /* renamed from: De */
    private final C1167r f3466De;

    /* renamed from: Df */
    private final boolean[] f3467Df;

    /* renamed from: Dh */
    private long f3468Dh;

    /* renamed from: Dk */
    private long f3469Dk;

    /* renamed from: Ds */
    private final a f3470Ds;

    /* renamed from: Dt */
    private b f3471Dt;

    /* renamed from: vJ */
    private boolean f3472vJ;

    /* renamed from: wl */
    private InterfaceC1194x f3473wl;

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jc */
    public void mo4326jc() {
    }

    public C1161l() {
        this(null);
    }

    C1161l(C1150af c1150af) {
        this.f3464Dc = c1150af;
        this.f3467Df = new boolean[4];
        this.f3470Ds = new a(128);
        this.f3469Dk = C7963C.TIME_UNSET;
        if (c1150af != null) {
            this.f3466De = new C1167r(Opcodes.GETSTATIC, 128);
            this.f3465Dd = new C1417y();
        } else {
            this.f3466De = null;
            this.f3465Dd = null;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: jb */
    public void mo4325jb() {
        C1414v.m6030b(this.f3467Df);
        this.f3470Ds.m4369Y();
        b bVar = this.f3471Dt;
        if (bVar != null) {
            bVar.m4371Y();
        }
        C1167r c1167r = this.f3466De;
        if (c1167r != null) {
            c1167r.m4417Y();
        }
        this.f3468Dh = 0L;
        this.f3469Dk = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: a */
    public void mo4323a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        dVar.m4311jy();
        this.f3463Ct = dVar.m4310jA();
        InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 2);
        this.f3473wl = mo3931y;
        this.f3471Dt = new b(mo3931y);
        C1150af c1150af = this.f3464Dc;
        if (c1150af != null) {
            c1150af.m4318a(interfaceC1176j, dVar);
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: e */
    public void mo4324e(long j2, int i2) {
        if (j2 != C7963C.TIME_UNSET) {
            this.f3469Dk = j2;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p037i.InterfaceC1159j
    /* renamed from: K */
    public void mo4322K(C1417y c1417y) {
        C1383a.m5792N(this.f3471Dt);
        C1383a.m5792N(this.f3473wl);
        int m6080il = c1417y.m6080il();
        int m6094pk = c1417y.m6094pk();
        byte[] m6079hO = c1417y.m6079hO();
        this.f3468Dh += c1417y.m6093pj();
        this.f3473wl.mo4060c(c1417y, c1417y.m6093pj());
        while (true) {
            int m6027a = C1414v.m6027a(m6079hO, m6080il, m6094pk, this.f3467Df);
            if (m6027a == m6094pk) {
                break;
            }
            int i2 = m6027a + 3;
            int i3 = c1417y.m6079hO()[i2] & 255;
            int i4 = m6027a - m6080il;
            int i5 = 0;
            if (!this.f3472vJ) {
                if (i4 > 0) {
                    this.f3470Ds.m4370e(m6079hO, m6080il, m6027a);
                }
                if (this.f3470Ds.m4368B(i3, i4 < 0 ? -i4 : 0)) {
                    InterfaceC1194x interfaceC1194x = this.f3473wl;
                    a aVar = this.f3470Ds;
                    interfaceC1194x.mo4061j(m4367a(aVar, aVar.f3476Du, (String) C1383a.checkNotNull(this.f3463Ct)));
                    this.f3472vJ = true;
                }
            }
            this.f3471Dt.m4373e(m6079hO, m6080il, m6027a);
            C1167r c1167r = this.f3466De;
            if (c1167r != null) {
                if (i4 > 0) {
                    c1167r.m4420g(m6079hO, m6080il, m6027a);
                } else {
                    i5 = -i4;
                }
                if (this.f3466De.m4419cC(i5)) {
                    ((C1417y) C1392ai.m5848R(this.f3465Dd)).m6081l(this.f3466De.f3606EJ, C1414v.m6031i(this.f3466De.f3606EJ, this.f3466De.f3607EK));
                    ((C1150af) C1392ai.m5848R(this.f3464Dc)).m4317a(this.f3469Dk, this.f3465Dd);
                }
                if (i3 == 178 && c1417y.m6079hO()[m6027a + 2] == 1) {
                    this.f3466De.m4418cB(i3);
                }
            }
            int i6 = m6094pk - m6027a;
            this.f3471Dt.m4372a(this.f3468Dh - i6, i6, this.f3472vJ);
            this.f3471Dt.m4374g(i3, this.f3469Dk);
            m6080il = i2;
        }
        if (!this.f3472vJ) {
            this.f3470Ds.m4370e(m6079hO, m6080il, m6094pk);
        }
        this.f3471Dt.m4373e(m6079hO, m6080il, m6094pk);
        C1167r c1167r2 = this.f3466De;
        if (c1167r2 != null) {
            c1167r2.m4420g(m6079hO, m6080il, m6094pk);
        }
    }

    /* renamed from: a */
    private static C1468v m4367a(a aVar, int i2, String str) {
        byte[] copyOf = Arrays.copyOf(aVar.f3479tf, aVar.f3478fR);
        C1416x c1416x = new C1416x(copyOf);
        c1416x.m6058fz(i2);
        c1416x.m6058fz(4);
        c1416x.m6064ph();
        c1416x.m6055bR(8);
        if (c1416x.m6059ik()) {
            c1416x.m6055bR(4);
            c1416x.m6055bR(3);
        }
        int m6054bQ = c1416x.m6054bQ(4);
        float f2 = 1.0f;
        if (m6054bQ == 15) {
            int m6054bQ2 = c1416x.m6054bQ(8);
            int m6054bQ3 = c1416x.m6054bQ(8);
            if (m6054bQ3 == 0) {
                C1409q.m6001h("H263Reader", "Invalid aspect ratio");
            } else {
                f2 = m6054bQ2 / m6054bQ3;
            }
        } else {
            float[] fArr = f3462Dr;
            if (m6054bQ < fArr.length) {
                f2 = fArr[m6054bQ];
            } else {
                C1409q.m6001h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (c1416x.m6059ik()) {
            c1416x.m6055bR(2);
            c1416x.m6055bR(1);
            if (c1416x.m6059ik()) {
                c1416x.m6055bR(15);
                c1416x.m6064ph();
                c1416x.m6055bR(15);
                c1416x.m6064ph();
                c1416x.m6055bR(15);
                c1416x.m6064ph();
                c1416x.m6055bR(3);
                c1416x.m6055bR(11);
                c1416x.m6064ph();
                c1416x.m6055bR(15);
                c1416x.m6064ph();
            }
        }
        if (c1416x.m6054bQ(2) != 0) {
            C1409q.m6001h("H263Reader", "Unhandled video object layer shape");
        }
        c1416x.m6064ph();
        int m6054bQ4 = c1416x.m6054bQ(16);
        c1416x.m6064ph();
        if (c1416x.m6059ik()) {
            if (m6054bQ4 == 0) {
                C1409q.m6001h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i3 = 0;
                for (int i4 = m6054bQ4 - 1; i4 > 0; i4 >>= 1) {
                    i3++;
                }
                c1416x.m6055bR(i3);
            }
        }
        c1416x.m6064ph();
        int m6054bQ5 = c1416x.m6054bQ(13);
        c1416x.m6064ph();
        int m6054bQ6 = c1416x.m6054bQ(13);
        c1416x.m6064ph();
        c1416x.m6064ph();
        return new C1468v.a().m6706g(str).m6711m(MimeTypes.VIDEO_MP4V).m6687J(m6054bQ5).m6688K(m6054bQ6).m6705e(f2).m6703c(Collections.singletonList(copyOf)).m6702bT();
    }

    /* renamed from: com.applovin.exoplayer2.e.i.l$a */
    private static final class a {

        /* renamed from: Do */
        private static final byte[] f3474Do = {0, 0, 1};

        /* renamed from: Dp */
        private boolean f3475Dp;

        /* renamed from: Du */
        public int f3476Du;

        /* renamed from: Z */
        private int f3477Z;

        /* renamed from: fR */
        public int f3478fR;

        /* renamed from: tf */
        public byte[] f3479tf;

        public a(int i2) {
            this.f3479tf = new byte[i2];
        }

        /* renamed from: Y */
        public void m4369Y() {
            this.f3475Dp = false;
            this.f3478fR = 0;
            this.f3477Z = 0;
        }

        /* renamed from: B */
        public boolean m4368B(int i2, int i3) {
            int i4 = this.f3477Z;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i2 == 179 || i2 == 181) {
                                this.f3478fR -= i3;
                                this.f3475Dp = false;
                                return true;
                            }
                        } else if ((i2 & PsExtractor.VIDEO_STREAM_MASK) != 32) {
                            C1409q.m6001h("H263Reader", "Unexpected start code value");
                            m4369Y();
                        } else {
                            this.f3476Du = this.f3478fR;
                            this.f3477Z = 4;
                        }
                    } else if (i2 > 31) {
                        C1409q.m6001h("H263Reader", "Unexpected start code value");
                        m4369Y();
                    } else {
                        this.f3477Z = 3;
                    }
                } else if (i2 != 181) {
                    C1409q.m6001h("H263Reader", "Unexpected start code value");
                    m4369Y();
                } else {
                    this.f3477Z = 2;
                }
            } else if (i2 == 176) {
                this.f3477Z = 1;
                this.f3475Dp = true;
            }
            byte[] bArr = f3474Do;
            m4370e(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: e */
        public void m4370e(byte[] bArr, int i2, int i3) {
            if (this.f3475Dp) {
                int i4 = i3 - i2;
                byte[] bArr2 = this.f3479tf;
                int length = bArr2.length;
                int i5 = this.f3478fR;
                if (length < i5 + i4) {
                    this.f3479tf = Arrays.copyOf(bArr2, (i5 + i4) * 2);
                }
                System.arraycopy(bArr, i2, this.f3479tf, this.f3478fR, i4);
                this.f3478fR += i4;
            }
        }
    }

    /* renamed from: com.applovin.exoplayer2.e.i.l$b */
    private static final class b {

        /* renamed from: Da */
        private long f3480Da;

        /* renamed from: Dl */
        private long f3481Dl;

        /* renamed from: Dm */
        private boolean f3482Dm;

        /* renamed from: Dv */
        private boolean f3483Dv;

        /* renamed from: Dw */
        private boolean f3484Dw;

        /* renamed from: Dx */
        private int f3485Dx;

        /* renamed from: Dy */
        private int f3486Dy;

        /* renamed from: wl */
        private final InterfaceC1194x f3487wl;

        public b(InterfaceC1194x interfaceC1194x) {
            this.f3487wl = interfaceC1194x;
        }

        /* renamed from: Y */
        public void m4371Y() {
            this.f3483Dv = false;
            this.f3484Dw = false;
            this.f3482Dm = false;
            this.f3485Dx = -1;
        }

        /* renamed from: g */
        public void m4374g(int i2, long j2) {
            this.f3485Dx = i2;
            this.f3482Dm = false;
            this.f3483Dv = i2 == 182 || i2 == 179;
            this.f3484Dw = i2 == 182;
            this.f3486Dy = 0;
            this.f3480Da = j2;
        }

        /* renamed from: e */
        public void m4373e(byte[] bArr, int i2, int i3) {
            if (this.f3484Dw) {
                int i4 = this.f3486Dy;
                int i5 = (i2 + 1) - i4;
                if (i5 < i3) {
                    this.f3482Dm = ((bArr[i5] & 192) >> 6) == 0;
                    this.f3484Dw = false;
                } else {
                    this.f3486Dy = i4 + (i3 - i2);
                }
            }
        }

        /* renamed from: a */
        public void m4372a(long j2, int i2, boolean z) {
            if (this.f3485Dx == 182 && z && this.f3483Dv) {
                long j3 = this.f3480Da;
                if (j3 != C7963C.TIME_UNSET) {
                    this.f3487wl.mo4058a(j3, this.f3482Dm ? 1 : 0, (int) (j2 - this.f3481Dl), i2, null);
                }
            }
            if (this.f3485Dx != 179) {
                this.f3481Dl = j2;
            }
        }
    }
}
