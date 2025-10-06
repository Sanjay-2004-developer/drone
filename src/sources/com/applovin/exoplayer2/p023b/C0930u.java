package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.b.u */
/* loaded from: classes.dex */
public final class C0930u extends AbstractC0921l {

    /* renamed from: Z */
    private int f2166Z;

    /* renamed from: iV */
    private boolean f2167iV;

    /* renamed from: jR */
    private int f2168jR;

    /* renamed from: mK */
    private final long f2169mK;

    /* renamed from: mL */
    private final long f2170mL;

    /* renamed from: mM */
    private final short f2171mM;

    /* renamed from: mN */
    private byte[] f2172mN;

    /* renamed from: mO */
    private byte[] f2173mO;

    /* renamed from: mP */
    private int f2174mP;

    /* renamed from: mQ */
    private int f2175mQ;

    /* renamed from: mR */
    private boolean f2176mR;

    /* renamed from: mS */
    private long f2177mS;

    public C0930u() {
        this(150000L, 20000L, (short) 1024);
    }

    public C0930u(long j2, long j3, short s2) {
        C1383a.checkArgument(j3 <= j2);
        this.f2169mK = j2;
        this.f2170mL = j3;
        this.f2171mM = s2;
        this.f2172mN = C1392ai.ada;
        this.f2173mO = C1392ai.ada;
    }

    public void setEnabled(boolean z) {
        this.f2167iV = z;
    }

    /* renamed from: eM */
    public long m3165eM() {
        return this.f2177mS;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: b */
    public InterfaceC0915f.a mo3019b(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        if (aVar.f1989jQ == 2) {
            return this.f2167iV ? aVar : InterfaceC0915f.a.f1986jP;
        }
        throw new InterfaceC0915f.b(aVar);
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l, com.applovin.exoplayer2.p023b.InterfaceC0915f
    public boolean isActive() {
        return this.f2167iV;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: d */
    public void mo2926d(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m3020ee()) {
            int i2 = this.f2166Z;
            if (i2 == 0) {
                m3159f(byteBuffer);
            } else if (i2 == 1) {
                m3160g(byteBuffer);
            } else if (i2 == 2) {
                m3161h(byteBuffer);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: ef */
    protected void mo3021ef() {
        int i2 = this.f2174mP;
        if (i2 > 0) {
            m3158c(this.f2172mN, i2);
        }
        if (this.f2176mR) {
            return;
        }
        this.f2177mS += this.f2175mQ / this.f2168jR;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: eg */
    protected void mo3022eg() {
        if (this.f2167iV) {
            this.f2168jR = this.f2046kO.f1990jR;
            int m3157aa = m3157aa(this.f2169mK) * this.f2168jR;
            if (this.f2172mN.length != m3157aa) {
                this.f2172mN = new byte[m3157aa];
            }
            int m3157aa2 = m3157aa(this.f2170mL) * this.f2168jR;
            this.f2175mQ = m3157aa2;
            if (this.f2173mO.length != m3157aa2) {
                this.f2173mO = new byte[m3157aa2];
            }
        }
        this.f2166Z = 0;
        this.f2177mS = 0L;
        this.f2174mP = 0;
        this.f2176mR = false;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: ad */
    protected void mo3017ad() {
        this.f2167iV = false;
        this.f2175mQ = 0;
        this.f2172mN = C1392ai.ada;
        this.f2173mO = C1392ai.ada;
    }

    /* renamed from: f */
    private void m3159f(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f2172mN.length));
        int m3164k = m3164k(byteBuffer);
        if (m3164k == byteBuffer.position()) {
            this.f2166Z = 1;
        } else {
            byteBuffer.limit(m3164k);
            m3162i(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: g */
    private void m3160g(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m3163j = m3163j(byteBuffer);
        int position = m3163j - byteBuffer.position();
        byte[] bArr = this.f2172mN;
        int length = bArr.length;
        int i2 = this.f2174mP;
        int i3 = length - i2;
        if (m3163j < limit && position < i3) {
            m3158c(bArr, i2);
            this.f2174mP = 0;
            this.f2166Z = 0;
            return;
        }
        int min = Math.min(position, i3);
        byteBuffer.limit(byteBuffer.position() + min);
        byteBuffer.get(this.f2172mN, this.f2174mP, min);
        int i4 = this.f2174mP + min;
        this.f2174mP = i4;
        byte[] bArr2 = this.f2172mN;
        if (i4 == bArr2.length) {
            if (this.f2176mR) {
                m3158c(bArr2, this.f2175mQ);
                this.f2177mS += (this.f2174mP - (this.f2175mQ * 2)) / this.f2168jR;
            } else {
                this.f2177mS += (i4 - this.f2175mQ) / this.f2168jR;
            }
            m3156a(byteBuffer, this.f2172mN, this.f2174mP);
            this.f2174mP = 0;
            this.f2166Z = 2;
        }
        byteBuffer.limit(limit);
    }

    /* renamed from: h */
    private void m3161h(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int m3163j = m3163j(byteBuffer);
        byteBuffer.limit(m3163j);
        this.f2177mS += byteBuffer.remaining() / this.f2168jR;
        m3156a(byteBuffer, this.f2173mO, this.f2175mQ);
        if (m3163j < limit) {
            m3158c(this.f2173mO, this.f2175mQ);
            this.f2166Z = 0;
            byteBuffer.limit(limit);
        }
    }

    /* renamed from: c */
    private void m3158c(byte[] bArr, int i2) {
        m3018az(i2).put(bArr, 0, i2).flip();
        if (i2 > 0) {
            this.f2176mR = true;
        }
    }

    /* renamed from: i */
    private void m3162i(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        m3018az(remaining).put(byteBuffer).flip();
        if (remaining > 0) {
            this.f2176mR = true;
        }
    }

    /* renamed from: a */
    private void m3156a(ByteBuffer byteBuffer, byte[] bArr, int i2) {
        int min = Math.min(byteBuffer.remaining(), this.f2175mQ);
        int i3 = this.f2175mQ - min;
        System.arraycopy(bArr, i2 - i3, this.f2173mO, 0, i3);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.f2173mO, i3, min);
    }

    /* renamed from: aa */
    private int m3157aa(long j2) {
        return (int) ((j2 * this.f2046kO.f1988dM) / 1000000);
    }

    /* renamed from: j */
    private int m3163j(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.f2171mM) {
                int i2 = this.f2168jR;
                return i2 * (position / i2);
            }
        }
        return byteBuffer.limit();
    }

    /* renamed from: k */
    private int m3164k(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        do {
            limit -= 2;
            if (limit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(limit)) <= this.f2171mM);
        int i2 = this.f2168jR;
        return ((limit / i2) * i2) + i2;
    }
}
