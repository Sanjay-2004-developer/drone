package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGRewardProxyListener.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.g */
/* loaded from: classes2.dex */
public class C2812g implements PAGRewardedAdLoadListener {

    /* renamed from: a */
    final PAGRewardedAdLoadListener f10485a;

    public C2812g(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.f10485a = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f10485a != null) {
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C2812g.this.f10485a != null) {
                        C2812g.this.f10485a.onError(i2, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.f10485a != null) {
            C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C2812g.this.f10485a != null) {
                        C2812g.this.f10485a.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }
}
