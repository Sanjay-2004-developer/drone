package com.applovin.exoplayer2.p040g;

import com.applovin.exoplayer2.p063l.C1383a;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.g.g */
/* loaded from: classes.dex */
public abstract class AbstractC1245g implements InterfaceC1215b {
    /* renamed from: a */
    protected abstract C1212a mo4764a(C1222d c1222d, ByteBuffer byteBuffer);

    @Override // com.applovin.exoplayer2.p040g.InterfaceC1215b
    /* renamed from: a */
    public final C1212a mo4765a(C1222d c1222d) {
        ByteBuffer byteBuffer = (ByteBuffer) C1383a.checkNotNull(c1222d.f2302rH);
        C1383a.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (c1222d.m3260gX()) {
            return null;
        }
        return mo4764a(c1222d, byteBuffer);
    }
}
