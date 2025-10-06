package com.applovin.exoplayer2.e.i;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.a;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f implements j {
    private static final byte[] CH = {73, 68, 51};
    private int Ai;
    private final boolean CI;
    private final com.applovin.exoplayer2.l.x CJ;
    private final com.applovin.exoplayer2.l.y CK;
    private com.applovin.exoplayer2.e.x CL;
    private int CM;
    private boolean CN;
    private boolean CO;
    private int CP;
    private int CQ;
    private int CS;
    private com.applovin.exoplayer2.e.x CT;
    private long CU;
    private String Ct;
    private int Cu;
    private long Cw;
    private int Z;
    private final String dq;
    private long rJ;
    private boolean vJ;
    private com.applovin.exoplayer2.e.x wl;

    public static boolean cu(int i2) {
        return (i2 & 65526) == 65520;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jc() {
    }

    public f(boolean z) {
        this(z, null);
    }

    public f(boolean z, String str) {
        this.CJ = new com.applovin.exoplayer2.l.x(new byte[7]);
        this.CK = new com.applovin.exoplayer2.l.y(Arrays.copyOf(CH, 10));
        jg();
        this.CP = -1;
        this.CQ = -1;
        this.Cw = C.TIME_UNSET;
        this.rJ = C.TIME_UNSET;
        this.CI = z;
        this.dq = str;
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void jb() {
        this.rJ = C.TIME_UNSET;
        jf();
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void a(com.applovin.exoplayer2.e.j jVar, ad.d dVar) {
        dVar.jy();
        this.Ct = dVar.jA();
        com.applovin.exoplayer2.e.x y = jVar.y(dVar.jz(), 1);
        this.wl = y;
        this.CT = y;
        if (this.CI) {
            dVar.jy();
            com.applovin.exoplayer2.e.x y2 = jVar.y(dVar.jz(), 5);
            this.CL = y2;
            y2.j(new v.a().g(dVar.jA()).m(MimeTypes.APPLICATION_ID3).bT());
            return;
        }
        this.CL = new com.applovin.exoplayer2.e.g();
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void e(long j2, int i2) {
        if (j2 != C.TIME_UNSET) {
            this.rJ = j2;
        }
    }

    @Override // com.applovin.exoplayer2.e.i.j
    public void K(com.applovin.exoplayer2.l.y yVar) throws ai {
        jm();
        while (yVar.pj() > 0) {
            int i2 = this.Z;
            if (i2 == 0) {
                M(yVar);
            } else if (i2 == 1) {
                N(yVar);
            } else if (i2 != 2) {
                if (i2 == 3) {
                    if (a(yVar, this.CJ.tf, this.CN ? 7 : 5)) {
                        jl();
                    }
                } else if (i2 == 4) {
                    O(yVar);
                } else {
                    throw new IllegalStateException();
                }
            } else if (a(yVar, this.CK.hO(), 10)) {
                jk();
            }
        }
    }

    public long je() {
        return this.Cw;
    }

    private void jf() {
        this.CO = false;
        jg();
    }

    private boolean a(com.applovin.exoplayer2.l.y yVar, byte[] bArr, int i2) {
        int min = Math.min(yVar.pj(), i2 - this.Cu);
        yVar.r(bArr, this.Cu, min);
        int i3 = this.Cu + min;
        this.Cu = i3;
        return i3 == i2;
    }

    private void jg() {
        this.Z = 0;
        this.Cu = 0;
        this.CM = 256;
    }

    private void jh() {
        this.Z = 2;
        this.Cu = CH.length;
        this.Ai = 0;
        this.CK.fx(0);
    }

    private void a(com.applovin.exoplayer2.e.x xVar, long j2, int i2, int i3) {
        this.Z = 4;
        this.Cu = i2;
        this.CT = xVar;
        this.CU = j2;
        this.Ai = i3;
    }

    private void ji() {
        this.Z = 3;
        this.Cu = 0;
    }

    private void jj() {
        this.Z = 1;
        this.Cu = 0;
    }

    private void M(com.applovin.exoplayer2.l.y yVar) {
        byte[] hO = yVar.hO();
        int il = yVar.il();
        int pk = yVar.pk();
        while (il < pk) {
            int i2 = il + 1;
            int i3 = hO[il] & 255;
            if (this.CM == 512 && a((byte) -1, (byte) i3) && (this.CO || n(yVar, i2 - 2))) {
                this.CS = (i3 & 8) >> 3;
                this.CN = (i3 & 1) == 0;
                if (!this.CO) {
                    jj();
                } else {
                    ji();
                }
                yVar.fx(i2);
                return;
            }
            int i4 = this.CM;
            int i5 = i3 | i4;
            if (i5 == 329) {
                this.CM = 768;
            } else if (i5 == 511) {
                this.CM = 512;
            } else if (i5 == 836) {
                this.CM = 1024;
            } else if (i5 == 1075) {
                jh();
                yVar.fx(i2);
                return;
            } else if (i4 != 256) {
                this.CM = 256;
                i2--;
            }
            il = i2;
        }
        yVar.fx(il);
    }

    private void N(com.applovin.exoplayer2.l.y yVar) {
        if (yVar.pj() == 0) {
            return;
        }
        this.CJ.tf[0] = yVar.hO()[yVar.il()];
        this.CJ.fx(2);
        int bQ = this.CJ.bQ(4);
        int i2 = this.CQ;
        if (i2 != -1 && bQ != i2) {
            jf();
            return;
        }
        if (!this.CO) {
            this.CO = true;
            this.CP = this.CS;
            this.CQ = bQ;
        }
        ji();
    }

    private boolean n(com.applovin.exoplayer2.l.y yVar, int i2) {
        yVar.fx(i2 + 1);
        if (!b(yVar, this.CJ.tf, 1)) {
            return false;
        }
        this.CJ.fx(4);
        int bQ = this.CJ.bQ(1);
        int i3 = this.CP;
        if (i3 != -1 && bQ != i3) {
            return false;
        }
        if (this.CQ != -1) {
            if (!b(yVar, this.CJ.tf, 1)) {
                return true;
            }
            this.CJ.fx(2);
            if (this.CJ.bQ(4) != this.CQ) {
                return false;
            }
            yVar.fx(i2 + 2);
        }
        if (!b(yVar, this.CJ.tf, 4)) {
            return true;
        }
        this.CJ.fx(14);
        int bQ2 = this.CJ.bQ(13);
        if (bQ2 < 7) {
            return false;
        }
        byte[] hO = yVar.hO();
        int pk = yVar.pk();
        int i4 = i2 + bQ2;
        if (i4 >= pk) {
            return true;
        }
        byte b2 = hO[i4];
        if (b2 == -1) {
            int i5 = i4 + 1;
            if (i5 == pk) {
                return true;
            }
            return a((byte) -1, hO[i5]) && ((hO[i5] & 8) >> 3) == bQ;
        }
        if (b2 != 73) {
            return false;
        }
        int i6 = i4 + 1;
        if (i6 == pk) {
            return true;
        }
        if (hO[i6] != 68) {
            return false;
        }
        int i7 = i4 + 2;
        return i7 == pk || hO[i7] == 51;
    }

    private boolean a(byte b2, byte b3) {
        return cu(((b2 & 255) << 8) | (b3 & 255));
    }

    private boolean b(com.applovin.exoplayer2.l.y yVar, byte[] bArr, int i2) {
        if (yVar.pj() < i2) {
            return false;
        }
        yVar.r(bArr, 0, i2);
        return true;
    }

    private void jk() {
        this.CL.c(this.CK, 10);
        this.CK.fx(6);
        a(this.CL, 0L, 10, this.CK.pC() + 10);
    }

    private void jl() throws ai {
        this.CJ.fx(0);
        if (!this.vJ) {
            int bQ = this.CJ.bQ(2) + 1;
            if (bQ != 2) {
                com.applovin.exoplayer2.l.q.h("AdtsReader", "Detected audio object type: " + bQ + ", but assuming AAC LC.");
                bQ = 2;
            }
            this.CJ.bR(5);
            byte[] b2 = com.applovin.exoplayer2.b.a.b(bQ, this.CQ, this.CJ.bQ(3));
            a.C0020a b3 = com.applovin.exoplayer2.b.a.b(b2);
            com.applovin.exoplayer2.v bT = new v.a().g(this.Ct).m(MimeTypes.AUDIO_AAC).k(b3.dw).N(b3.dL).O(b3.js).c(Collections.singletonList(b2)).j(this.dq).bT();
            this.Cw = 1024000000 / bT.dM;
            this.wl.j(bT);
            this.vJ = true;
        } else {
            this.CJ.bR(10);
        }
        this.CJ.bR(4);
        int bQ2 = (this.CJ.bQ(13) - 2) - 5;
        if (this.CN) {
            bQ2 -= 2;
        }
        a(this.wl, this.Cw, 0, bQ2);
    }

    private void O(com.applovin.exoplayer2.l.y yVar) {
        int min = Math.min(yVar.pj(), this.Ai - this.Cu);
        this.CT.c(yVar, min);
        int i2 = this.Cu + min;
        this.Cu = i2;
        int i3 = this.Ai;
        if (i2 == i3) {
            long j2 = this.rJ;
            if (j2 != C.TIME_UNSET) {
                this.CT.a(j2, 1, i3, 0, null);
                this.rJ += this.CU;
            }
            jg();
        }
    }

    private void jm() {
        com.applovin.exoplayer2.l.a.checkNotNull(this.wl);
        com.applovin.exoplayer2.l.ai.R(this.CT);
        com.applovin.exoplayer2.l.ai.R(this.CL);
    }
}
