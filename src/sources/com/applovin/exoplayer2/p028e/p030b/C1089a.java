package com.applovin.exoplayer2.p028e.p030b;

import com.applovin.exoplayer2.p028e.AbstractC1086a;
import com.applovin.exoplayer2.p028e.C1183m;
import com.applovin.exoplayer2.p028e.C1186p;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import java.io.IOException;
import java.util.Objects;

/* renamed from: com.applovin.exoplayer2.e.b.a */
/* loaded from: classes.dex */
final class C1089a extends AbstractC1086a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1089a(final C1186p c1186p, int i2, long j2, long j3) {
        super(new AbstractC1086a.d() { // from class: com.applovin.exoplayer2.e.b.a$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.d
            public final long timeUsToTargetTime(long j4) {
                return C1186p.this.m4500an(j4);
            }
        }, new a(c1186p, i2), c1186p.m4502dd(), 0L, c1186p.f3719uI, j2, j3, c1186p.m4505ii(), Math.max(6, c1186p.f3714uD));
        Objects.requireNonNull(c1186p);
    }

    /* renamed from: com.applovin.exoplayer2.e.b.a$a */
    private static final class a implements AbstractC1086a.f {

        /* renamed from: uz */
        private final C1186p f2779uz;

        /* renamed from: vK */
        private final int f2780vK;

        /* renamed from: vL */
        private final C1183m.a f2781vL;

        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.f
        /* renamed from: ib */
        public /* synthetic */ void mo3872ib() {
            AbstractC1086a.f.CC.$default$ib(this);
        }

        private a(C1186p c1186p, int i2) {
            this.f2779uz = c1186p;
            this.f2780vK = i2;
            this.f2781vL = new C1183m.a();
        }

        @Override // com.applovin.exoplayer2.p028e.AbstractC1086a.f
        /* renamed from: b */
        public AbstractC1086a.e mo3871b(InterfaceC1143i interfaceC1143i, long j2) throws IOException {
            long mo3926ie = interfaceC1143i.mo3926ie();
            long m3876i = m3876i(interfaceC1143i);
            long mo3925id = interfaceC1143i.mo3925id();
            interfaceC1143i.mo3950bI(Math.max(6, this.f2779uz.f3714uD));
            long m3876i2 = m3876i(interfaceC1143i);
            long mo3925id2 = interfaceC1143i.mo3925id();
            if (m3876i <= j2 && m3876i2 > j2) {
                return AbstractC1086a.e.m3866aj(mo3925id);
            }
            if (m3876i2 <= j2) {
                return AbstractC1086a.e.m3870n(m3876i2, mo3925id2);
            }
            return AbstractC1086a.e.m3869m(m3876i, mo3926ie);
        }

        /* renamed from: i */
        private long m3876i(InterfaceC1143i interfaceC1143i) throws IOException {
            while (interfaceC1143i.mo3925id() < interfaceC1143i.mo3927if() - 6 && !C1183m.m4476a(interfaceC1143i, this.f2779uz, this.f2780vK, this.f2781vL)) {
                interfaceC1143i.mo3950bI(1);
            }
            if (interfaceC1143i.mo3925id() >= interfaceC1143i.mo3927if() - 6) {
                interfaceC1143i.mo3950bI((int) (interfaceC1143i.mo3927if() - interfaceC1143i.mo3925id()));
                return this.f2779uz.f3719uI;
            }
            return this.f2781vL.f3705uy;
        }
    }
}
