package com.facebook.ads.redexgen.p284X;

/* renamed from: com.facebook.ads.redexgen.X.be */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC5577be {
    public InterfaceC5578bf A00;

    public final void A00() {
        InterfaceC5578bf interfaceC5578bf = this.A00;
        if (interfaceC5578bf != null) {
            interfaceC5578bf.onStart();
        }
    }

    public final void A01() {
        InterfaceC5578bf interfaceC5578bf = this.A00;
        if (interfaceC5578bf != null) {
            interfaceC5578bf.onStop();
        }
    }

    public final void A02(InterfaceC5578bf interfaceC5578bf) {
        this.A00 = interfaceC5578bf;
    }
}
