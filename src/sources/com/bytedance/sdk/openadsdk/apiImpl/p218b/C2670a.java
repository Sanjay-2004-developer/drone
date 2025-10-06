package com.bytedance.sdk.openadsdk.apiImpl.p218b;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGInterstitialAdListenerAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.b.a */
/* loaded from: classes2.dex */
public class C2670a implements PAGInterstitialAdLoadListener {

    /* renamed from: a */
    private final PAGInterstitialAdLoadListener f9317a;

    public C2670a(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.f9317a = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f9317a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2670a.this.f9317a != null) {
                    C2670a.this.f9317a.onError(i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.f9317a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.b.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C2670a.this.f9317a != null) {
                    C2670a.this.f9317a.onAdLoaded(pAGInterstitialAd);
                }
            }
        });
    }
}
