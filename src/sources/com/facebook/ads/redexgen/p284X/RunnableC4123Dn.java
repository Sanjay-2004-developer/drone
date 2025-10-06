package com.facebook.ads.redexgen.p284X;

import android.os.ConditionVariable;

/* renamed from: com.facebook.ads.redexgen.X.Dn */
/* loaded from: assets/audience_network.dex */
public class RunnableC4123Dn implements Runnable {
    public final /* synthetic */ ConditionVariable A00;

    @Override // java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            this.A00.open();
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
