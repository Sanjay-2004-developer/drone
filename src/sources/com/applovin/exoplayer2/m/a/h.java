package com.applovin.exoplayer2.m.a;

import android.media.MediaFormat;
import com.applovin.exoplayer2.l.af;
import com.applovin.exoplayer2.m.l;
import com.applovin.exoplayer2.v;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
final class h implements a, l {
    private final AtomicBoolean afL;
    private final c afM;
    private final af<Long> afN;
    private final af<e> afO;
    private volatile int afP;
    private int afQ;
    private byte[] afR;

    public void setDefaultStereoMode(int i2) {
        this.afP = i2;
    }

    @Override // com.applovin.exoplayer2.m.l
    public void a(long j2, long j3, v vVar, MediaFormat mediaFormat) {
        this.afN.a(j3, Long.valueOf(j2));
        a(vVar.dI, vVar.dJ, j3);
    }

    @Override // com.applovin.exoplayer2.m.a.a
    public void a(long j2, float[] fArr) {
        this.afM.b(j2, fArr);
    }

    @Override // com.applovin.exoplayer2.m.a.a
    public void cZ() {
        this.afN.clear();
        this.afM.Y();
        this.afL.set(true);
    }

    private void a(byte[] bArr, int i2, long j2) {
        byte[] bArr2 = this.afR;
        int i3 = this.afQ;
        this.afR = bArr;
        if (i2 == -1) {
            i2 = this.afP;
        }
        this.afQ = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.afR)) {
            return;
        }
        byte[] bArr3 = this.afR;
        e m2 = bArr3 != null ? f.m(bArr3, this.afQ) : null;
        if (m2 == null || !g.a(m2)) {
            m2 = e.fT(this.afQ);
        }
        this.afO.a(j2, m2);
    }
}
