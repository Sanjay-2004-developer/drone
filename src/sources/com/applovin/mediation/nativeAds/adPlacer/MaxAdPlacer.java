package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.mediation.nativeAds.p097a.C1642a;
import com.applovin.impl.mediation.nativeAds.p097a.C1643b;
import com.applovin.impl.mediation.p077b.C1564d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class MaxAdPlacer implements C1643b.a {
    private AppLovinSdkUtils.Size aYT;
    private MaxNativeAdViewBinder aYU;
    private final C1642a aYV;
    private final C1643b aYW;
    private Listener aYX;
    protected final C1820x logger;
    protected final C1760n sdk;

    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i2);

        void onAdRemoved(int i2);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.aYT = AppLovinSdkUtils.Size.ZERO;
        C1760n m10095a = appLovinSdk.m10095a();
        this.sdk = m10095a;
        C1820x m9105BN = m10095a.m9105BN();
        this.logger = m9105BN;
        this.aYV = new C1642a(maxAdPlacerSettings);
        this.aYW = new C1643b(maxAdPlacerSettings, context, this);
        if (C1820x.m10022Fn()) {
            m9105BN.m10033f("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    public void destroy() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.aYW.destroy();
    }

    public void setAdSize(int i2, int i3) {
        this.aYT = new AppLovinSdkUtils.Size(i2, i3);
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.aYU = maxNativeAdViewBinder;
    }

    public void setListener(Listener listener) {
        this.aYX = listener;
    }

    public void loadAds() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Loading ads");
        }
        this.aYW.loadAds();
    }

    public void clearAds() {
        m10088a(this.aYV.m8231yN(), new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MaxAdPlacer.this.m10086MO();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: MO */
    public /* synthetic */ void m10086MO() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Clearing all cached ads");
        }
        this.aYV.clearAds();
        this.aYW.clearAds();
    }

    public Collection<Integer> clearTrailingAds(final int i2) {
        final Collection<Integer> m8229gr = this.aYV.m8229gr(i2);
        if (!m8229gr.isEmpty()) {
            m10088a(m8229gr, new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MaxAdPlacer.this.m10087a(i2, m8229gr);
                }
            });
        }
        return m8229gr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m10087a(int i2, Collection collection) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Clearing trailing ads after position " + i2);
        }
        this.aYV.m8227g(collection);
    }

    public boolean isAdPosition(int i2) {
        return this.aYV.isAdPosition(i2);
    }

    public boolean isFilledPosition(int i2) {
        return this.aYV.isFilledPosition(i2);
    }

    public long getAdItemId(int i2) {
        if (isFilledPosition(i2)) {
            return -System.identityHashCode(this.aYV.m8228gq(i2));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int i2, int i3) {
        if (isFilledPosition(i2)) {
            boolean z = this.aYT != AppLovinSdkUtils.Size.ZERO;
            int min = Math.min(z ? this.aYT.getWidth() : 360, i3);
            C1564d c1564d = (C1564d) this.aYV.m8228gq(i2);
            if ("small_template_1".equalsIgnoreCase(c1564d.m7457yn())) {
                return new AppLovinSdkUtils.Size(min, z ? this.aYT.getHeight() : 120);
            }
            if (MaxNativeAdView.MEDIUM_TEMPLATE_1.equalsIgnoreCase(c1564d.m7457yn())) {
                return new AppLovinSdkUtils.Size(min, (int) (min / (z ? this.aYT.getWidth() / this.aYT.getHeight() : 1.2d)));
            }
            if (z) {
                return this.aYT;
            }
            if (c1564d.m7455yl() != null) {
                View mainView = c1564d.m7455yl().getMainView();
                return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public void renderAd(int i2, ViewGroup viewGroup) {
        MaxAd m8228gq = this.aYV.m8228gq(i2);
        if (m8228gq == null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MaxAdPlacer", "An ad is not available for position: " + i2);
                return;
            }
            return;
        }
        MaxNativeAdView m7455yl = ((C1564d) m8228gq).m7455yl();
        if (m7455yl != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MaxAdPlacer", "Using pre-rendered ad at position: " + i2);
            }
        } else if (this.aYU != null) {
            m7455yl = new MaxNativeAdView(this.aYU, viewGroup.getContext());
            if (this.aYW.render(m7455yl, m8228gq)) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("MaxAdPlacer", "Rendered ad at position: " + i2);
                }
            } else if (C1820x.m10022Fn()) {
                this.logger.m10036i("MaxAdPlacer", "Unable to render ad at position: " + i2);
            }
        } else {
            if (C1820x.m10022Fn()) {
                this.logger.m10036i("MaxAdPlacer", "Unable to render ad at position: " + i2 + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                return;
            }
            return;
        }
        for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
            if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (m7455yl.getParent() != null) {
            ((ViewGroup) m7455yl.getParent()).removeView(m7455yl);
        }
        viewGroup.addView(m7455yl, -1, -1);
    }

    public void updateFillablePositions(int i2, int i3) {
        this.aYV.m8225Q(i2, i3);
        if (i2 == -1 || i3 == -1) {
            return;
        }
        m10085MN();
    }

    public int getAdjustedCount(int i2) {
        return this.aYV.getAdjustedCount(i2);
    }

    public int getAdjustedPosition(int i2) {
        return this.aYV.getAdjustedPosition(i2);
    }

    public int getOriginalPosition(int i2) {
        return this.aYV.getOriginalPosition(i2);
    }

    public void insertItem(int i2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Inserting item at position: " + i2);
        }
        this.aYV.insertItem(i2);
    }

    public void removeItem(final int i2) {
        List emptyList;
        if (isFilledPosition(i2)) {
            emptyList = Collections.singletonList(Integer.valueOf(i2));
        } else {
            emptyList = Collections.emptyList();
        }
        m10088a(emptyList, new Runnable() { // from class: com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MaxAdPlacer.this.m10089hb(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public /* synthetic */ void m10089hb(int i2) {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Removing item at position: " + i2);
        }
        this.aYV.removeItem(i2);
    }

    public void moveItem(int i2, int i3) {
        this.aYV.moveItem(i2, i3);
    }

    /* renamed from: MN */
    private void m10085MN() {
        int m8230yM;
        while (this.aYW.m8232yO() && (m8230yM = this.aYV.m8230yM()) != -1) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("MaxAdPlacer", "Placing ad at position: " + m8230yM);
            }
            this.aYV.m8226a(this.aYW.m8233yP(), m8230yM);
            Listener listener = this.aYX;
            if (listener != null) {
                listener.onAdLoaded(m8230yM);
            }
        }
    }

    /* renamed from: a */
    private void m10088a(Collection<Integer> collection, Runnable runnable) {
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            this.aYW.destroyAd(this.aYV.m8228gq(it.next().intValue()));
        }
        runnable.run();
        if (collection.isEmpty()) {
            return;
        }
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
        }
        if (this.aYX != null) {
            Iterator<Integer> it2 = collection.iterator();
            while (it2.hasNext()) {
                this.aYX.onAdRemoved(it2.next().intValue());
            }
        }
    }

    @Override // com.applovin.impl.mediation.nativeAds.p097a.C1643b.a
    public void onNativeAdLoaded() {
        if (C1820x.m10022Fn()) {
            this.logger.m10033f("MaxAdPlacer", "Native ad enqueued");
        }
        m10085MN();
    }

    @Override // com.applovin.impl.mediation.nativeAds.p097a.C1643b.a
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (C1820x.m10022Fn()) {
            this.logger.m10036i("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    @Override // com.applovin.impl.mediation.nativeAds.p097a.C1643b.a
    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.aYX;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.impl.mediation.nativeAds.p097a.C1643b.a
    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.aYX;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }
}
