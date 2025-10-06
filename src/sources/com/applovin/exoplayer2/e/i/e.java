package com.applovin.exoplayer2.e.i;

import android.net.Uri;
import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.e.i.ad;
import com.applovin.exoplayer2.e.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes.dex */
public final class e implements com.applovin.exoplayer2.e.h {
    public static final com.applovin.exoplayer2.e.l vq = new com.applovin.exoplayer2.e.l() { // from class: com.applovin.exoplayer2.e.i.e$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.e.l
        public /* synthetic */ com.applovin.exoplayer2.e.h[] a(Uri uri, Map map) {
            com.applovin.exoplayer2.e.h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.e.l
        public final com.applovin.exoplayer2.e.h[] createExtractors() {
            com.applovin.exoplayer2.e.h[] ih;
            ih = e.ih();
            return ih;
        }
    };
    private final f CA;
    private final com.applovin.exoplayer2.l.y CB;
    private final com.applovin.exoplayer2.l.x CC;
    private long CD;
    private long CE;
    private int CF;
    private boolean CG;
    private boolean Cq;
    private final int jF;
    private final com.applovin.exoplayer2.l.y uO;
    private boolean vB;
    private com.applovin.exoplayer2.e.j vG;

    @Override // com.applovin.exoplayer2.e.h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.applovin.exoplayer2.e.h[] ih() {
        return new com.applovin.exoplayer2.e.h[]{new e()};
    }

    public e() {
        this(0);
    }

    public e(int i2) {
        this.jF = (i2 & 2) != 0 ? i2 | 1 : i2;
        this.CA = new f(true);
        this.CB = new com.applovin.exoplayer2.l.y(2048);
        this.CF = -1;
        this.CE = -1L;
        com.applovin.exoplayer2.l.y yVar = new com.applovin.exoplayer2.l.y(10);
        this.uO = yVar;
        this.CC = new com.applovin.exoplayer2.l.x(yVar.hO());
    }

    @Override // com.applovin.exoplayer2.e.h
    public boolean a(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int W = W(iVar);
        int i2 = W;
        int i3 = 0;
        int i4 = 0;
        do {
            iVar.c(this.uO.hO(), 0, 2);
            this.uO.fx(0);
            if (f.cu(this.uO.pp())) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                iVar.c(this.uO.hO(), 0, 4);
                this.CC.fx(14);
                int bQ = this.CC.bQ(13);
                if (bQ <= 6) {
                    i2++;
                    iVar.ic();
                    iVar.bI(i2);
                } else {
                    iVar.bI(bQ - 6);
                    i4 += bQ;
                }
            } else {
                i2++;
                iVar.ic();
                iVar.bI(i2);
            }
            i3 = 0;
            i4 = 0;
        } while (i2 - W < 8192);
        return false;
    }

    @Override // com.applovin.exoplayer2.e.h
    public void a(com.applovin.exoplayer2.e.j jVar) {
        this.vG = jVar;
        this.CA.a(jVar, new ad.d(0, 1));
        jVar.ig();
    }

    @Override // com.applovin.exoplayer2.e.h
    public void o(long j2, long j3) {
        this.Cq = false;
        this.CA.jb();
        this.CD = j3;
    }

    @Override // com.applovin.exoplayer2.e.h
    public int b(com.applovin.exoplayer2.e.i iVar, com.applovin.exoplayer2.e.u uVar) throws IOException {
        com.applovin.exoplayer2.l.a.N(this.vG);
        long mo123if = iVar.mo123if();
        int i2 = this.jF;
        if (((i2 & 2) == 0 && ((i2 & 1) == 0 || mo123if == -1)) ? false : true) {
            X(iVar);
        }
        int read = iVar.read(this.CB.hO(), 0, 2048);
        boolean z = read == -1;
        c(mo123if, z);
        if (z) {
            return -1;
        }
        this.CB.fx(0);
        this.CB.fA(read);
        if (!this.Cq) {
            this.CA.e(this.CD, 4);
            this.Cq = true;
        }
        this.CA.K(this.CB);
        return 0;
    }

    private int W(com.applovin.exoplayer2.e.i iVar) throws IOException {
        int i2 = 0;
        while (true) {
            iVar.c(this.uO.hO(), 0, 10);
            this.uO.fx(0);
            if (this.uO.pt() != 4801587) {
                break;
            }
            this.uO.fz(3);
            int pC = this.uO.pC();
            i2 += pC + 10;
            iVar.bI(pC);
        }
        iVar.ic();
        iVar.bI(i2);
        if (this.CE == -1) {
            this.CE = i2;
        }
        return i2;
    }

    private void c(long j2, boolean z) {
        if (this.vB) {
            return;
        }
        boolean z2 = (this.jF & 1) != 0 && this.CF > 0;
        if (z2 && this.CA.je() == C.TIME_UNSET && !z) {
            return;
        }
        if (z2 && this.CA.je() != C.TIME_UNSET) {
            this.vG.a(b(j2, (this.jF & 2) != 0));
        } else {
            this.vG.a(new v.b(C.TIME_UNSET));
        }
        this.vB = true;
    }

    private void X(com.applovin.exoplayer2.e.i iVar) throws IOException {
        if (this.CG) {
            return;
        }
        this.CF = -1;
        iVar.ic();
        long j2 = 0;
        if (iVar.ie() == 0) {
            W(iVar);
        }
        int i2 = 0;
        int i3 = 0;
        while (iVar.b(this.uO.hO(), 0, 2, true)) {
            try {
                this.uO.fx(0);
                if (!f.cu(this.uO.pp())) {
                    break;
                }
                if (!iVar.b(this.uO.hO(), 0, 4, true)) {
                    break;
                }
                this.CC.fx(14);
                int bQ = this.CC.bQ(13);
                if (bQ <= 6) {
                    this.CG = true;
                    throw ai.c("Malformed ADTS stream", null);
                }
                j2 += bQ;
                i3++;
                if (i3 != 1000 && iVar.j(bQ - 6, true)) {
                }
                break;
            } catch (EOFException unused) {
            }
        }
        i2 = i3;
        iVar.ic();
        if (i2 > 0) {
            this.CF = (int) (j2 / i2);
        } else {
            this.CF = -1;
        }
        this.CG = true;
    }

    private com.applovin.exoplayer2.e.v b(long j2, boolean z) {
        return new com.applovin.exoplayer2.e.d(j2, this.CE, d(this.CF, this.CA.je()), this.CF, z);
    }

    private static int d(int i2, long j2) {
        return (int) (((i2 * 8) * 1000000) / j2);
    }
}
