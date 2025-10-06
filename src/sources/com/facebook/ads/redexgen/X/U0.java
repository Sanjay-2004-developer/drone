package com.facebook.ads.redexgen.X;

import android.os.Handler;

/* loaded from: assets/audience_network.dex */
public class U0 extends K8 {
    public final /* synthetic */ C0869Kn A00;

    public U0(C0869Kn c0869Kn) {
        this.A00 = c0869Kn;
    }

    @Override // com.facebook.ads.redexgen.X.K8
    public final void A06() {
        Handler handler;
        long j2;
        if (this.A00.A06()) {
            this.A00.A02();
            handler = this.A00.A05;
            j2 = this.A00.A02;
            handler.postDelayed(this, j2);
        }
    }
}
