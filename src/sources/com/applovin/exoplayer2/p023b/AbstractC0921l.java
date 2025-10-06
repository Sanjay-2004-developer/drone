package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.applovin.exoplayer2.b.l */
/* loaded from: classes.dex */
public abstract class AbstractC0921l implements InterfaceC0915f {

    /* renamed from: kU */
    private boolean f2052kU;

    /* renamed from: kS */
    private ByteBuffer f2050kS = f1985jO;

    /* renamed from: kT */
    private ByteBuffer f2051kT = f1985jO;

    /* renamed from: kQ */
    private InterfaceC0915f.a f2048kQ = InterfaceC0915f.a.f1986jP;

    /* renamed from: kR */
    private InterfaceC0915f.a f2049kR = InterfaceC0915f.a.f1986jP;

    /* renamed from: kO */
    protected InterfaceC0915f.a f2046kO = InterfaceC0915f.a.f1986jP;

    /* renamed from: kP */
    protected InterfaceC0915f.a f2047kP = InterfaceC0915f.a.f1986jP;

    /* renamed from: ad */
    protected void mo3017ad() {
    }

    /* renamed from: ef */
    protected void mo3021ef() {
    }

    /* renamed from: eg */
    protected void mo3022eg() {
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: a */
    public final InterfaceC0915f.a mo2924a(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        this.f2048kQ = aVar;
        this.f2049kR = mo3019b(aVar);
        return isActive() ? this.f2049kR : InterfaceC0915f.a.f1986jP;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    public boolean isActive() {
        return this.f2049kR != InterfaceC0915f.a.f1986jP;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dG */
    public final void mo2927dG() {
        this.f2052kU = true;
        mo3021ef();
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dH */
    public ByteBuffer mo2928dH() {
        ByteBuffer byteBuffer = this.f2051kT;
        this.f2051kT = f1985jO;
        return byteBuffer;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: cR */
    public boolean mo2925cR() {
        return this.f2052kU && this.f2051kT == f1985jO;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dI */
    public final void mo2929dI() {
        this.f2051kT = f1985jO;
        this.f2052kU = false;
        this.f2046kO = this.f2048kQ;
        this.f2047kP = this.f2049kR;
        mo3022eg();
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: Y */
    public final void mo2923Y() {
        mo2929dI();
        this.f2050kS = f1985jO;
        this.f2048kQ = InterfaceC0915f.a.f1986jP;
        this.f2049kR = InterfaceC0915f.a.f1986jP;
        this.f2046kO = InterfaceC0915f.a.f1986jP;
        this.f2047kP = InterfaceC0915f.a.f1986jP;
        mo3017ad();
    }

    /* renamed from: az */
    protected final ByteBuffer m3018az(int i2) {
        if (this.f2050kS.capacity() < i2) {
            this.f2050kS = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
        } else {
            this.f2050kS.clear();
        }
        ByteBuffer byteBuffer = this.f2050kS;
        this.f2051kT = byteBuffer;
        return byteBuffer;
    }

    /* renamed from: ee */
    protected final boolean m3020ee() {
        return this.f2051kT.hasRemaining();
    }

    /* renamed from: b */
    protected InterfaceC0915f.a mo3019b(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        return InterfaceC0915f.a.f1986jP;
    }
}
