package com.facebook.ads.redexgen.p284X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.facebook.ads.redexgen.X.Lg */
/* loaded from: assets/audience_network.dex */
public final class C4601Lg {
    public static final int A00;
    public static final ExecutorService A01;
    public static volatile boolean A02;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        A00 = availableProcessors;
        A01 = Executors.newFixedThreadPool(availableProcessors);
        A02 = true;
    }
}
