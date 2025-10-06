package com.facebook.ads.redexgen.p284X;

import android.media.AudioTrack;
import android.os.ConditionVariable;

/* renamed from: com.facebook.ads.redexgen.X.Ad */
/* loaded from: assets/audience_network.dex */
public class C3948Ad extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C5320XL A01;

    public C3948Ad(C5320XL c5320xl, AudioTrack audioTrack) {
        this.A01 = c5320xl;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ConditionVariable conditionVariable;
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            try {
                this.A00.flush();
                this.A00.release();
            } finally {
                conditionVariable = this.A01.A0f;
                conditionVariable.open();
            }
        } catch (Throwable th) {
            C4499K0.A00(th, this);
        }
    }
}
