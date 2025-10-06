package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.a;
import com.applovin.exoplayer2.e.c.d;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* loaded from: classes.dex */
final class a extends d {
    private static final int[] vT = {5512, 11025, 22050, 44100};
    private boolean vJ;
    private boolean vU;
    private int vV;

    public a(x xVar) {
        super(xVar);
    }

    @Override // com.applovin.exoplayer2.e.c.d
    protected boolean e(y yVar) throws d.a {
        if (!this.vU) {
            int po = yVar.po();
            int i2 = (po >> 4) & 15;
            this.vV = i2;
            if (i2 == 2) {
                this.wl.j(new v.a().m(MimeTypes.AUDIO_MPEG).N(1).O(vT[(po >> 2) & 3]).bT());
                this.vJ = true;
            } else if (i2 == 7 || i2 == 8) {
                this.wl.j(new v.a().m(i2 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW).N(1).O(8000).bT());
                this.vJ = true;
            } else if (i2 != 10) {
                throw new d.a("Audio format not supported: " + this.vV);
            }
            this.vU = true;
        } else {
            yVar.fz(1);
        }
        return true;
    }

    @Override // com.applovin.exoplayer2.e.c.d
    protected boolean a(y yVar, long j2) throws ai {
        if (this.vV == 2) {
            int pj = yVar.pj();
            this.wl.c(yVar, pj);
            this.wl.a(j2, 1, pj, 0, null);
            return true;
        }
        int po = yVar.po();
        if (po == 0 && !this.vJ) {
            int pj2 = yVar.pj();
            byte[] bArr = new byte[pj2];
            yVar.r(bArr, 0, pj2);
            a.C0020a b2 = com.applovin.exoplayer2.b.a.b(bArr);
            this.wl.j(new v.a().m(MimeTypes.AUDIO_AAC).k(b2.dw).N(b2.dL).O(b2.js).c(Collections.singletonList(bArr)).bT());
            this.vJ = true;
            return false;
        }
        if (this.vV == 10 && po != 1) {
            return false;
        }
        int pj3 = yVar.pj();
        this.wl.c(yVar, pj3);
        this.wl.a(j2, 1, pj3, 0, null);
        return true;
    }
}
