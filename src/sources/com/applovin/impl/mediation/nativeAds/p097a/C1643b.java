package com.applovin.impl.mediation.nativeAds.p097a;

import android.content.Context;
import com.applovin.impl.mediation.C1579d;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.applovin.impl.mediation.nativeAds.a.b */
/* loaded from: classes.dex */
public class C1643b extends MaxNativeAdListener implements MaxAdRevenueListener {
    private final MaxNativeAdLoader auQ;
    private a auT;

    /* renamed from: oW */
    private final int f5606oW;
    private final Queue<MaxAd> auR = new LinkedList();
    private boolean auS = false;

    /* renamed from: rT */
    private final Object f5607rT = new Object();

    /* renamed from: com.applovin.impl.mediation.nativeAds.a.b$a */
    public interface a {
        void onAdRevenuePaid(MaxAd maxAd);

        void onNativeAdClicked(MaxAd maxAd);

        void onNativeAdLoadFailed(String str, MaxError maxError);

        void onNativeAdLoaded();
    }

    public C1643b(MaxAdPlacerSettings maxAdPlacerSettings, Context context, a aVar) {
        this.f5606oW = maxAdPlacerSettings.getMaxPreloadedAdCount();
        this.auT = aVar;
        MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(maxAdPlacerSettings.getAdUnitId(), context);
        this.auQ = maxNativeAdLoader;
        maxNativeAdLoader.setNativeAdListener(this);
        maxNativeAdLoader.setRevenueListener(this);
        maxNativeAdLoader.setPlacement(maxAdPlacerSettings.getPlacement());
        maxNativeAdLoader.setLocalExtraParameter(MaxNativeAdLoaderImpl.KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE, C1579d.a.NATIVE_AD_PLACER);
    }

    public void destroy() {
        this.auT = null;
        clearAds();
        this.auQ.destroy();
    }

    /* renamed from: yO */
    public boolean m8232yO() {
        boolean z;
        synchronized (this.f5607rT) {
            z = !this.auR.isEmpty();
        }
        return z;
    }

    public void loadAds() {
        synchronized (this.f5607rT) {
            if (!this.auS && this.auR.size() < this.f5606oW) {
                this.auS = true;
                this.auQ.loadAd();
            }
        }
    }

    /* renamed from: yP */
    public MaxAd m8233yP() {
        MaxAd maxAd;
        synchronized (this.f5607rT) {
            maxAd = null;
            while (!this.auR.isEmpty() && (maxAd == null || maxAd.getNativeAd().isExpired())) {
                maxAd = this.auR.remove();
            }
            loadAds();
        }
        return maxAd;
    }

    public void destroyAd(MaxAd maxAd) {
        this.auQ.destroy(maxAd);
    }

    public void clearAds() {
        synchronized (this.f5607rT) {
            Iterator<MaxAd> it = this.auR.iterator();
            while (it.hasNext()) {
                destroyAd(it.next());
            }
            this.auR.clear();
        }
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        return this.auQ.render(maxNativeAdView, maxAd);
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        synchronized (this.f5607rT) {
            this.auR.add(maxAd);
            this.auS = false;
            loadAds();
        }
        a aVar = this.auT;
        if (aVar != null) {
            aVar.onNativeAdLoaded();
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        a aVar = this.auT;
        if (aVar != null) {
            aVar.onNativeAdLoadFailed(str, maxError);
        }
    }

    @Override // com.applovin.mediation.nativeAds.MaxNativeAdListener
    public void onNativeAdClicked(MaxAd maxAd) {
        a aVar = this.auT;
        if (aVar != null) {
            aVar.onNativeAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.MaxAdRevenueListener
    public void onAdRevenuePaid(MaxAd maxAd) {
        a aVar = this.auT;
        if (aVar != null) {
            aVar.onAdRevenuePaid(maxAd);
        }
    }
}
