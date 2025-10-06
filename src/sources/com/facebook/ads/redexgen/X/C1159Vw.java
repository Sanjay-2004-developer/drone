package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Vw, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C1159Vw implements DE {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.DE
    public final Metadata A4x(D1 d1) {
        ByteBuffer byteBuffer = d1.A01;
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C0788Hh c0788Hh = new C0788Hh(array, limit);
        String A0Q = c0788Hh.A0Q();
        String A0Q2 = c0788Hh.A0Q();
        long A0M = c0788Hh.A0M();
        return new Metadata(new EventMessage(A0Q, A0Q2, C0804Hx.A0F(c0788Hh.A0M(), 1000L, A0M), c0788Hh.A0M(), Arrays.copyOfRange(array, c0788Hh.A06(), limit), C0804Hx.A0F(c0788Hh.A0M(), 1000000L, A0M)));
    }
}
