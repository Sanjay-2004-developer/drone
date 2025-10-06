package com.applovin.exoplayer2.p028e.p031c;

import com.applovin.exoplayer2.C0891ai;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0910a;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p031c.AbstractC1095d;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* renamed from: com.applovin.exoplayer2.e.c.a */
/* loaded from: classes.dex */
final class C1092a extends AbstractC1095d {

    /* renamed from: vT */
    private static final int[] f2803vT = {5512, 11025, 22050, 44100};

    /* renamed from: vJ */
    private boolean f2804vJ;

    /* renamed from: vU */
    private boolean f2805vU;

    /* renamed from: vV */
    private int f2806vV;

    public C1092a(InterfaceC1194x interfaceC1194x) {
        super(interfaceC1194x);
    }

    @Override // com.applovin.exoplayer2.p028e.p031c.AbstractC1095d
    /* renamed from: e */
    protected boolean mo3889e(C1417y c1417y) throws AbstractC1095d.a {
        if (!this.f2805vU) {
            int m6098po = c1417y.m6098po();
            int i2 = (m6098po >> 4) & 15;
            this.f2806vV = i2;
            if (i2 == 2) {
                this.f2827wl.mo4061j(new C1468v.a().m6711m(MimeTypes.AUDIO_MPEG).m6691N(1).m6692O(f2803vT[(m6098po >> 2) & 3]).m6702bT());
                this.f2804vJ = true;
            } else if (i2 == 7 || i2 == 8) {
                this.f2827wl.mo4061j(new C1468v.a().m6711m(i2 == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW).m6691N(1).m6692O(8000).m6702bT());
                this.f2804vJ = true;
            } else if (i2 != 10) {
                throw new AbstractC1095d.a("Audio format not supported: " + this.f2806vV);
            }
            this.f2805vU = true;
        } else {
            c1417y.m6078fz(1);
        }
        return true;
    }

    @Override // com.applovin.exoplayer2.p028e.p031c.AbstractC1095d
    /* renamed from: a */
    protected boolean mo3888a(C1417y c1417y, long j2) throws C0891ai {
        if (this.f2806vV == 2) {
            int m6093pj = c1417y.m6093pj();
            this.f2827wl.mo4060c(c1417y, m6093pj);
            this.f2827wl.mo4058a(j2, 1, m6093pj, 0, null);
            return true;
        }
        int m6098po = c1417y.m6098po();
        if (m6098po == 0 && !this.f2804vJ) {
            int m6093pj2 = c1417y.m6093pj();
            byte[] bArr = new byte[m6093pj2];
            c1417y.m6110r(bArr, 0, m6093pj2);
            C0910a.a m2891b = C0910a.m2891b(bArr);
            this.f2827wl.mo4061j(new C1468v.a().m6711m(MimeTypes.AUDIO_AAC).m6709k(m2891b.f1949dw).m6691N(m2891b.f1948dL).m6692O(m2891b.f1950js).m6703c(Collections.singletonList(bArr)).m6702bT());
            this.f2804vJ = true;
            return false;
        }
        if (this.f2806vV == 10 && m6098po != 1) {
            return false;
        }
        int m6093pj3 = c1417y.m6093pj();
        this.f2827wl.mo4060c(c1417y, m6093pj3);
        this.f2827wl.mo4058a(j2, 1, m6093pj3, 0, null);
        return true;
    }
}
