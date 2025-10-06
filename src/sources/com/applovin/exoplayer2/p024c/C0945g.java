package com.applovin.exoplayer2.p024c;

import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.c.g */
/* loaded from: classes.dex */
public class C0945g extends AbstractC0939a {

    /* renamed from: mQ */
    private final int f2300mQ;

    /* renamed from: rG */
    public final C0941c f2301rG;

    /* renamed from: rH */
    public ByteBuffer f2302rH;

    /* renamed from: rI */
    public boolean f2303rI;

    /* renamed from: rJ */
    public long f2304rJ;

    /* renamed from: rK */
    public ByteBuffer f2305rK;

    /* renamed from: rL */
    private final int f2306rL;

    /* renamed from: com.applovin.exoplayer2.c.g$a */
    public static final class a extends IllegalStateException {

        /* renamed from: rM */
        public final int f2307rM;

        /* renamed from: rN */
        public final int f2308rN;

        public a(int i2, int i3) {
            super("Buffer too small (" + i2 + " < " + i3 + ")");
            this.f2307rM = i2;
            this.f2308rN = i3;
        }
    }

    /* renamed from: hf */
    public static C0945g m3277hf() {
        return new C0945g(0);
    }

    public C0945g(int i2) {
        this(i2, 0);
    }

    public C0945g(int i2, int i3) {
        this.f2301rG = new C0941c();
        this.f2306rL = i2;
        this.f2300mQ = i3;
    }

    /* renamed from: bx */
    public void m3278bx(int i2) {
        ByteBuffer byteBuffer = this.f2305rK;
        if (byteBuffer == null || byteBuffer.capacity() < i2) {
            this.f2305rK = ByteBuffer.allocate(i2);
        } else {
            this.f2305rK.clear();
        }
    }

    /* renamed from: by */
    public void m3279by(int i2) {
        int i3 = i2 + this.f2300mQ;
        ByteBuffer byteBuffer = this.f2302rH;
        if (byteBuffer == null) {
            this.f2302rH = m3276bz(i3);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i4 = i3 + position;
        if (capacity >= i4) {
            this.f2302rH = byteBuffer;
            return;
        }
        ByteBuffer m3276bz = m3276bz(i4);
        m3276bz.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m3276bz.put(byteBuffer);
        }
        this.f2302rH = m3276bz;
    }

    /* renamed from: hg */
    public final boolean m3280hg() {
        return m3259bv(1073741824);
    }

    /* renamed from: hh */
    public final void m3281hh() {
        ByteBuffer byteBuffer = this.f2302rH;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f2305rK;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    @Override // com.applovin.exoplayer2.p024c.AbstractC0939a
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f2302rH;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f2305rK;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f2303rI = false;
    }

    /* renamed from: bz */
    private ByteBuffer m3276bz(int i2) {
        int i3 = this.f2306rL;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.f2302rH;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i2);
    }
}
