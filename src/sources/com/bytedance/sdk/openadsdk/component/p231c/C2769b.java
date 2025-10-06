package com.bytedance.sdk.openadsdk.component.p231c;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGInterstitialProxyListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.c.b */
/* loaded from: classes2.dex */
public class C2769b implements PAGInterstitialAdLoadListener {

    /* renamed from: a */
    final PAGInterstitialAdLoadListener f9967a;

    public C2769b(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.f9967a = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f9967a != null) {
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.c.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C2769b.this.f9967a != null) {
                        C2769b.this.f9967a.onError(i2, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.f9967a != null) {
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.c.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C2769b.this.f9967a != null) {
                        C2769b.this.f9967a.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }
}
