package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Ee, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0709Ee implements Runnable {
    public final /* synthetic */ C0714Ej A00;
    public final /* synthetic */ C0715Ek A01;
    public final /* synthetic */ C0716El A02;
    public final /* synthetic */ InterfaceC0717Em A03;
    public final /* synthetic */ IOException A04;
    public final /* synthetic */ boolean A05;

    public RunnableC0709Ee(C0714Ej c0714Ej, InterfaceC0717Em interfaceC0717Em, C0715Ek c0715Ek, C0716El c0716El, IOException iOException, boolean z) {
        this.A00 = c0714Ej;
        this.A03 = interfaceC0717Em;
        this.A01 = c0715Ek;
        this.A02 = c0716El;
        this.A04 = iOException;
        this.A05 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A03.ABt(this.A00.A00, this.A00.A01, this.A01, this.A02, this.A04, this.A05);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
