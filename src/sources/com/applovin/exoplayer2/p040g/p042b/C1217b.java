package com.applovin.exoplayer2.p040g.p042b;

import com.applovin.exoplayer2.p040g.AbstractC1245g;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p040g.C1222d;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1417y;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.g.b.b */
/* loaded from: classes.dex */
public final class C1217b extends AbstractC1245g {
    @Override // com.applovin.exoplayer2.p040g.AbstractC1245g
    /* renamed from: a */
    protected C1212a mo4764a(C1222d c1222d, ByteBuffer byteBuffer) {
        return new C1212a(m4768W(new C1417y(byteBuffer.array(), byteBuffer.limit())));
    }

    /* renamed from: W */
    public C1216a m4768W(C1417y c1417y) {
        return new C1216a((String) C1383a.checkNotNull(c1417y.m6090pI()), (String) C1383a.checkNotNull(c1417y.m6090pI()), c1417y.m6109pz(), c1417y.m6109pz(), Arrays.copyOfRange(c1417y.m6079hO(), c1417y.m6080il(), c1417y.m6094pk()));
    }
}
