package com.facebook.ads.redexgen.p284X;

import android.os.ConditionVariable;

/* renamed from: com.facebook.ads.redexgen.X.HF */
/* loaded from: assets/audience_network.dex */
public class C4333HF extends Thread {
    public final /* synthetic */ ConditionVariable A00;
    public final /* synthetic */ C5174Uw A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4333HF(C5174Uw c5174Uw, String str, ConditionVariable conditionVariable) {
        super(str);
        this.A01 = c5174Uw;
        this.A00 = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (C4499K0.A02(this)) {
            return;
        }
        try {
            synchronized (this.A01) {
                try {
                    this.A00.open();
                    this.A01.A04();
                } finally {
                    th = th;
                    while (true) {
                        try {
                        } catch (Throwable th) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            C4499K0.A00(th2, this);
        }
    }
}
