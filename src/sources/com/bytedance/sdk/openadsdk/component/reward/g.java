package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

/* compiled from: PAGRewardProxyListener.java */
/* loaded from: classes2.dex */
public class g implements PAGRewardedAdLoadListener {

    /* renamed from: a, reason: collision with root package name */
    final PAGRewardedAdLoadListener f5554a;

    public g(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.f5554a = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.b
    public void onError(final int i2, final String str) {
        if (this.f5554a != null) {
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.1
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.f5554a != null) {
                        g.this.f5554a.onError(i2, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.f5554a != null) {
            aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.g.2
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.f5554a != null) {
                        g.this.f5554a.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }
}
