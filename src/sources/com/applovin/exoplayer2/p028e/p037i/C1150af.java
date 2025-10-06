package com.applovin.exoplayer2.p028e.p037i;

import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.p028e.C1088b;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;
import com.applovin.exoplayer2.p028e.p037i.InterfaceC1148ad;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.i.af */
/* loaded from: classes.dex */
final class C1150af {

    /* renamed from: CX */
    private final InterfaceC1194x[] f3355CX;

    /* renamed from: zN */
    private final List<C1468v> f3356zN;

    public C1150af(List<C1468v> list) {
        this.f3356zN = list;
        this.f3355CX = new InterfaceC1194x[list.size()];
    }

    /* renamed from: a */
    public void m4318a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        for (int i2 = 0; i2 < this.f3355CX.length; i2++) {
            dVar.m4311jy();
            InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 3);
            C1468v c1468v = this.f3356zN.get(i2);
            String str = c1468v.f5539dz;
            C1383a.checkArgument(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            mo3931y.mo4061j(new C1468v.a().m6706g(dVar.m4310jA()).m6711m(str).m6682E(c1468v.f5531dr).m6708j(c1468v.f5530dq).m6696S(c1468v.f5525dQ).m6703c(c1468v.f5510dB).m6702bT());
            this.f3355CX[i2] = mo3931y;
        }
    }

    /* renamed from: a */
    public void m4317a(long j2, C1417y c1417y) {
        if (c1417y.m6093pj() < 9) {
            return;
        }
        int m6107px = c1417y.m6107px();
        int m6107px2 = c1417y.m6107px();
        int m6098po = c1417y.m6098po();
        if (m6107px == 434 && m6107px2 == 1195456820 && m6098po == 3) {
            C1088b.m3875b(j2, c1417y, this.f3355CX);
        }
    }
}
