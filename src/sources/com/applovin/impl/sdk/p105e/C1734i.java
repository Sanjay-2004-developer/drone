package com.applovin.impl.sdk.p105e;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.C1795d;

/* renamed from: com.applovin.impl.sdk.e.i */
/* loaded from: classes.dex */
public class C1734i extends AbstractRunnableC1729d {
    private a aTY;

    /* renamed from: com.applovin.impl.sdk.e.i$a */
    public interface a {
        /* renamed from: b */
        void mo8887b(C1795d.a aVar);
    }

    public C1734i(C1760n c1760n, a aVar) {
        super("TaskCollectAdvertisingId", c1760n, true);
        this.aTY = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.aTY.mo8887b(this.sdk.m9110BS().m9447Di());
    }
}
