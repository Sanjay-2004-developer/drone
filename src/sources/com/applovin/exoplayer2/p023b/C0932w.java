package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.applovin.exoplayer2.b.w */
/* loaded from: classes.dex */
public final class C0932w implements InterfaceC0915f {

    /* renamed from: kS */
    private ByteBuffer f2206kS;

    /* renamed from: kT */
    private ByteBuffer f2207kT;

    /* renamed from: kU */
    private boolean f2208kU;

    /* renamed from: nm */
    private int f2209nm;

    /* renamed from: nn */
    private boolean f2210nn;

    /* renamed from: no */
    private C0931v f2211no;

    /* renamed from: np */
    private ShortBuffer f2212np;

    /* renamed from: nq */
    private long f2213nq;

    /* renamed from: nr */
    private long f2214nr;

    /* renamed from: gD */
    private float f2200gD = 1.0f;

    /* renamed from: gE */
    private float f2201gE = 1.0f;

    /* renamed from: kQ */
    private InterfaceC0915f.a f2204kQ = InterfaceC0915f.a.f1986jP;

    /* renamed from: kR */
    private InterfaceC0915f.a f2205kR = InterfaceC0915f.a.f1986jP;

    /* renamed from: kO */
    private InterfaceC0915f.a f2202kO = InterfaceC0915f.a.f1986jP;

    /* renamed from: kP */
    private InterfaceC0915f.a f2203kP = InterfaceC0915f.a.f1986jP;

    public C0932w() {
        ByteBuffer byteBuffer = f1985jO;
        this.f2206kS = byteBuffer;
        this.f2212np = byteBuffer.asShortBuffer();
        this.f2207kT = f1985jO;
        this.f2209nm = -1;
    }

    /* renamed from: l */
    public void m3190l(float f2) {
        if (this.f2200gD != f2) {
            this.f2200gD = f2;
            this.f2210nn = true;
        }
    }

    /* renamed from: m */
    public void m3191m(float f2) {
        if (this.f2201gE != f2) {
            this.f2201gE = f2;
            this.f2210nn = true;
        }
    }

    /* renamed from: U */
    public long m3189U(long j2) {
        if (this.f2214nr >= 1024) {
            long m3187eN = this.f2213nq - ((C0931v) C1383a.checkNotNull(this.f2211no)).m3187eN();
            if (this.f2203kP.f1988dM == this.f2202kO.f1988dM) {
                return C1392ai.m5898e(j2, m3187eN, this.f2214nr);
            }
            return C1392ai.m5898e(j2, m3187eN * this.f2203kP.f1988dM, this.f2214nr * this.f2202kO.f1988dM);
        }
        return (long) (this.f2200gD * j2);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: a */
    public InterfaceC0915f.a mo2924a(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        if (aVar.f1989jQ != 2) {
            throw new InterfaceC0915f.b(aVar);
        }
        int i2 = this.f2209nm;
        if (i2 == -1) {
            i2 = aVar.f1988dM;
        }
        this.f2204kQ = aVar;
        InterfaceC0915f.a aVar2 = new InterfaceC0915f.a(i2, aVar.f1987dL, 2);
        this.f2205kR = aVar2;
        this.f2210nn = true;
        return aVar2;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    public boolean isActive() {
        return this.f2205kR.f1988dM != -1 && (Math.abs(this.f2200gD - 1.0f) >= 1.0E-4f || Math.abs(this.f2201gE - 1.0f) >= 1.0E-4f || this.f2205kR.f1988dM != this.f2204kQ.f1988dM);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: d */
    public void mo2926d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C0931v c0931v = (C0931v) C1383a.checkNotNull(this.f2211no);
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f2213nq += remaining;
            c0931v.m3183a(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dG */
    public void mo2927dG() {
        C0931v c0931v = this.f2211no;
        if (c0931v != null) {
            c0931v.m3185dG();
        }
        this.f2208kU = true;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dH */
    public ByteBuffer mo2928dH() {
        int m3188eO;
        C0931v c0931v = this.f2211no;
        if (c0931v != null && (m3188eO = c0931v.m3188eO()) > 0) {
            if (this.f2206kS.capacity() < m3188eO) {
                ByteBuffer order = ByteBuffer.allocateDirect(m3188eO).order(ByteOrder.nativeOrder());
                this.f2206kS = order;
                this.f2212np = order.asShortBuffer();
            } else {
                this.f2206kS.clear();
                this.f2212np.clear();
            }
            c0931v.m3184b(this.f2212np);
            this.f2214nr += m3188eO;
            this.f2206kS.limit(m3188eO);
            this.f2207kT = this.f2206kS;
        }
        ByteBuffer byteBuffer = this.f2207kT;
        this.f2207kT = f1985jO;
        return byteBuffer;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: cR */
    public boolean mo2925cR() {
        C0931v c0931v;
        return this.f2208kU && ((c0931v = this.f2211no) == null || c0931v.m3188eO() == 0);
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dI */
    public void mo2929dI() {
        if (isActive()) {
            InterfaceC0915f.a aVar = this.f2204kQ;
            this.f2202kO = aVar;
            this.f2203kP = this.f2205kR;
            if (this.f2210nn) {
                this.f2211no = new C0931v(aVar.f1988dM, this.f2202kO.f1987dL, this.f2200gD, this.f2201gE, this.f2203kP.f1988dM);
            } else {
                C0931v c0931v = this.f2211no;
                if (c0931v != null) {
                    c0931v.m3186dI();
                }
            }
        }
        this.f2207kT = f1985jO;
        this.f2213nq = 0L;
        this.f2214nr = 0L;
        this.f2208kU = false;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: Y */
    public void mo2923Y() {
        this.f2200gD = 1.0f;
        this.f2201gE = 1.0f;
        this.f2204kQ = InterfaceC0915f.a.f1986jP;
        this.f2205kR = InterfaceC0915f.a.f1986jP;
        this.f2202kO = InterfaceC0915f.a.f1986jP;
        this.f2203kP = InterfaceC0915f.a.f1986jP;
        ByteBuffer byteBuffer = f1985jO;
        this.f2206kS = byteBuffer;
        this.f2212np = byteBuffer.asShortBuffer();
        this.f2207kT = f1985jO;
        this.f2209nm = -1;
        this.f2210nn = false;
        this.f2211no = null;
        this.f2213nq = 0L;
        this.f2214nr = 0L;
        this.f2208kU = false;
    }
}
