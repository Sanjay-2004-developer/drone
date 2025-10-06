package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.p045e.C1233g;
import com.applovin.exoplayer2.p063l.C1417y;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.e.s */
/* loaded from: classes.dex */
public final class C1189s {

    /* renamed from: uO */
    private final C1417y f3727uO = new C1417y(10);

    /* renamed from: a */
    public C1212a m4510a(InterfaceC1143i interfaceC1143i, C1233g.a aVar) throws IOException {
        C1212a c1212a = null;
        int i2 = 0;
        while (true) {
            try {
                interfaceC1143i.mo3951c(this.f3727uO.m6079hO(), 0, 10);
                this.f3727uO.m6077fx(0);
                if (this.f3727uO.m6103pt() != 4801587) {
                    break;
                }
                this.f3727uO.m6078fz(3);
                int m6084pC = this.f3727uO.m6084pC();
                int i3 = m6084pC + 10;
                if (c1212a == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(this.f3727uO.m6079hO(), 0, bArr, 0, 10);
                    interfaceC1143i.mo3951c(bArr, 10, m6084pC);
                    c1212a = new C1233g(aVar).m4819f(bArr, i3);
                } else {
                    interfaceC1143i.mo3950bI(m6084pC);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        interfaceC1143i.mo3953ic();
        interfaceC1143i.mo3950bI(i2);
        return c1212a;
    }
}
