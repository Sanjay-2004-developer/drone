package com.applovin.exoplayer2.c;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class g extends com.applovin.exoplayer2.c.a {
    private final int mQ;
    public final c rG;
    public ByteBuffer rH;
    public boolean rI;
    public long rJ;
    public ByteBuffer rK;
    private final int rL;

    public static final class a extends IllegalStateException {
        public final int rM;
        public final int rN;

        public a(int i2, int i3) {
            super("Buffer too small (" + i2 + " < " + i3 + ")");
            this.rM = i2;
            this.rN = i3;
        }
    }

    public static g hf() {
        return new g(0);
    }

    public g(int i2) {
        this(i2, 0);
    }

    public g(int i2, int i3) {
        this.rG = new c();
        this.rL = i2;
        this.mQ = i3;
    }

    public void bx(int i2) {
        ByteBuffer byteBuffer = this.rK;
        if (byteBuffer == null || byteBuffer.capacity() < i2) {
            this.rK = ByteBuffer.allocate(i2);
        } else {
            this.rK.clear();
        }
    }

    public void by(int i2) {
        int i3 = i2 + this.mQ;
        ByteBuffer byteBuffer = this.rH;
        if (byteBuffer == null) {
            this.rH = bz(i3);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i4 = i3 + position;
        if (capacity >= i4) {
            this.rH = byteBuffer;
            return;
        }
        ByteBuffer bz = bz(i4);
        bz.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            bz.put(byteBuffer);
        }
        this.rH = bz;
    }

    public final boolean hg() {
        return bv(1073741824);
    }

    public final void hh() {
        ByteBuffer byteBuffer = this.rH;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.rK;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    @Override // com.applovin.exoplayer2.c.a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.rH;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.rK;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.rI = false;
    }

    private ByteBuffer bz(int i2) {
        int i3 = this.rL;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.rH;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i2);
    }
}
