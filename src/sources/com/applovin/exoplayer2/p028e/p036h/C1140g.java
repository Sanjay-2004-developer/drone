package com.applovin.exoplayer2.p028e.p036h;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p023b.C0928s;
import com.applovin.exoplayer2.p028e.p036h.AbstractC1141h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import okio.Utf8;

/* renamed from: com.applovin.exoplayer2.e.h.g */
/* loaded from: classes.dex */
final class C1140g extends AbstractC1141h {

    /* renamed from: BW */
    private static final byte[] f3272BW = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: BX */
    private boolean f3273BX;

    C1140g() {
    }

    /* renamed from: F */
    public static boolean m4253F(C1417y c1417y) {
        int m6093pj = c1417y.m6093pj();
        byte[] bArr = f3272BW;
        if (m6093pj < bArr.length) {
            return false;
        }
        byte[] bArr2 = new byte[bArr.length];
        c1417y.m6110r(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: e */
    protected void mo4237e(boolean z) {
        super.mo4237e(z);
        if (z) {
            this.f3273BX = false;
        }
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: G */
    protected long mo4235G(C1417y c1417y) {
        return m4260aF(m4252B(c1417y.m6079hO()));
    }

    @Override // com.applovin.exoplayer2.p028e.p036h.AbstractC1141h
    /* renamed from: a */
    protected boolean mo4236a(C1417y c1417y, long j2, AbstractC1141h.a aVar) {
        if (!this.f3273BX) {
            byte[] copyOf = Arrays.copyOf(c1417y.m6079hO(), c1417y.m6094pk());
            aVar.f3288dU = new C1468v.a().m6711m(MimeTypes.AUDIO_OPUS).m6691N(C0928s.m3153i(copyOf)).m6692O(48000).m6703c(C0928s.m3154j(copyOf)).m6702bT();
            this.f3273BX = true;
            return true;
        }
        C1383a.checkNotNull(aVar.f3288dU);
        boolean z = c1417y.m6107px() == 1332770163;
        c1417y.m6077fx(0);
        return z;
    }

    /* renamed from: B */
    private long m4252B(byte[] bArr) {
        int i2;
        int i3 = bArr[0] & 255;
        int i4 = i3 & 3;
        if (i4 != 0) {
            i2 = 2;
            if (i4 != 1 && i4 != 2) {
                i2 = bArr[1] & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i2 = 1;
        }
        int i5 = i3 >> 3;
        return i2 * (i5 >= 16 ? 2500 << r1 : i5 >= 12 ? 10000 << (r1 & 1) : (i5 & 3) == 3 ? 60000 : 10000 << r1);
    }
}
