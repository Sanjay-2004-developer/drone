package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.be, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC1359be {
    public InterfaceC1360bf A00;

    public final void A00() {
        InterfaceC1360bf interfaceC1360bf = this.A00;
        if (interfaceC1360bf != null) {
            interfaceC1360bf.onStart();
        }
    }

    public final void A01() {
        InterfaceC1360bf interfaceC1360bf = this.A00;
        if (interfaceC1360bf != null) {
            interfaceC1360bf.onStop();
        }
    }

    public final void A02(InterfaceC1360bf interfaceC1360bf) {
        this.A00 = interfaceC1360bf;
    }
}
