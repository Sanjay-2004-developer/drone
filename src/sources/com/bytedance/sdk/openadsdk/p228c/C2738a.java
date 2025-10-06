package com.bytedance.sdk.openadsdk.p228c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2539w;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.apiImpl.C2668a;
import com.bytedance.sdk.openadsdk.apiImpl.feed.C2680e;
import com.bytedance.sdk.openadsdk.apiImpl.p217a.C2669a;
import com.bytedance.sdk.openadsdk.apiImpl.p218b.C2670a;
import com.bytedance.sdk.openadsdk.apiImpl.p219c.C2672a;
import com.bytedance.sdk.openadsdk.apiImpl.p220d.C2675b;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.nativeexpress.C2973e;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3179n;
import java.lang.reflect.Method;

/* compiled from: ADNFactory.java */
/* renamed from: com.bytedance.sdk.openadsdk.c.a */
/* loaded from: classes2.dex */
public class C2738a implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.c.a.1

            /* renamed from: b */
            private int f9784b;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (C2668a.m14018a(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                C2668a.m14016a(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot build = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                if (pAGAppOpenRequest != null) {
                    this.f9784b = pAGAppOpenRequest.getTimeout();
                }
                final C2672a c2672a = new C2672a(pAGAppOpenAdLoadListener);
                C2668a.m14015a(new AbstractRunnableC2513h("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.c.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Method m13563a;
                        try {
                            if (!C2985o.m16727d().mo16907p() && C3164ac.m18338s()) {
                                c2672a.onError(-18, "Blind mode does not allow requesting ads");
                            } else {
                                if (C2668a.m14017a(c2672a) || (m13563a = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, PAGAppOpenAdLoadListener.class, Integer.TYPE)) == null) {
                                    return;
                                }
                                m13563a.invoke(null, C2985o.m16723a(), build, c2672a, Integer.valueOf(AnonymousClass1.this.f9784b));
                            }
                        } catch (Throwable th) {
                            C2528l.m13483c("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, c2672a, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.c.a.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (C2668a.m14018a(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                C2668a.m14016a(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                if ((pAGBannerRequest != null ? pAGBannerRequest.getAdSize() : null) != null) {
                    codeId.setExpressViewAcceptedSize(r0.getWidth(), r0.getHeight());
                }
                final AdSlot build = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final C2669a c2669a = new C2669a(pAGBannerAdLoadListener);
                C2668a.m14015a(new AbstractRunnableC2513h("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.c.a.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2985o.m16727d().mo16907p() && C3164ac.m18338s()) {
                            c2669a.onError(-18, "Blind mode does not allow requesting ads");
                        } else {
                            if (C2668a.m14017a(c2669a)) {
                                return;
                            }
                            build.setNativeAdType(1);
                            build.setDurationSlotType(1);
                            C2973e.m16656a(C2985o.m16723a()).m16678a(build, 1, c2669a, 5000);
                        }
                    }
                }, c2669a, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.c.a.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (C2668a.m14018a(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final C2680e c2680e = new C2680e(pAGNativeAdLoadListener);
                AdSlot.Builder withBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                C2668a.m14016a(withBid, pAGNativeRequest);
                final AdSlot build = withBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                C2668a.m14015a(new AbstractRunnableC2513h("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.c.a.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2985o.m16727d().mo16907p() && C3164ac.m18338s()) {
                            c2680e.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (C2668a.m14017a(c2680e)) {
                            return;
                        }
                        try {
                            Method m13563a = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadFeed", Context.class, AdSlot.class, PAGNativeAdLoadListener.class);
                            if (m13563a != null) {
                                m13563a.invoke(null, C2985o.m16723a(), build, c2680e);
                            }
                        } catch (Throwable th) {
                            C2528l.m13478b("ADNFactory", "feed component maybe not exist, pls check1", th);
                        }
                    }
                }, c2680e, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.c.a.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (C2668a.m14018a(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                if (!C3179n.m18443a(C3179n.f13216a, "load_reward_ad")) {
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(-17, "Insufficient running memory");
                        return;
                    }
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                C2668a.m14016a(codeId, pAGRewardedRequest);
                final AdSlot build = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final C2675b c2675b = new C2675b(pAGRewardedAdLoadListener);
                C2668a.m14015a(new AbstractRunnableC2513h("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.c.a.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2985o.m16727d().mo16907p() && C3164ac.m18338s()) {
                            c2675b.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (C2668a.m14017a(c2675b)) {
                            return;
                        }
                        try {
                            Method m13563a = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadReward", Context.class, AdSlot.class, PAGRewardedAdLoadListener.class);
                            if (m13563a != null) {
                                m13563a.invoke(null, C2985o.m16723a(), build, c2675b);
                            }
                        } catch (Throwable th) {
                            C2528l.m13478b("ADNFactory", "reward component maybe not exist, pls check1", th);
                        }
                    }
                }, c2675b, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.c.a.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (C2668a.m14018a(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                if (!C3179n.m18443a(C3179n.f13216a, "load_interstitial_ad")) {
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(-17, "Insufficient running memory");
                        return;
                    }
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                C2668a.m14016a(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot build = codeId.build();
                final C2670a c2670a = new C2670a(pAGInterstitialAdLoadListener);
                C2668a.m14015a(new AbstractRunnableC2513h("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.c.a.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!C2985o.m16727d().mo16907p() && C3164ac.m18338s()) {
                            c2670a.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (C2668a.m14017a(c2670a)) {
                            return;
                        }
                        try {
                            Method m13563a = C2539w.m13563a("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadFull", Context.class, AdSlot.class, PAGInterstitialAdLoadListener.class);
                            if (m13563a != null) {
                                m13563a.invoke(null, C2985o.m16723a(), build, c2670a);
                            }
                        } catch (Throwable th) {
                            C2528l.m13478b("ADNFactory", "reward component maybe not exist, pls check2", th);
                        }
                    }
                }, c2670a, build);
            }
        };
    }
}
