package com.applovin.impl.mediation.nativeAds;

import android.view.View;
import com.applovin.impl.mediation.ads.C1559b;
import java.util.List;

/* loaded from: classes.dex */
public class MaxNativeAdImpl {
    private C1559b adViewTracker;
    private List<View> clickableViews;

    public void setClickableViews(List<View> list) {
        this.clickableViews = list;
    }

    public List<View> getClickableViews() {
        return this.clickableViews;
    }

    public void setAdViewTracker(C1559b c1559b) {
        this.adViewTracker = c1559b;
    }

    public C1559b getAdViewTracker() {
        return this.adViewTracker;
    }
}
