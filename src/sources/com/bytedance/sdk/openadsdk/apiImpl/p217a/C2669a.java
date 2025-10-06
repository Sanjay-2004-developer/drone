package com.bytedance.sdk.openadsdk.apiImpl.p217a;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGBannerAdListenerAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.a.a */
/* loaded from: classes2.dex */
public class C2669a implements PAGBannerAdLoadListener {

    /* renamed from: a */
    private final PAGBannerAdLoadListener f9311a;

    public C2669a(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.f9311a = pAGBannerAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f9311a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                C2669a.this.f9311a.onError(i2, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGBannerAd pAGBannerAd) {
        if (this.f9311a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                C2669a.this.f9311a.onAdLoaded(pAGBannerAd);
            }
        });
    }
}
