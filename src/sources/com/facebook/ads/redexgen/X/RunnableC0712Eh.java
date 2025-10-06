package com.facebook.ads.redexgen.X;

/* renamed from: com.facebook.ads.redexgen.X.Eh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC0712Eh implements Runnable {
    public final /* synthetic */ C0714Ej A00;
    public final /* synthetic */ C0716El A01;
    public final /* synthetic */ InterfaceC0717Em A02;

    public RunnableC0712Eh(C0714Ej c0714Ej, InterfaceC0717Em interfaceC0717Em, C0716El c0716El) {
        this.A00 = c0714Ej;
        this.A02 = interfaceC0717Em;
        this.A01 = c0716El;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (K0.A02(this)) {
            return;
        }
        try {
            this.A02.AB8(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            K0.A00(th, this);
        }
    }
}
