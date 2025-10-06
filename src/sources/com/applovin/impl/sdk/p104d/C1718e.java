package com.applovin.impl.sdk.p104d;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.applovin.impl.sdk.d.e */
/* loaded from: classes.dex */
public final class C1718e {
    private long aSI;
    private long aSJ;
    private boolean aSK;
    private long aSL;
    private long aSM;
    private int aSN;
    private Throwable aSO;

    /* renamed from: bW */
    public void m8770bW(long j2) {
        this.aSI += j2;
    }

    /* renamed from: bX */
    public void m8771bX(long j2) {
        this.aSJ += j2;
    }

    /* renamed from: JS */
    public void m8767JS() {
        this.aSK = true;
    }

    /* renamed from: JT */
    public void m8768JT() {
        this.aSL++;
    }

    /* renamed from: JU */
    public void m8769JU() {
        this.aSM++;
    }

    /* renamed from: p */
    public void m8773p(Throwable th) {
        this.aSO = th;
    }

    /* renamed from: gO */
    public void m8772gO(int i2) {
        this.aSN = i2;
    }

    public String toString() {
        return "CacheStatsTracker{totalDownloadedBytes=" + this.aSI + ", totalCachedBytes=" + this.aSJ + ", isHTMLCachingCancelled=" + this.aSK + ", htmlResourceCacheSuccessCount=" + this.aSL + ", htmlResourceCacheFailureCount=" + this.aSM + AbstractJsonLexerKt.END_OBJ;
    }
}
