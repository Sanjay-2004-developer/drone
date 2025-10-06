package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Ef, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0710Ef implements Runnable {
    public final /* synthetic */ C0714Ej A00;
    public final /* synthetic */ InterfaceC0717Em A01;

    public RunnableC0710Ef(C0714Ej c0714Ej, InterfaceC0717Em interfaceC0717Em) {
        this.A00 = c0714Ej;
        this.A01 = interfaceC0717Em;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A01.ACe(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
