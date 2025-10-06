package com.applovin.exoplayer2.p028e.p032d;

import com.applovin.exoplayer2.p028e.C1187q;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p063l.C1383a;

/* renamed from: com.applovin.exoplayer2.e.d.c */
/* loaded from: classes.dex */
final class C1100c extends C1187q {

    /* renamed from: wE */
    private final long f2857wE;

    public C1100c(InterfaceC1143i interfaceC1143i, long j2) {
        super(interfaceC1143i);
        C1383a.checkArgument(interfaceC1143i.mo3926ie() >= j2);
        this.f2857wE = j2;
    }

    @Override // com.applovin.exoplayer2.p028e.C1187q, com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: ie */
    public long mo3926ie() {
        return super.mo3926ie() - this.f2857wE;
    }

    @Override // com.applovin.exoplayer2.p028e.C1187q, com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: id */
    public long mo3925id() {
        return super.mo3925id() - this.f2857wE;
    }

    @Override // com.applovin.exoplayer2.p028e.C1187q, com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: if */
    public long mo3927if() {
        return super.mo3927if() - this.f2857wE;
    }
}
