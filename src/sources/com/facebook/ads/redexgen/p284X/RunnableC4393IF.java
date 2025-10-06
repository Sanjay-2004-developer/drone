package com.facebook.ads.redexgen.p284X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* renamed from: com.facebook.ads.redexgen.X.IF */
/* loaded from: assets/audience_network.dex */
public class RunnableC4393IF implements Runnable {
    public final /* synthetic */ Format A00;
    public final /* synthetic */ C4398IK A01;

    public RunnableC4393IF(C4398IK c4398ik, Format format) {
        this.A01 = c4398ik;
        this.A00 = format;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC4399IL interfaceC4399IL;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            interfaceC4399IL = this.A01.A01;
            interfaceC4399IL.ADQ(this.A00);
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
