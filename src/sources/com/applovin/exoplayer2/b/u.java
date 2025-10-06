package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.l.ai;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class u extends l {
    private int Z;
    private boolean iV;
    private int jR;
    private final long mK;
    private final long mL;
    private final short mM;
    private byte[] mN;
    private byte[] mO;
    private int mP;
    private int mQ;
    private boolean mR;
    private long mS;

    public u() {
        this(150000L, 20000L, (short) 1024);
    }

    public u(long j2, long j3, short s2) {
        com.applovin.exoplayer2.l.a.checkArgument(j3 <= j2);
        this.mK = j2;
        this.mL = j3;
        this.mM = s2;
        this.mN = ai.ada;
        this.mO = ai.ada;
    }

    public void setEnabled(boolean z) {
        this.iV = z;
    }

    public long eM() {
        return this.mS;
    }

    @Override // com.applovin.exoplayer2.b.l
    public f.a b(f.a aVar) throws f.b {
        if (aVar.jQ == 2) {
            return this.iV ? aVar : f.a.jP;
        }
        throw new f.b(aVar);
    }

    @Override // com.applovin.exoplayer2.b.l, com.applovin.exoplayer2.b.f
    public boolean isActive() {
        return this.iV;
    }

    @Override // com.applovin.exoplayer2.b.f
    public void d(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !ee()) {
            int i2 = this.Z;
            if (i2 == 0) {
                f(byteBuffer);
            } else if (i2 == 1) {
                g(byteBuffer);
            } else if (i2 == 2) {
                h(byteBuffer);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void ef() {
        int i2 = this.mP;
        if (i2 > 0) {
            c(this.mN, i2);
        }
        if (this.mR) {
            return;
        }
        this.mS += this.mQ / this.jR;
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void eg() {
        if (this.iV) {
            this.jR = this.kO.jR;
            int aa = aa(this.mK) * this.jR;
            if (this.mN.length != aa) {
                this.mN = new byte[aa];
            }
            int aa2 = aa(this.mL) * this.jR;
            this.mQ = aa2;
            if (this.mO.length != aa2) {
                this.mO = new byte[aa2];
            }
        }
        this.Z = 0;
        this.mS = 0L;
        this.mP = 0;
        this.mR = false;
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void ad() {
        this.iV = false;
        this.mQ = 0;
        this.mN = ai.ada;
        this.mO = ai.ada;
    }

    private void f(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.mN.length));
        int k2 = k(byteBuffer);
        if (k2 == byteBuffer.position()) {
            this.Z = 1;
        } else {
            byteBuffer.limit(k2);
            i(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    private void g(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int j2 = j(byteBuffer);
        int position = j2 - byteBuffer.position();
        byte[] bArr = this.mN;
        int length = bArr.length;
        int i2 = this.mP;
        int i3 = length - i2;
        if (j2 < limit && position < i3) {
            c(bArr, i2);
            this.mP = 0;
            this.Z = 0;
            return;
        }
        int min = Math.min(position, i3);
        byteBuffer.limit(byteBuffer.position() + min);
        byteBuffer.get(this.mN, this.mP, min);
        int i4 = this.mP + min;
        this.mP = i4;
        byte[] bArr2 = this.mN;
        if (i4 == bArr2.length) {
            if (this.mR) {
                c(bArr2, this.mQ);
                this.mS += (this.mP - (this.mQ * 2)) / this.jR;
            } else {
                this.mS += (i4 - this.mQ) / this.jR;
            }
            a(byteBuffer, this.mN, this.mP);
            this.mP = 0;
            this.Z = 2;
        }
        byteBuffer.limit(limit);
    }

    private void h(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        int j2 = j(byteBuffer);
        byteBuffer.limit(j2);
        this.mS += byteBuffer.remaining() / this.jR;
        a(byteBuffer, this.mO, this.mQ);
        if (j2 < limit) {
            c(this.mO, this.mQ);
            this.Z = 0;
            byteBuffer.limit(limit);
        }
    }

    private void c(byte[] bArr, int i2) {
        az(i2).put(bArr, 0, i2).flip();
        if (i2 > 0) {
            this.mR = true;
        }
    }

    private void i(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        az(remaining).put(byteBuffer).flip();
        if (remaining > 0) {
            this.mR = true;
        }
    }

    private void a(ByteBuffer byteBuffer, byte[] bArr, int i2) {
        int min = Math.min(byteBuffer.remaining(), this.mQ);
        int i3 = this.mQ - min;
        System.arraycopy(bArr, i2 - i3, this.mO, 0, i3);
        byteBuffer.position(byteBuffer.limit() - min);
        byteBuffer.get(this.mO, i3, min);
    }

    private int aa(long j2) {
        return (int) ((j2 * this.kO.dM) / 1000000);
    }

    private int j(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position(); position < byteBuffer.limit(); position += 2) {
            if (Math.abs((int) byteBuffer.getShort(position)) > this.mM) {
                int i2 = this.jR;
                return i2 * (position / i2);
            }
        }
        return byteBuffer.limit();
    }

    private int k(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        do {
            limit -= 2;
            if (limit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(limit)) <= this.mM);
        int i2 = this.jR;
        return ((limit / i2) * i2) + i2;
    }
}
