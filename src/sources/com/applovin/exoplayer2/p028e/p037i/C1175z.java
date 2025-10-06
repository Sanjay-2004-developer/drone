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

/* renamed from: com.applovin.exoplayer2.e.i.z */
/* loaded from: classes.dex */
public final class C1175z {

    /* renamed from: CX */
    private final InterfaceC1194x[] f3659CX;

    /* renamed from: zN */
    private final List<C1468v> f3660zN;

    public C1175z(List<C1468v> list) {
        this.f3660zN = list;
        this.f3659CX = new InterfaceC1194x[list.size()];
    }

    /* renamed from: a */
    public void m4451a(InterfaceC1176j interfaceC1176j, InterfaceC1148ad.d dVar) {
        for (int i2 = 0; i2 < this.f3659CX.length; i2++) {
            dVar.m4311jy();
            InterfaceC1194x mo3931y = interfaceC1176j.mo3931y(dVar.m4312jz(), 3);
            C1468v c1468v = this.f3660zN.get(i2);
            String str = c1468v.f5539dz;
            C1383a.checkArgument(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            mo3931y.mo4061j(new C1468v.a().m6706g(c1468v.f5528do != null ? c1468v.f5528do : dVar.m4310jA()).m6711m(str).m6682E(c1468v.f5531dr).m6708j(c1468v.f5530dq).m6696S(c1468v.f5525dQ).m6703c(c1468v.f5510dB).m6702bT());
            this.f3659CX[i2] = mo3931y;
        }
    }

    /* renamed from: a */
    public void m4450a(long j2, C1417y c1417y) {
        C1088b.m3874a(j2, c1417y, this.f3659CX);
    }
}
