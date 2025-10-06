package com.applovin.exoplayer2.p064m;

import com.applovin.exoplayer2.p024c.AbstractC0947i;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.m.j */
/* loaded from: classes.dex */
public class C1438j extends AbstractC0947i {

    /* renamed from: Os */
    private final AbstractC0947i.a<C1438j> f5146Os;
    public ByteBuffer[] aeK;
    public int[] aeL;
    public int aeM;

    /* renamed from: dE */
    public int f5147dE;
    public int height;

    @Override // com.applovin.exoplayer2.p024c.AbstractC0947i
    public void release() {
        this.f5146Os.releaseOutputBuffer(this);
    }
}
