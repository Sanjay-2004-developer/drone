package com.applovin.exoplayer2.p061j;

import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C1446p;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p048h.C1259ad;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p062k.InterfaceC1359d;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.j.j */
/* loaded from: classes.dex */
public abstract class AbstractC1351j {

    /* renamed from: VC */
    private a f4925VC;

    /* renamed from: bO */
    private InterfaceC1359d f4926bO;

    /* renamed from: com.applovin.exoplayer2.j.j$a */
    public interface a {
    }

    /* renamed from: J */
    public abstract void mo5622J(Object obj);

    /* renamed from: a */
    public abstract C1352k mo5623a(InterfaceC0901as[] interfaceC0901asArr, C1259ad c1259ad, InterfaceC1277p.a aVar, AbstractC0935ba abstractC0935ba) throws C1446p;

    /* renamed from: nh */
    public boolean mo5566nh() {
        return false;
    }

    /* renamed from: a */
    public final void m5656a(a aVar, InterfaceC1359d interfaceC1359d) {
        this.f4925VC = aVar;
        this.f4926bO = interfaceC1359d;
    }

    /* renamed from: nq */
    protected final InterfaceC1359d m5657nq() {
        return (InterfaceC1359d) C1383a.checkNotNull(this.f4926bO);
    }
}
