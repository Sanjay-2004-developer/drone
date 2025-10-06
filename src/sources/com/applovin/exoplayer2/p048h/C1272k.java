package com.applovin.exoplayer2.p048h;

import com.applovin.exoplayer2.C0904av;
import com.applovin.exoplayer2.p048h.InterfaceC1275n;
import com.applovin.exoplayer2.p048h.InterfaceC1277p;
import com.applovin.exoplayer2.p061j.InterfaceC1345d;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.h.k */
/* loaded from: classes.dex */
public final class C1272k implements InterfaceC1275n, InterfaceC1275n.a {

    /* renamed from: KS */
    private InterfaceC1275n.a f4175KS;

    /* renamed from: Lt */
    private final long f4176Lt;

    /* renamed from: Lu */
    private final InterfaceC1357b f4177Lu;

    /* renamed from: Lv */
    private a f4178Lv;

    /* renamed from: Lw */
    private boolean f4179Lw;

    /* renamed from: Lx */
    private long f4180Lx = C7963C.TIME_UNSET;

    /* renamed from: fE */
    public final InterfaceC1277p.a f4181fE;

    /* renamed from: ft */
    private InterfaceC1275n f4182ft;

    /* renamed from: gf */
    private InterfaceC1277p f4183gf;

    /* renamed from: com.applovin.exoplayer2.h.k$a */
    public interface a {
        /* renamed from: a */
        void m4987a(InterfaceC1277p.a aVar, IOException iOException);

        /* renamed from: h */
        void m4988h(InterfaceC1277p.a aVar);
    }

    public C1272k(InterfaceC1277p.a aVar, InterfaceC1357b interfaceC1357b, long j2) {
        this.f4181fE = aVar;
        this.f4177Lu = interfaceC1357b;
        this.f4176Lt = j2;
    }

    /* renamed from: kW */
    public long m4984kW() {
        return this.f4176Lt;
    }

    /* renamed from: aT */
    public void m4981aT(long j2) {
        this.f4180Lx = j2;
    }

    /* renamed from: kX */
    public long m4985kX() {
        return this.f4180Lx;
    }

    /* renamed from: a */
    public void m4980a(InterfaceC1277p interfaceC1277p) {
        C1383a.checkState(this.f4183gf == null);
        this.f4183gf = interfaceC1277p;
    }

    /* renamed from: g */
    public void m4983g(InterfaceC1277p.a aVar) {
        long m4979aU = m4979aU(this.f4176Lt);
        InterfaceC1275n mo4992a = ((InterfaceC1277p) C1383a.checkNotNull(this.f4183gf)).mo4992a(aVar, this.f4177Lu, m4979aU);
        this.f4182ft = mo4992a;
        if (this.f4175KS != null) {
            mo4992a.mo4943a(this, m4979aU);
        }
    }

    /* renamed from: kY */
    public void m4986kY() {
        if (this.f4182ft != null) {
            ((InterfaceC1277p) C1383a.checkNotNull(this.f4183gf)).mo4995f(this.f4182ft);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public void mo4943a(InterfaceC1275n.a aVar, long j2) {
        this.f4175KS = aVar;
        InterfaceC1275n interfaceC1275n = this.f4182ft;
        if (interfaceC1275n != null) {
            interfaceC1275n.mo4943a(this, m4979aU(this.f4176Lt));
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kM */
    public void mo4953kM() throws IOException {
        try {
            InterfaceC1275n interfaceC1275n = this.f4182ft;
            if (interfaceC1275n != null) {
                interfaceC1275n.mo4953kM();
            } else {
                InterfaceC1277p interfaceC1277p = this.f4183gf;
                if (interfaceC1277p != null) {
                    interfaceC1277p.mo4969kS();
                }
            }
        } catch (IOException e2) {
            a aVar = this.f4178Lv;
            if (aVar == null) {
                throw e2;
            }
            if (this.f4179Lw) {
                return;
            }
            this.f4179Lw = true;
            aVar.m4987a(this.f4181fE, e2);
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: cj */
    public C1259ad mo4951cj() {
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4951cj();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public long mo4942a(InterfaceC1345d[] interfaceC1345dArr, boolean[] zArr, InterfaceC1285x[] interfaceC1285xArr, boolean[] zArr2, long j2) {
        long j3;
        long j4 = this.f4180Lx;
        if (j4 == C7963C.TIME_UNSET || j2 != this.f4176Lt) {
            j3 = j2;
        } else {
            this.f4180Lx = C7963C.TIME_UNSET;
            j3 = j4;
        }
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4942a(interfaceC1345dArr, zArr, interfaceC1285xArr, zArr2, j3);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: d */
    public void mo4952d(long j2, boolean z) {
        ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4952d(j2, z);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kN */
    public long mo4954kN() {
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4954kN();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: cg */
    public long mo4949cg() {
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4949cg();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: aQ */
    public long mo4946aQ(long j2) {
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4946aQ(j2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: a */
    public long mo4941a(long j2, C0904av c0904av) {
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4941a(j2, c0904av);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: ch */
    public long mo4950ch() {
        return ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4950ch();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: t */
    public void mo4957t(long j2) {
        ((InterfaceC1275n) C1392ai.m5848R(this.f4182ft)).mo4957t(j2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: aR */
    public boolean mo4947aR(long j2) {
        InterfaceC1275n interfaceC1275n = this.f4182ft;
        return interfaceC1275n != null && interfaceC1275n.mo4947aR(j2);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n
    /* renamed from: kO */
    public boolean mo4955kO() {
        InterfaceC1275n interfaceC1275n = this.f4182ft;
        return interfaceC1275n != null && interfaceC1275n.mo4955kO();
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1286y.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo4945a(InterfaceC1275n interfaceC1275n) {
        ((InterfaceC1275n.a) C1392ai.m5848R(this.f4175KS)).mo4945a((InterfaceC1275n.a) this);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.applovin.exoplayer2.p048h.InterfaceC1275n.a
    /* renamed from: a */
    public void mo4944a(InterfaceC1275n interfaceC1275n) {
        ((InterfaceC1275n.a) C1392ai.m5848R(this.f4175KS)).mo4944a((InterfaceC1275n) this);
        a aVar = this.f4178Lv;
        if (aVar != null) {
            aVar.m4988h(this.f4181fE);
        }
    }

    /* renamed from: aU */
    private long m4979aU(long j2) {
        long j3 = this.f4180Lx;
        return j3 != C7963C.TIME_UNSET ? j3 : j2;
    }
}
