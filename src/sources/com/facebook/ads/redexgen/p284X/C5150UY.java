package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.UY */
/* loaded from: assets/audience_network.dex */
public class C5150UY implements InterfaceC4703NK {
    public static String[] A01 = {"PnhhxO44eyGR", "6RYeLXmAClA1SiGKn201px", "WqNcg2MFF", "kFMGwY5yNNV", "mQRpAL1oxGJgw", "Eqf6jMIzeI3tCjJb", "9imsVe3tjkVzhTosgYrmf1lKW7QE2MSM", "NRYl8cTHkwcGHXULnCD2cakkWnkUWd4e"};
    public final /* synthetic */ C5147UV A00;

    public C5150UY(C5147UV c5147uv) {
        this.A00 = c5147uv;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4703NK
    public final void ABX(boolean z) {
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        InterfaceC4437Ix interfaceC4437Ix;
        InterfaceC4437Ix interfaceC4437Ix2;
        atomicBoolean = this.A00.A0D;
        atomicBoolean.set(z);
        atomicBoolean2 = this.A00.A0E;
        if (atomicBoolean2.get()) {
            interfaceC4437Ix = this.A00.A02;
            if (interfaceC4437Ix != null) {
                C5147UV c5147uv = this.A00;
                String[] strArr = A01;
                if (strArr[5].length() == strArr[3].length()) {
                    throw new RuntimeException();
                }
                A01[2] = "moHDWw2Q1";
                interfaceC4437Ix2 = c5147uv.A02;
                interfaceC4437Ix2.ACK(z);
            }
        }
    }
}
