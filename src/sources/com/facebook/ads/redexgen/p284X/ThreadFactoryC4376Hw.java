package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.ThreadFactory;

/* renamed from: com.facebook.ads.redexgen.X.Hw */
/* loaded from: assets/audience_network.dex */
public class ThreadFactoryC4376Hw implements ThreadFactory {
    public final /* synthetic */ String A00;

    public ThreadFactoryC4376Hw(String str) {
        this.A00 = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.A00);
    }
}
