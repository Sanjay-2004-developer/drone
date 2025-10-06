package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import com.applovin.exoplayer2.l.ai;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class x extends l {
    private int ns;
    private int nt;
    private boolean nu;
    private int nv;
    private byte[] nw = ai.ada;
    private int nx;
    private long ny;

    public void o(int i2, int i3) {
        this.ns = i2;
        this.nt = i3;
    }

    public void eQ() {
        this.ny = 0L;
    }

    public long eR() {
        return this.ny;
    }

    @Override // com.applovin.exoplayer2.b.l
    public f.a b(f.a aVar) throws f.b {
        if (aVar.jQ != 2) {
            throw new f.b(aVar);
        }
        this.nu = true;
        return (this.ns == 0 && this.nt == 0) ? f.a.jP : aVar;
    }

    @Override // com.applovin.exoplayer2.b.f
    public void d(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        if (i2 == 0) {
            return;
        }
        int min = Math.min(i2, this.nv);
        this.ny += min / this.kO.jR;
        this.nv -= min;
        byteBuffer.position(position + min);
        if (this.nv > 0) {
            return;
        }
        int i3 = i2 - min;
        int length = (this.nx + i3) - this.nw.length;
        ByteBuffer az = az(length);
        int k2 = ai.k(length, 0, this.nx);
        az.put(this.nw, 0, k2);
        int k3 = ai.k(length - k2, 0, i3);
        byteBuffer.limit(byteBuffer.position() + k3);
        az.put(byteBuffer);
        byteBuffer.limit(limit);
        int i4 = i3 - k3;
        int i5 = this.nx - k2;
        this.nx = i5;
        byte[] bArr = this.nw;
        System.arraycopy(bArr, k2, bArr, 0, i5);
        byteBuffer.get(this.nw, this.nx, i4);
        this.nx += i4;
        az.flip();
    }

    @Override // com.applovin.exoplayer2.b.l, com.applovin.exoplayer2.b.f
    public ByteBuffer dH() {
        int i2;
        if (super.cR() && (i2 = this.nx) > 0) {
            az(i2).put(this.nw, 0, this.nx).flip();
            this.nx = 0;
        }
        return super.dH();
    }

    @Override // com.applovin.exoplayer2.b.l, com.applovin.exoplayer2.b.f
    public boolean cR() {
        return super.cR() && this.nx == 0;
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void ef() {
        if (this.nu) {
            if (this.nx > 0) {
                this.ny += r0 / this.kO.jR;
            }
            this.nx = 0;
        }
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void eg() {
        if (this.nu) {
            this.nu = false;
            this.nw = new byte[this.nt * this.kO.jR];
            this.nv = this.ns * this.kO.jR;
        }
        this.nx = 0;
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void ad() {
        this.nw = ai.ada;
    }
}
