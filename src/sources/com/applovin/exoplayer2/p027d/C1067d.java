package com.applovin.exoplayer2.p027d;

import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.common.p025a.AbstractC0973ax;
import com.applovin.exoplayer2.common.p026b.C1002c;
import com.applovin.exoplayer2.p027d.C1066c;
import com.applovin.exoplayer2.p062k.C1372q;
import com.applovin.exoplayer2.p062k.InterfaceC1375t;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.d.d */
/* loaded from: classes.dex */
public final class C1067d implements InterfaceC1072i {

    /* renamed from: eL */
    private C0884ab.d f2678eL;

    /* renamed from: rT */
    private final Object f2679rT = new Object();

    /* renamed from: sY */
    private InterfaceC1071h f2680sY;

    /* renamed from: sZ */
    private InterfaceC1375t.b f2681sZ;

    /* renamed from: ta */
    private String f2682ta;

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1072i
    /* renamed from: a */
    public InterfaceC1071h mo3733a(C0884ab c0884ab) {
        InterfaceC1071h interfaceC1071h;
        C1383a.checkNotNull(c0884ab.f1586ea);
        C0884ab.d dVar = c0884ab.f1586ea.f1641eL;
        if (dVar == null || C1392ai.acV < 18) {
            return InterfaceC1071h.f2697ti;
        }
        synchronized (this.f2679rT) {
            if (!C1392ai.m5926r(dVar, this.f2678eL)) {
                this.f2678eL = dVar;
                this.f2680sY = m3732b(dVar);
            }
            interfaceC1071h = (InterfaceC1071h) C1383a.checkNotNull(this.f2680sY);
        }
        return interfaceC1071h;
    }

    /* renamed from: b */
    private InterfaceC1071h m3732b(C0884ab.d dVar) {
        InterfaceC1375t.b bVar = this.f2681sZ;
        if (bVar == null) {
            bVar = new C1372q.a().m5742aO(this.f2682ta);
        }
        C1079p c1079p = new C1079p(dVar.f1620ez == null ? null : dVar.f1620ez.toString(), dVar.f1616eD, bVar);
        AbstractC0973ax<Map.Entry<String, String>> it = dVar.f1613eA.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            c1079p.m3800c(next.getKey(), next.getValue());
        }
        C1066c m3724a = new C1066c.a().m3723a(dVar.f1619ey, C1078o.f2710tq).m3721K(dVar.f1614eB).m3722L(dVar.f1615eC).m3725e(C1002c.m3595f(dVar.f1617eE)).m3724a(c1079p);
        m3724a.m3717a(0, dVar.m2463bW());
        return m3724a;
    }
}
