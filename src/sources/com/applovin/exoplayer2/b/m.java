package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class m extends l {
    private int[] kV;
    private int[] kW;

    m() {
    }

    public void c(int[] iArr) {
        this.kV = iArr;
    }

    @Override // com.applovin.exoplayer2.b.l
    public f.a b(f.a aVar) throws f.b {
        int[] iArr = this.kV;
        if (iArr == null) {
            return f.a.jP;
        }
        if (aVar.jQ != 2) {
            throw new f.b(aVar);
        }
        boolean z = aVar.dL != iArr.length;
        int i2 = 0;
        while (i2 < iArr.length) {
            int i3 = iArr[i2];
            if (i3 >= aVar.dL) {
                throw new f.b(aVar);
            }
            z |= i3 != i2;
            i2++;
        }
        if (z) {
            return new f.a(aVar.dM, iArr.length, 2);
        }
        return f.a.jP;
    }

    @Override // com.applovin.exoplayer2.b.f
    public void d(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) com.applovin.exoplayer2.l.a.checkNotNull(this.kW);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer az = az(((limit - position) / this.kO.jR) * this.kP.jR);
        while (position < limit) {
            for (int i2 : iArr) {
                az.putShort(byteBuffer.getShort((i2 * 2) + position));
            }
            position += this.kO.jR;
        }
        byteBuffer.position(limit);
        az.flip();
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void eg() {
        this.kW = this.kV;
    }

    @Override // com.applovin.exoplayer2.b.l
    protected void ad() {
        this.kW = null;
        this.kV = null;
    }
}
