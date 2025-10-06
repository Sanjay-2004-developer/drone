package com.applovin.exoplayer2.p064m.p065a;

import android.media.MediaFormat;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p063l.C1389af;
import com.applovin.exoplayer2.p064m.InterfaceC1440l;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.exoplayer2.m.a.h */
/* loaded from: classes.dex */
final class C1428h implements InterfaceC1421a, InterfaceC1440l {
    private final AtomicBoolean afL;
    private final C1423c afM;
    private final C1389af<Long> afN;
    private final C1389af<C1425e> afO;
    private volatile int afP;
    private int afQ;
    private byte[] afR;

    public void setDefaultStereoMode(int i2) {
        this.afP = i2;
    }

    @Override // com.applovin.exoplayer2.p064m.InterfaceC1440l
    /* renamed from: a */
    public void mo2870a(long j2, long j3, C1468v c1468v, MediaFormat mediaFormat) {
        this.afN.m5828a(j3, Long.valueOf(j2));
        m6156a(c1468v.f5517dI, c1468v.f5518dJ, j3);
    }

    @Override // com.applovin.exoplayer2.p064m.p065a.InterfaceC1421a
    /* renamed from: a */
    public void mo2871a(long j2, float[] fArr) {
        this.afM.m6137b(j2, fArr);
    }

    @Override // com.applovin.exoplayer2.p064m.p065a.InterfaceC1421a
    /* renamed from: cZ */
    public void mo2872cZ() {
        this.afN.clear();
        this.afM.m6136Y();
        this.afL.set(true);
    }

    /* renamed from: a */
    private void m6156a(byte[] bArr, int i2, long j2) {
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
        C1425e m6154m = bArr3 != null ? C1426f.m6154m(bArr3, this.afQ) : null;
        if (m6154m == null || !C1427g.m6155a(m6154m)) {
            m6154m = C1425e.m6145fT(this.afQ);
        }
        this.afO.m5828a(j2, m6154m);
    }
}
