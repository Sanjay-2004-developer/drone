package com.applovin.impl.mediation.ads;

import android.view.ViewGroup;
import com.applovin.impl.mediation.ads.AbstractC1558a;
import com.applovin.impl.mediation.p077b.C1564d;
import com.applovin.impl.sdk.C1688ac;
import com.applovin.impl.sdk.C1689ad;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;

/* renamed from: com.applovin.impl.mediation.ads.b */
/* loaded from: classes.dex */
public class C1559b implements C1689ad.a {
    private final C1688ac amW;
    private final C1689ad amX;
    private final C1564d anP;
    private final AbstractC1558a.a anQ;
    private final C1760n sdk;

    public C1559b(C1564d c1564d, ViewGroup viewGroup, AbstractC1558a.a aVar, C1760n c1760n) {
        this.sdk = c1760n;
        this.anP = c1564d;
        this.anQ = aVar;
        this.amW = new C1688ac(viewGroup, c1760n);
        C1689ad c1689ad = new C1689ad(viewGroup, c1760n, this);
        this.amX = c1689ad;
        c1689ad.m8505b(c1564d);
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("MaxNativeAdView", "Created new MaxNativeAdView (" + this + ")");
        }
    }

    public void destroy() {
        this.amX.m8503Fw();
    }

    /* renamed from: uy */
    public void m7391uy() {
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("MaxNativeAdView", "Handling view attached to window");
        }
        if (this.anP.m7458yo().compareAndSet(false, true)) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MaxNativeAdView", "Scheduling impression for ad manually...");
            }
            if (this.anP.getNativeAd().isExpired()) {
                C1820x.m10024H("MaxNativeAdView", "Attempting to display an expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
            } else {
                this.sdk.m9139Cb().m8657a(this.anP);
            }
            this.sdk.m9162Cy().processRawAdImpressionPostback(this.anP, this.anQ);
        }
    }

    /* renamed from: uz */
    public C1564d m7392uz() {
        return this.anP;
    }

    @Override // com.applovin.impl.sdk.C1689ad.a
    public void onLogVisibilityImpression() {
        m7390bI(this.amW.m8495a(this.anP));
    }

    /* renamed from: bI */
    private void m7390bI(long j2) {
        if (this.anP.m7459yp().compareAndSet(false, true)) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MaxNativeAdView", "Scheduling viewability impression for ad...");
            }
            this.sdk.m9162Cy().processViewabilityAdImpressionPostback(this.anP, j2, this.anQ);
        }
    }
}
