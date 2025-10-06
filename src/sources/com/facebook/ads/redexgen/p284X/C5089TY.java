package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.TY */
/* loaded from: assets/audience_network.dex */
public class C5089TY implements InterfaceC4612Lr {
    public final /* synthetic */ C5085TU A00;

    public C5089TY(C5085TU c5085tu) {
        this.A00 = c5085tu;
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4612Lr
    public final void AAr() {
        boolean A0Z;
        boolean z;
        C4427In c4427In;
        InterfaceC4614Lt interfaceC4614Lt;
        InterfaceC4643MM interfaceC4643MM;
        AtomicBoolean atomicBoolean;
        boolean A0Y;
        AtomicBoolean atomicBoolean2;
        C4725Ng c4725Ng;
        A0Z = this.A00.A0Z();
        if (A0Z) {
            atomicBoolean2 = this.A00.A0T;
            if (!atomicBoolean2.get()) {
                c4725Ng = this.A00.A0R;
                c4725Ng.A07(this.A00);
                return;
            }
        }
        z = this.A00.A0V;
        if (z) {
            atomicBoolean = this.A00.A0T;
            if (!atomicBoolean.get()) {
                A0Y = this.A00.A0Y();
                if (A0Y) {
                    this.A00.A0Y.setToolbarActionMode(0);
                    this.A00.A0M();
                    return;
                }
            }
        }
        c4427In = this.A00.A0L;
        c4427In.A04(EnumC4426Im.A07, null);
        interfaceC4614Lt = this.A00.A0O;
        interfaceC4643MM = this.A00.A0P;
        interfaceC4614Lt.A3z(interfaceC4643MM.A6n());
    }
}
