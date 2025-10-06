package com.applovin.exoplayer2.p062k;

import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.k.e */
/* loaded from: classes.dex */
public abstract class AbstractC1360e implements InterfaceC1364i {

    /* renamed from: Zn */
    private final boolean f4970Zn;

    /* renamed from: Zo */
    private final ArrayList<InterfaceC1355aa> f4971Zo = new ArrayList<>(1);

    /* renamed from: Zp */
    private int f4972Zp;

    /* renamed from: tw */
    private C1367l f4973tw;

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: kT */
    public /* synthetic */ Map mo4976kT() {
        Map emptyMap;
        emptyMap = Collections.emptyMap();
        return emptyMap;
    }

    protected AbstractC1360e(boolean z) {
        this.f4970Zn = z;
    }

    @Override // com.applovin.exoplayer2.p062k.InterfaceC1364i
    /* renamed from: c */
    public final void mo4975c(InterfaceC1355aa interfaceC1355aa) {
        C1383a.checkNotNull(interfaceC1355aa);
        if (this.f4971Zo.contains(interfaceC1355aa)) {
            return;
        }
        this.f4971Zo.add(interfaceC1355aa);
        this.f4972Zp++;
    }

    /* renamed from: b */
    protected final void m5690b(C1367l c1367l) {
        for (int i2 = 0; i2 < this.f4972Zp; i2++) {
            this.f4971Zo.get(i2).mo5671a(this, c1367l, this.f4970Zn);
        }
    }

    /* renamed from: c */
    protected final void m5691c(C1367l c1367l) {
        this.f4973tw = c1367l;
        for (int i2 = 0; i2 < this.f4972Zp; i2++) {
            this.f4971Zo.get(i2).mo5673b(this, c1367l, this.f4970Zn);
        }
    }

    /* renamed from: fe */
    protected final void m5692fe(int i2) {
        C1367l c1367l = (C1367l) C1392ai.m5848R(this.f4973tw);
        for (int i3 = 0; i3 < this.f4972Zp; i3++) {
            this.f4971Zo.get(i3).mo5672a(this, c1367l, this.f4970Zn, i2);
        }
    }

    /* renamed from: oe */
    protected final void m5693oe() {
        C1367l c1367l = (C1367l) C1392ai.m5848R(this.f4973tw);
        for (int i2 = 0; i2 < this.f4972Zp; i2++) {
            this.f4971Zo.get(i2).mo5674c(this, c1367l, this.f4970Zn);
        }
        this.f4973tw = null;
    }
}
