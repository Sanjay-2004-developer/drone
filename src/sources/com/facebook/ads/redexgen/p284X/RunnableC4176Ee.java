package com.facebook.ads.redexgen.p284X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Ee */
/* loaded from: assets/audience_network.dex */
public class RunnableC4176Ee implements Runnable {
    public final /* synthetic */ C4181Ej A00;
    public final /* synthetic */ C4182Ek A01;
    public final /* synthetic */ C4183El A02;
    public final /* synthetic */ InterfaceC4184Em A03;
    public final /* synthetic */ IOException A04;
    public final /* synthetic */ boolean A05;

    public RunnableC4176Ee(C4181Ej c4181Ej, InterfaceC4184Em interfaceC4184Em, C4182Ek c4182Ek, C4183El c4183El, IOException iOException, boolean z) {
        this.A00 = c4181Ej;
        this.A03 = interfaceC4184Em;
        this.A01 = c4182Ek;
        this.A02 = c4183El;
        this.A04 = iOException;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A03.ABt(this.A00.A00, this.A00.A01, this.A01, this.A02, this.A04, this.A05);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
