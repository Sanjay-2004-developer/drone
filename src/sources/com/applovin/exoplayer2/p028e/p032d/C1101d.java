package com.applovin.exoplayer2.p028e.p032d;

import com.applovin.exoplayer2.p028e.C1193w;
import com.applovin.exoplayer2.p028e.InterfaceC1176j;
import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p028e.InterfaceC1194x;

/* renamed from: com.applovin.exoplayer2.e.d.d */
/* loaded from: classes.dex */
public final class C1101d implements InterfaceC1176j {

    /* renamed from: vG */
    private final InterfaceC1176j f2858vG;

    /* renamed from: wE */
    private final long f2859wE;

    public C1101d(long j2, InterfaceC1176j interfaceC1176j) {
        this.f2859wE = j2;
        this.f2858vG = interfaceC1176j;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1176j
    /* renamed from: y */
    public InterfaceC1194x mo3931y(int i2, int i3) {
        return this.f2858vG.mo3931y(i2, i3);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1176j
    /* renamed from: ig */
    public void mo3930ig() {
        this.f2858vG.mo3930ig();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1176j
    /* renamed from: a */
    public void mo3929a(final InterfaceC1192v interfaceC1192v) {
        this.f2858vG.mo3929a(new InterfaceC1192v() { // from class: com.applovin.exoplayer2.e.d.d.1
            @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
            /* renamed from: hU */
            public boolean mo3829hU() {
                return interfaceC1192v.mo3829hU();
            }

            @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
            /* renamed from: dd */
            public long mo3828dd() {
                return interfaceC1192v.mo3828dd();
            }

            @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
            /* renamed from: ai */
            public InterfaceC1192v.a mo3827ai(long j2) {
                InterfaceC1192v.a mo3827ai = interfaceC1192v.mo3827ai(j2);
                return new InterfaceC1192v.a(new C1193w(mo3827ai.f3733uQ.f3738rJ, mo3827ai.f3733uQ.f3739uc + C1101d.this.f2859wE), new C1193w(mo3827ai.f3734uR.f3738rJ, mo3827ai.f3734uR.f3739uc + C1101d.this.f2859wE));
            }
        });
    }
}
