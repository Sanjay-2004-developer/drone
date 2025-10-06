package com.bytedance.sdk.openadsdk.component.c;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

/* compiled from: PAGInterstitialProxyListener.java */
/* loaded from: classes2.dex */
public class b implements PAGInterstitialAdLoadListener {

    /* renamed from: a, reason: collision with root package name */
    final PAGInterstitialAdLoadListener f5114a;

    public b(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.f5114a = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.b
    public void onError(final int i2, final String str) {
        if (this.f5114a != null) {
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.c.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.f5114a != null) {
                        b.this.f5114a.onError(i2, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.f5114a != null) {
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.c.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.f5114a != null) {
                        b.this.f5114a.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }
}
