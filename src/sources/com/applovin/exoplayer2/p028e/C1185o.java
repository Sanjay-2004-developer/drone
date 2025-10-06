package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p028e.InterfaceC1192v;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;

/* renamed from: com.applovin.exoplayer2.e.o */
/* loaded from: classes.dex */
public final class C1185o implements InterfaceC1192v {

    /* renamed from: uA */
    private final long f3707uA;

    /* renamed from: uz */
    private final C1186p f3708uz;

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: hU */
    public boolean mo3829hU() {
        return true;
    }

    public C1185o(C1186p c1186p, long j2) {
        this.f3708uz = c1186p;
        this.f3707uA = j2;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: dd */
    public long mo3828dd() {
        return this.f3708uz.m4502dd();
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1192v
    /* renamed from: ai */
    public InterfaceC1192v.a mo3827ai(long j2) {
        C1383a.m5792N(this.f3708uz.f3720uJ);
        long[] jArr = this.f3708uz.f3720uJ.f3721uK;
        long[] jArr2 = this.f3708uz.f3720uJ.f3722uL;
        int m5853a = C1392ai.m5853a(jArr, this.f3708uz.m4500an(j2), true, false);
        C1193w m4494p = m4494p(m5853a == -1 ? 0L : jArr[m5853a], m5853a != -1 ? jArr2[m5853a] : 0L);
        if (m4494p.f3738rJ == j2 || m5853a == jArr.length - 1) {
            return new InterfaceC1192v.a(m4494p);
        }
        int i2 = m5853a + 1;
        return new InterfaceC1192v.a(m4494p, m4494p(jArr[i2], jArr2[i2]));
    }

    /* renamed from: p */
    private C1193w m4494p(long j2, long j3) {
        return new C1193w((j2 * 1000000) / this.f3708uz.f3709dM, this.f3707uA + j3);
    }
}
