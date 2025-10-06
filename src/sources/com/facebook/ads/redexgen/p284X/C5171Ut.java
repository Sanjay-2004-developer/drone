package com.facebook.ads.redexgen.p284X;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* renamed from: com.facebook.ads.redexgen.X.Ut */
/* loaded from: assets/audience_network.dex */
public final class C5171Ut implements InterfaceC4339HL {
    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4339HL
    public final C5170Us A4Z(Looper looper, Handler.Callback callback) {
        return new C5170Us(new Handler(looper, callback));
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4339HL
    public final long A5O() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.facebook.ads.redexgen.p284X.InterfaceC4339HL
    public final long AG7() {
        return SystemClock.uptimeMillis();
    }
}
