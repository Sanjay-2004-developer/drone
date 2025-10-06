package com.facebook.ads.redexgen.p284X;

import android.media.AudioTrack;

/* renamed from: com.facebook.ads.redexgen.X.Ae */
/* loaded from: assets/audience_network.dex */
public class C3949Ae extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C5320XL A01;

    public C3949Ae(C5320XL c5320xl, AudioTrack audioTrack) {
        this.A01 = c5320xl;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.release();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
