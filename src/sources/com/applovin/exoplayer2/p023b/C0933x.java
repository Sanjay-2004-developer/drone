package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.b.x */
/* loaded from: classes.dex */
final class C0933x extends AbstractC0921l {

    /* renamed from: ns */
    private int f2215ns;

    /* renamed from: nt */
    private int f2216nt;

    /* renamed from: nu */
    private boolean f2217nu;

    /* renamed from: nv */
    private int f2218nv;

    /* renamed from: nw */
    private byte[] f2219nw = C1392ai.ada;

    /* renamed from: nx */
    private int f2220nx;

    /* renamed from: ny */
    private long f2221ny;

    /* renamed from: o */
    public void m3194o(int i2, int i3) {
        this.f2215ns = i2;
        this.f2216nt = i3;
    }

    /* renamed from: eQ */
    public void m3192eQ() {
        this.f2221ny = 0L;
    }

    /* renamed from: eR */
    public long m3193eR() {
        return this.f2221ny;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: b */
    public InterfaceC0915f.a mo3019b(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        if (aVar.f1989jQ != 2) {
            throw new InterfaceC0915f.b(aVar);
        }
        this.f2217nu = true;
        return (this.f2215ns == 0 && this.f2216nt == 0) ? InterfaceC0915f.a.f1986jP : aVar;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: d */
    public void mo2926d(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        if (i2 == 0) {
            return;
        }
        int min = Math.min(i2, this.f2218nv);
        this.f2221ny += min / this.f2046kO.f1990jR;
        this.f2218nv -= min;
        byteBuffer.position(position + min);
        if (this.f2218nv > 0) {
            return;
        }
        int i3 = i2 - min;
        int length = (this.f2220nx + i3) - this.f2219nw.length;
        ByteBuffer az = m3018az(length);
        int m5912k = C1392ai.m5912k(length, 0, this.f2220nx);
        az.put(this.f2219nw, 0, m5912k);
        int m5912k2 = C1392ai.m5912k(length - m5912k, 0, i3);
        byteBuffer.limit(byteBuffer.position() + m5912k2);
        az.put(byteBuffer);
        byteBuffer.limit(limit);
        int i4 = i3 - m5912k2;
        int i5 = this.f2220nx - m5912k;
        this.f2220nx = i5;
        byte[] bArr = this.f2219nw;
        System.arraycopy(bArr, m5912k, bArr, 0, i5);
        byteBuffer.get(this.f2219nw, this.f2220nx, i4);
        this.f2220nx += i4;
        az.flip();
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l, com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: dH */
    public ByteBuffer mo2928dH() {
        int i2;
        if (super.mo2925cR() && (i2 = this.f2220nx) > 0) {
            m3018az(i2).put(this.f2219nw, 0, this.f2220nx).flip();
            this.f2220nx = 0;
        }
        return super.mo2928dH();
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l, com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: cR */
    public boolean mo2925cR() {
        return super.mo2925cR() && this.f2220nx == 0;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: ef */
    protected void mo3021ef() {
        if (this.f2217nu) {
            if (this.f2220nx > 0) {
                this.f2221ny += r0 / this.f2046kO.f1990jR;
            }
            this.f2220nx = 0;
        }
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: eg */
    protected void mo3022eg() {
        if (this.f2217nu) {
            this.f2217nu = false;
            this.f2219nw = new byte[this.f2216nt * this.f2046kO.f1990jR];
            this.f2218nv = this.f2215ns * this.f2046kO.f1990jR;
        }
        this.f2220nx = 0;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: ad */
    protected void mo3017ad() {
        this.f2219nw = C1392ai.ada;
    }
}
