package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Vw */
/* loaded from: assets/audience_network.dex */
public final class C5234Vw implements InterfaceC4090DE {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4090DE
    public final Metadata A4x(C4079D1 c4079d1) {
        ByteBuffer byteBuffer = c4079d1.A01;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C4361Hh c4361Hh = new C4361Hh(array, limit);
        String A0Q = c4361Hh.A0Q();
        String A0Q2 = c4361Hh.A0Q();
        long A0M = c4361Hh.A0M();
        return new Metadata(new EventMessage(A0Q, A0Q2, C4377Hx.A0F(c4361Hh.A0M(), 1000L, A0M), c4361Hh.A0M(), Arrays.copyOfRange(array, c4361Hh.A06(), limit), C4377Hx.A0F(c4361Hh.A0M(), 1000000L, A0M)));
    }
}
