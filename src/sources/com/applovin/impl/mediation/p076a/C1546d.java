package com.applovin.impl.mediation.p076a;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.mediation.p077b.C1563c;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.AbstractC1792a;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.hybridAds.MaxHybridMRecAdActivity;
import com.applovin.mediation.hybridAds.MaxHybridNativeAdActivity;

/* renamed from: com.applovin.impl.mediation.a.d */
/* loaded from: classes.dex */
public class C1546d {
    private final C1760n sdk;

    public C1546d(C1760n c1760n) {
        this.sdk = c1760n;
    }

    /* renamed from: a */
    public void m7310a(C1563c c1563c, Activity activity, MaxAdapterListener maxAdapterListener) {
        AbstractC1812u.m9879LF();
        if (activity == null) {
            activity = this.sdk.m9104BM().m8419Az();
        }
        if (c1563c.getNativeAd() != null) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MaxHybridAdService", "Showing fullscreen native ad...");
            }
            this.sdk.m9104BM().m8420a(new b(c1563c, this.sdk, maxAdapterListener));
            activity.startActivity(new Intent(activity, (Class<?>) MaxHybridNativeAdActivity.class));
            return;
        }
        if (c1563c.getAdView() != null) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("MaxHybridAdService", "Showing fullscreen MREC ad...");
            }
            this.sdk.m9104BM().m8420a(new a(c1563c, this.sdk, maxAdapterListener));
            activity.startActivity(new Intent(activity, (Class<?>) MaxHybridMRecAdActivity.class));
            return;
        }
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener) maxAdapterListener).onInterstitialAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
        } else {
            if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
                ((MaxAppOpenAdapterListener) maxAdapterListener).onAppOpenAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
                return;
            }
            throw new IllegalStateException("Failed to display hybrid ad: neither native nor adview ad");
        }
    }

    /* renamed from: com.applovin.impl.mediation.a.d$b */
    private static class b extends AbstractC1792a {
        private final MaxAdapterListener aur;
        private final C1563c aut;
        private final C1760n sdk;

        public b(C1563c c1563c, C1760n c1760n, MaxAdapterListener maxAdapterListener) {
            this.aut = c1563c;
            this.sdk = c1760n;
            this.aur = maxAdapterListener;
        }

        @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxHybridNativeAdActivity) {
                ((MaxHybridNativeAdActivity) activity).m10065a(this.aut.m7412xG(), this.aut.getNativeAd(), this.sdk, this.aur);
            }
        }

        @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if ((activity instanceof MaxHybridNativeAdActivity) && !activity.isChangingConfigurations() && this.aut.m7420xP().get()) {
                this.sdk.m9104BM().m8421b(this);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.a.d$a */
    private static class a extends AbstractC1792a {
        private final MaxAdapterListener aur;
        private final C1563c aut;
        private final C1760n sdk;

        public a(C1563c c1563c, C1760n c1760n, MaxAdapterListener maxAdapterListener) {
            this.aut = c1563c;
            this.sdk = c1760n;
            this.aur = maxAdapterListener;
        }

        @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxHybridMRecAdActivity) {
                ((MaxHybridMRecAdActivity) activity).m10063a(this.aut.m7412xG(), this.aut.getAdView(), this.sdk, this.aur);
            }
        }

        @Override // com.applovin.impl.sdk.utils.AbstractC1792a, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if ((activity instanceof MaxHybridMRecAdActivity) && !activity.isChangingConfigurations() && this.aut.m7420xP().get()) {
                this.sdk.m9104BM().m8421b(this);
            }
        }
    }
}
