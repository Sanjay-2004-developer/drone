package com.applovin.impl.sdk.p105e;

import android.content.Context;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.e.a */
/* loaded from: classes.dex */
public abstract class AbstractCallableC1722a implements Callable<Boolean> {
    protected final C1820x logger;
    protected final C1760n sdk;
    protected final String tag;
    protected final AtomicBoolean aTn = new AtomicBoolean();

    /* renamed from: E */
    private final Context f5615E = C1760n.getApplicationContext();

    /* renamed from: rQ */
    public Context m8804rQ() {
        return this.f5615E;
    }

    public AbstractCallableC1722a(String str, C1760n c1760n) {
        this.tag = str;
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: be */
    public void m8803be(boolean z) {
        this.aTn.set(z);
    }
}
