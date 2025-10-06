package com.applovin.impl.sdk.utils;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.p101ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p101ad.InterfaceC1697h;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.mediationsdk.testSuite.adBridge.C7123b;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.utils.m */
/* loaded from: classes.dex */
public class C1804m {
    private static boolean aVO = true;
    private static boolean aVP = true;

    /* renamed from: bj */
    public static void m9772bj(boolean z) {
        aVO = z;
    }

    /* renamed from: bk */
    public static void m9773bk(boolean z) {
        aVP = z;
    }

    /* renamed from: a */
    public static void m9735a(final AppLovinAdDisplayListener appLovinAdDisplayListener, final String str) {
        if (appLovinAdDisplayListener instanceof InterfaceC1697h) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    C1804m.m9763b(AppLovinAdDisplayListener.this, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9763b(AppLovinAdDisplayListener appLovinAdDisplayListener, String str) {
        ((InterfaceC1697h) appLovinAdDisplayListener).onAdDisplayFailed(str);
    }

    /* renamed from: a */
    public static void m9734a(final AppLovinAdDisplayListener appLovinAdDisplayListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9784d(AppLovinAdDisplayListener.this, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m9784d(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdDisplayListener.adDisplayed(m9797g(appLovinAd));
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being displayed", th);
            m9800g("adDisplayed", th);
        }
    }

    /* renamed from: b */
    public static void m9762b(final AppLovinAdDisplayListener appLovinAdDisplayListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9778c(AppLovinAdDisplayListener.this, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m9778c(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdDisplayListener.adHidden(m9797g(appLovinAd));
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being hidden", th);
            m9800g("adHidden", th);
        }
    }

    /* renamed from: a */
    public static void m9733a(final AppLovinAdClickListener appLovinAdClickListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdClickListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9761b(AppLovinAdClickListener.this, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9761b(AppLovinAdClickListener appLovinAdClickListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdClickListener.adClicked(m9797g(appLovinAd));
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being clicked", th);
            m9800g("adClicked", th);
        }
    }

    /* renamed from: a */
    public static void m9738a(final AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9766b(AppLovinAdVideoPlaybackListener.this, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9766b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdVideoPlaybackListener.videoPlaybackBegan(m9797g(appLovinAd));
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback began", th);
        }
    }

    /* renamed from: a */
    public static void m9739a(final AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd, final double d2, final boolean z) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9767b(AppLovinAdVideoPlaybackListener.this, appLovinAd, d2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9767b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, double d2, boolean z) {
        try {
            appLovinAdVideoPlaybackListener.videoPlaybackEnded(m9797g(appLovinAd), d2, z);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback ended", th);
        }
    }

    /* renamed from: a */
    public static void m9708a(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9792f(AppLovinAdViewEventListener.this, appLovinAd, appLovinAdView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m9792f(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adOpenedFullscreen(m9797g(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen opened event", th);
        }
    }

    /* renamed from: b */
    public static void m9753b(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9787e(AppLovinAdViewEventListener.this, appLovinAd, appLovinAdView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m9787e(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adClosedFullscreen(m9797g(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen closed event", th);
        }
    }

    /* renamed from: c */
    public static void m9775c(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9781d(AppLovinAdViewEventListener.this, appLovinAd, appLovinAdView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m9781d(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adLeftApplication(m9797g(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about application leave event", th);
        }
    }

    /* renamed from: a */
    public static void m9709a(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView, final AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9754b(AppLovinAdViewEventListener.this, appLovinAd, appLovinAdView, appLovinAdViewDisplayErrorCode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9754b(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        try {
            appLovinAdViewEventListener.adFailedToDisplay(m9797g(appLovinAd), appLovinAdView, appLovinAdViewDisplayErrorCode);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad event listener about display failed event", th);
        }
    }

    /* renamed from: a */
    public static void m9737a(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map<String, String> map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9795f(AppLovinAdRewardListener.this, appLovinAd, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m9795f(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userRewardVerified(m9797g(appLovinAd), map);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad reward listener about successful reward validation request", th);
        }
    }

    /* renamed from: b */
    public static void m9765b(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map<String, String> map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9790e(AppLovinAdRewardListener.this, appLovinAd, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m9790e(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userOverQuota(m9797g(appLovinAd), map);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad reward listener about exceeding quota", th);
        }
    }

    /* renamed from: c */
    public static void m9779c(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map<String, String> map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9785d(AppLovinAdRewardListener.this, appLovinAd, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m9785d(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userRewardRejected(m9797g(appLovinAd), map);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request being rejected", th);
        }
    }

    /* renamed from: a */
    public static void m9736a(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final int i2) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9764b(AppLovinAdRewardListener.this, appLovinAd, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9764b(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, int i2) {
        try {
            appLovinAdRewardListener.validationRequestFailed(m9797g(appLovinAd), i2);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request failing", th);
        }
    }

    /* renamed from: a */
    public static void m9713a(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9719a(maxAdListener, maxAd, false, false);
    }

    /* renamed from: a */
    public static void m9719a(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9805h(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static /* synthetic */ void m9805h(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxAdListener.onAdLoaded(maxAd);
                return;
            } catch (Throwable th) {
                m9742a(C7123b.f16630j, th, z);
                m9800g("maxAdLoaded", th);
                return;
            }
        }
        maxAdListener.onAdLoaded(maxAd);
    }

    /* renamed from: a */
    public static void m9720a(MaxAdListener maxAdListener, String str, MaxError maxError) {
        m9721a(maxAdListener, str, maxError, false);
    }

    /* renamed from: a */
    public static void m9721a(MaxAdListener maxAdListener, String str, MaxError maxError, boolean z) {
        m9722a(maxAdListener, str, maxError, z, false);
    }

    /* renamed from: a */
    public static void m9722a(final MaxAdListener maxAdListener, final String str, final MaxError maxError, final boolean z, boolean z2) {
        if (str == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9747a(z, maxAdListener, str, maxError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9747a(boolean z, MaxAdListener maxAdListener, String str, MaxError maxError) {
        if (m9774bl(z)) {
            try {
                maxAdListener.onAdLoadFailed(str, maxError);
                return;
            } catch (Throwable th) {
                m9742a(C7123b.f16622b, th, z);
                m9800g("maxAdLoadFailed", th);
                return;
            }
        }
        maxAdListener.onAdLoadFailed(str, maxError);
    }

    /* renamed from: b */
    public static void m9757b(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9758b(maxAdListener, maxAd, false, false);
    }

    /* renamed from: b */
    public static void m9758b(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9801g(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static /* synthetic */ void m9801g(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxAdListener.onAdDisplayed(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onAdDisplayed", th, z);
                m9800g("maxAdDisplayed", th);
                return;
            }
        }
        maxAdListener.onAdDisplayed(maxAd);
    }

    /* renamed from: c */
    public static void m9776c(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9777c(maxAdListener, maxAd, false, false);
    }

    /* renamed from: c */
    public static void m9777c(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9796f(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ void m9796f(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxAdListener.onAdHidden(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onAdHidden", th, z);
                m9800g("maxAdHidden", th);
                return;
            }
        }
        maxAdListener.onAdHidden(maxAd);
    }

    /* renamed from: d */
    public static void m9782d(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9783d(maxAdListener, maxAd, false, false);
    }

    /* renamed from: d */
    public static void m9783d(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9791e(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ void m9791e(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxAdListener.onAdClicked(maxAd);
                return;
            } catch (Throwable th) {
                m9742a(C7123b.f16626f, th, z);
                m9800g("maxAdClicked", th);
                return;
            }
        }
        maxAdListener.onAdClicked(maxAd);
    }

    /* renamed from: a */
    public static void m9714a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        m9715a(maxAdListener, maxAd, maxError, false);
    }

    /* renamed from: a */
    public static void m9715a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError, boolean z) {
        m9716a(maxAdListener, maxAd, maxError, z, false);
    }

    /* renamed from: a */
    public static void m9716a(final MaxAdListener maxAdListener, final MaxAd maxAd, final MaxError maxError, final boolean z, boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9745a(z, maxAdListener, maxAd, maxError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9745a(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        if (m9774bl(z)) {
            try {
                maxAdListener.onAdDisplayFailed(maxAd, maxError);
                return;
            } catch (Throwable th) {
                m9742a("onAdDisplayFailed", th, z);
                m9800g("maxAdDisplayFailed", th);
                return;
            }
        }
        maxAdListener.onAdDisplayFailed(maxAd, maxError);
    }

    /* renamed from: a */
    public static void m9725a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        m9726a(maxAdRevenueListener, maxAd, false);
    }

    /* renamed from: a */
    public static void m9726a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd, boolean z) {
        m9727a(maxAdRevenueListener, maxAd, z, false);
    }

    /* renamed from: a */
    public static void m9727a(final MaxAdRevenueListener maxAdRevenueListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxAdRevenueListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9749a(z, maxAdRevenueListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9749a(boolean z, MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxAdRevenueListener.onAdRevenuePaid(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onAdRevenuePaid", th, z);
                m9800g("maxAdPaidRevenue", th);
                return;
            }
        }
        maxAdRevenueListener.onAdRevenuePaid(maxAd);
    }

    /* renamed from: a */
    public static void m9723a(MaxAdRequestListener maxAdRequestListener, String str) {
        m9724a(maxAdRequestListener, str, false, false);
    }

    /* renamed from: a */
    public static void m9724a(final MaxAdRequestListener maxAdRequestListener, final String str, final boolean z, boolean z2) {
        if (str == null || maxAdRequestListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9748a(z, maxAdRequestListener, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9748a(boolean z, MaxAdRequestListener maxAdRequestListener, String str) {
        if (m9774bl(z)) {
            try {
                maxAdRequestListener.onAdRequestStarted(str);
                return;
            } catch (Throwable th) {
                m9742a("onAdRequestStarted", th, z);
                m9800g("maxAdRequestStarted", th);
                return;
            }
        }
        maxAdRequestListener.onAdRequestStarted(str);
    }

    /* renamed from: a */
    public static void m9712a(final MaxAdExpirationListener maxAdExpirationListener, final MaxAd maxAd, final MaxAd maxAd2, final boolean z, boolean z2) {
        if (maxAd == null || maxAd2 == null || maxAdExpirationListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9743a(z, maxAdExpirationListener, maxAd, maxAd2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9743a(boolean z, MaxAdExpirationListener maxAdExpirationListener, MaxAd maxAd, MaxAd maxAd2) {
        if (m9774bl(z)) {
            try {
                maxAdExpirationListener.onExpiredAdReloaded(maxAd, maxAd2);
                return;
            } catch (Throwable th) {
                m9742a("onExpiredAdReloaded", th, z);
                m9800g("maxExpiredAdReloaded", th);
                return;
            }
        }
        maxAdExpirationListener.onExpiredAdReloaded(maxAd, maxAd2);
    }

    /* renamed from: e */
    public static void m9788e(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9789e(maxAdListener, maxAd, false, false);
    }

    /* renamed from: e */
    public static void m9789e(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxRewardedAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9786d(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ void m9786d(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                ((MaxRewardedAdListener) maxAdListener).onRewardedVideoStarted(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onRewardedVideoStarted", th, z);
                return;
            }
        }
        ((MaxRewardedAdListener) maxAdListener).onRewardedVideoStarted(maxAd);
    }

    /* renamed from: f */
    public static void m9793f(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9794f(maxAdListener, maxAd, false, false);
    }

    /* renamed from: f */
    public static void m9794f(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxRewardedAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9780c(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m9780c(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                ((MaxRewardedAdListener) maxAdListener).onRewardedVideoCompleted(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onRewardedVideoCompleted", th, z);
                return;
            }
        }
        ((MaxRewardedAdListener) maxAdListener).onRewardedVideoCompleted(maxAd);
    }

    /* renamed from: a */
    public static void m9717a(MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        m9718a(maxAdListener, maxAd, maxReward, false, false);
    }

    /* renamed from: a */
    public static void m9718a(final MaxAdListener maxAdListener, final MaxAd maxAd, final MaxReward maxReward, final boolean z, boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxRewardedAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9746a(z, maxAdListener, maxAd, maxReward);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9746a(boolean z, MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        if (m9774bl(z)) {
            try {
                ((MaxRewardedAdListener) maxAdListener).onUserRewarded(maxAd, maxReward);
                return;
            } catch (Throwable th) {
                m9742a("onUserRewarded", th, z);
                m9800g("maxRewardedUser", th);
                return;
            }
        }
        ((MaxRewardedAdListener) maxAdListener).onUserRewarded(maxAd, maxReward);
    }

    /* renamed from: g */
    public static void m9798g(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9799g(maxAdListener, maxAd, false, false);
    }

    /* renamed from: g */
    public static void m9799g(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxAdViewAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9770b(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9770b(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                ((MaxAdViewAdListener) maxAdListener).onAdExpanded(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onAdExpanded", th, z);
                return;
            }
        }
        ((MaxAdViewAdListener) maxAdListener).onAdExpanded(maxAd);
    }

    /* renamed from: h */
    public static void m9802h(MaxAdListener maxAdListener, MaxAd maxAd) {
        m9803h(maxAdListener, maxAd, false, false);
    }

    /* renamed from: h */
    public static void m9803h(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxAdViewAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9744a(z, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9744a(boolean z, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                ((MaxAdViewAdListener) maxAdListener).onAdCollapsed(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onAdCollapsed", th, z);
                return;
            }
        }
        ((MaxAdViewAdListener) maxAdListener).onAdCollapsed(maxAd);
    }

    /* renamed from: a */
    public static void m9731a(final MaxNativeAdListener maxNativeAdListener, final MaxNativeAdView maxNativeAdView, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9751a(z, maxNativeAdListener, maxNativeAdView, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9751a(boolean z, MaxNativeAdListener maxNativeAdListener, MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxNativeAdListener.onNativeAdLoaded(maxNativeAdView, maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onNativeAdLoaded", th, z);
                m9800g("maxNativeAdLoaded", th);
                return;
            }
        }
        maxNativeAdListener.onNativeAdLoaded(maxNativeAdView, maxAd);
    }

    /* renamed from: a */
    public static void m9732a(final MaxNativeAdListener maxNativeAdListener, final String str, final MaxError maxError, final boolean z, boolean z2) {
        if (str == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9752a(z, maxNativeAdListener, str, maxError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9752a(boolean z, MaxNativeAdListener maxNativeAdListener, String str, MaxError maxError) {
        if (m9774bl(z)) {
            try {
                maxNativeAdListener.onNativeAdLoadFailed(str, maxError);
                return;
            } catch (Throwable th) {
                m9742a("onNativeAdLoadFailed", th, z);
                m9800g("maxNativeAdLoadFailed", th);
                return;
            }
        }
        maxNativeAdListener.onNativeAdLoadFailed(str, maxError);
    }

    /* renamed from: a */
    public static void m9730a(final MaxNativeAdListener maxNativeAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9771b(z, maxNativeAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9771b(boolean z, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxNativeAdListener.onNativeAdClicked(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onNativeAdClicked", th, z);
                m9800g("maxNativeAdClicked", th);
                return;
            }
        }
        maxNativeAdListener.onNativeAdClicked(maxAd);
    }

    /* renamed from: b */
    public static void m9760b(final MaxNativeAdListener maxNativeAdListener, final MaxAd maxAd, final boolean z, boolean z2) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                C1804m.m9750a(z, maxNativeAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9750a(boolean z, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd) {
        if (m9774bl(z)) {
            try {
                maxNativeAdListener.onNativeAdExpired(maxAd);
                return;
            } catch (Throwable th) {
                m9742a("onNativeAdExpired", th, z);
                m9800g("maxNativeAdExpired", th);
                return;
            }
        }
        maxNativeAdListener.onNativeAdExpired(maxAd);
    }

    /* renamed from: a */
    public static void m9740a(final AppLovinPostbackListener appLovinPostbackListener, final String str) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    C1804m.m9768b(AppLovinPostbackListener.this, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9768b(AppLovinPostbackListener appLovinPostbackListener, String str) {
        try {
            appLovinPostbackListener.onPostbackSuccess(str);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + str + ") executed", th);
        }
    }

    /* renamed from: a */
    public static void m9741a(final AppLovinPostbackListener appLovinPostbackListener, final String str, final int i2) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    C1804m.m9769b(AppLovinPostbackListener.this, str, i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9769b(AppLovinPostbackListener appLovinPostbackListener, String str, int i2) {
        try {
            appLovinPostbackListener.onPostbackFailure(str, i2);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + str + ") failing to execute with error code (" + i2 + "):", th);
        }
    }

    /* renamed from: a */
    public static void m9711a(final AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, final AppLovinError appLovinError) {
        if (appLovinNativeAdLoadListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    C1804m.m9756b(AppLovinNativeAdLoadListener.this, appLovinError);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9756b(AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, AppLovinError appLovinError) {
        try {
            appLovinNativeAdLoadListener.onNativeAdLoadFailed(appLovinError);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad failing to load", th);
            m9800g("nativeAdLoadFailed", th);
        }
    }

    /* renamed from: a */
    public static void m9710a(final AppLovinNativeAdEventListener appLovinNativeAdEventListener, final AppLovinNativeAd appLovinNativeAd) {
        if (appLovinNativeAdEventListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    C1804m.m9755b(AppLovinNativeAdEventListener.this, appLovinNativeAd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9755b(AppLovinNativeAdEventListener appLovinNativeAdEventListener, AppLovinNativeAd appLovinNativeAd) {
        try {
            appLovinNativeAdEventListener.onNativeAdClicked(appLovinNativeAd);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad click", th);
            m9800g("nativeAdClicked", th);
        }
    }

    /* renamed from: a */
    public static void m9728a(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        m9729a(maxAdReviewListener, str, maxAd, false);
    }

    /* renamed from: a */
    public static void m9729a(final MaxAdReviewListener maxAdReviewListener, final String str, final MaxAd maxAd, boolean z) {
        if (maxAdReviewListener != null) {
            AppLovinSdkUtils.runOnUiThread(z, new Runnable() { // from class: com.applovin.impl.sdk.utils.m$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    C1804m.m9759b(MaxAdReviewListener.this, str, maxAd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m9759b(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        try {
            maxAdReviewListener.onCreativeIdGenerated(str, maxAd);
        } catch (Throwable th) {
            C1820x.m10027e("ListenerCallbackInvoker", "Unable to notify Ad Review creative id generated", th);
            m9800g("adReviewCreativeIdGenerated", th);
        }
    }

    /* renamed from: g */
    private static AppLovinAd m9797g(AppLovinAd appLovinAd) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        return appLovinAdImpl.getDummyAd() != null ? appLovinAdImpl.getDummyAd() : appLovinAd;
    }

    /* renamed from: a */
    private static void m9742a(String str, Throwable th, boolean z) {
        if (z) {
            m9804h(str, th);
        } else {
            m9806i(str, th);
        }
    }

    /* renamed from: h */
    private static void m9804h(String str, Throwable th) {
        C1820x.m10027e("ListenerCallbackInvoker", "Error in publisher callback '" + str + "'", th);
    }

    /* renamed from: i */
    private static void m9806i(String str, Throwable th) {
        C1820x.m10028f("ListenerCallbackInvoker", "Error in internal callback '" + str + "'", th);
    }

    /* renamed from: bl */
    private static boolean m9774bl(boolean z) {
        return z ? aVO : aVP;
    }

    /* renamed from: g */
    private static void m9800g(String str, Throwable th) {
        if (C1760n.aAC != null) {
            C1760n.aAC.m9156Cs().m9562d("ListenerCallbackInvoker", str, th);
        }
    }
}
