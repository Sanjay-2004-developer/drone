package com.applovin.exoplayer2;

import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1386ac;
import com.applovin.exoplayer2.p063l.InterfaceC1396d;
import com.applovin.exoplayer2.p063l.InterfaceC1411s;

/* renamed from: com.applovin.exoplayer2.m */
/* loaded from: classes.dex */
final class C1419m implements InterfaceC1411s {

    /* renamed from: aX */
    private final C1386ac f5113aX;

    /* renamed from: aY */
    private final a f5114aY;

    /* renamed from: aZ */
    private InterfaceC0900ar f5115aZ;

    /* renamed from: ba */
    private InterfaceC1411s f5116ba;

    /* renamed from: bb */
    private boolean f5117bb = true;

    /* renamed from: bc */
    private boolean f5118bc;

    /* renamed from: com.applovin.exoplayer2.m$a */
    public interface a {
        /* renamed from: b */
        void mo6132b(C0895am c0895am);
    }

    public C1419m(a aVar, InterfaceC1396d interfaceC1396d) {
        this.f5114aY = aVar;
        this.f5113aX = new C1386ac(interfaceC1396d);
    }

    public void start() {
        this.f5118bc = true;
        this.f5113aX.start();
    }

    /* renamed from: W */
    public void m6125W() {
        this.f5118bc = false;
        this.f5113aX.m5800W();
    }

    /* renamed from: d */
    public void m6128d(long j2) {
        this.f5113aX.m5801d(j2);
    }

    /* renamed from: a */
    public void m6126a(InterfaceC0900ar interfaceC0900ar) throws C1446p {
        InterfaceC1411s interfaceC1411s;
        InterfaceC1411s mo2754O = interfaceC0900ar.mo2754O();
        if (mo2754O == null || mo2754O == (interfaceC1411s = this.f5116ba)) {
            return;
        }
        if (interfaceC1411s != null) {
            throw C1446p.m6293a(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f5116ba = mo2754O;
        this.f5115aZ = interfaceC0900ar;
        mo2754O.mo3119a(this.f5113aX.mo3129av());
    }

    /* renamed from: b */
    public void m6127b(InterfaceC0900ar interfaceC0900ar) {
        if (interfaceC0900ar == this.f5115aZ) {
            this.f5116ba = null;
            this.f5115aZ = null;
            this.f5117bb = true;
        }
    }

    /* renamed from: f */
    public long m6129f(boolean z) {
        m6123g(z);
        return mo3128au();
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: au */
    public long mo3128au() {
        if (this.f5117bb) {
            return this.f5113aX.mo3128au();
        }
        return ((InterfaceC1411s) C1383a.checkNotNull(this.f5116ba)).mo3128au();
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: a */
    public void mo3119a(C0895am c0895am) {
        InterfaceC1411s interfaceC1411s = this.f5116ba;
        if (interfaceC1411s != null) {
            interfaceC1411s.mo3119a(c0895am);
            c0895am = this.f5116ba.mo3129av();
        }
        this.f5113aX.mo3119a(c0895am);
    }

    @Override // com.applovin.exoplayer2.p063l.InterfaceC1411s
    /* renamed from: av */
    public C0895am mo3129av() {
        InterfaceC1411s interfaceC1411s = this.f5116ba;
        if (interfaceC1411s != null) {
            return interfaceC1411s.mo3129av();
        }
        return this.f5113aX.mo3129av();
    }

    /* renamed from: g */
    private void m6123g(boolean z) {
        if (m6124h(z)) {
            this.f5117bb = true;
            if (this.f5118bc) {
                this.f5113aX.start();
                return;
            }
            return;
        }
        InterfaceC1411s interfaceC1411s = (InterfaceC1411s) C1383a.checkNotNull(this.f5116ba);
        long mo3128au = interfaceC1411s.mo3128au();
        if (this.f5117bb) {
            if (mo3128au < this.f5113aX.mo3128au()) {
                this.f5113aX.m5800W();
                return;
            } else {
                this.f5117bb = false;
                if (this.f5118bc) {
                    this.f5113aX.start();
                }
            }
        }
        this.f5113aX.m5801d(mo3128au);
        C0895am mo3129av = interfaceC1411s.mo3129av();
        if (mo3129av.equals(this.f5113aX.mo3129av())) {
            return;
        }
        this.f5113aX.mo3119a(mo3129av);
        this.f5114aY.mo6132b(mo3129av);
    }

    /* renamed from: h */
    private boolean m6124h(boolean z) {
        InterfaceC0900ar interfaceC0900ar = this.f5115aZ;
        return interfaceC0900ar == null || interfaceC0900ar.mo2768cR() || (!this.f5115aZ.isReady() && (z || this.f5115aZ.mo2757R()));
    }
}
