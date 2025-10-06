package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;

/* renamed from: com.applovin.impl.sdk.e.ab */
/* loaded from: classes.dex */
public class C1724ab extends AbstractRunnableC1729d {

    /* renamed from: v */
    private final Runnable f5616v;

    public C1724ab(C1760n c1760n, String str, Runnable runnable) {
        this(c1760n, false, str, runnable);
    }

    public C1724ab(C1760n c1760n, boolean z, String str, Runnable runnable) {
        super("TaskRunnable:" + str, c1760n, z);
        this.f5616v = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f5616v.run();
    }
}
