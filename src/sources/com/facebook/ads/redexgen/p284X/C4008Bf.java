package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Bf */
/* loaded from: assets/audience_network.dex */
public final class C4008Bf {
    public final C4361Hh A00 = new C4361Hh(10);

    public final Metadata A00(InterfaceC4004Bb interfaceC4004Bb, InterfaceC4102DQ interfaceC4102DQ) throws IOException, InterruptedException {
        int tagLength = 0;
        Metadata metadata = null;
        while (true) {
            try {
                interfaceC4004Bb.ADl(this.A00.A00, 0, 10);
                this.A00.A0Y(0);
                int A0G = this.A00.A0G();
                int peekedId3Bytes = C5232Vu.A03;
                if (A0G != peekedId3Bytes) {
                    break;
                }
                this.A00.A0Z(3);
                int A0D = this.A00.A0D();
                int framesLength = A0D + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[framesLength];
                    System.arraycopy(this.A00.A00, 0, bArr, 0, 10);
                    interfaceC4004Bb.ADl(bArr, 10, A0D);
                    metadata = new C5232Vu(interfaceC4102DQ).A0O(bArr, framesLength);
                } else {
                    interfaceC4004Bb.A3S(A0D);
                }
                tagLength += framesLength;
            } catch (EOFException unused) {
            }
        }
        interfaceC4004Bb.AEm();
        interfaceC4004Bb.A3S(tagLength);
        return metadata;
    }
}
