package com.applovin.exoplayer2.p027d;

import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p027d.InterfaceC1069f;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p063l.C1383a;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.l */
/* loaded from: classes.dex */
public final class C1075l implements InterfaceC1069f {

    /* renamed from: tl */
    private final InterfaceC1069f.a f2700tl;

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: A */
    public boolean mo3668A(String str) {
        return false;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: P */
    public int mo3669P() {
        return 1;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: a */
    public void mo3670a(InterfaceC1070g.a aVar) {
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: b */
    public void mo3672b(InterfaceC1070g.a aVar) {
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hs */
    public boolean mo3676hs() {
        return false;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hv */
    public InterfaceC0940b mo3679hv() {
        return null;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hw */
    public Map<String, String> mo3680hw() {
        return null;
    }

    public C1075l(InterfaceC1069f.a aVar) {
        this.f2700tl = (InterfaceC1069f.a) C1383a.checkNotNull(aVar);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: ht */
    public InterfaceC1069f.a mo3677ht() {
        return this.f2700tl;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1069f
    /* renamed from: hu */
    public final UUID mo3678hu() {
        return C1253h.f4075aj;
    }
}
