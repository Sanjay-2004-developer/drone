package com.bytedance.sdk.openadsdk.apiImpl.d;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.aa;

/* compiled from: PARewardedAdListenerAdapter.java */
/* loaded from: classes2.dex */
public class b implements PAGRewardedAdLoadListener {

    /* renamed from: a, reason: collision with root package name */
    private final PAGRewardedAdLoadListener f4508a;

    public b(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.f4508a = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.b
    public void onError(final int i2, final String str) {
        if (this.f4508a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.d.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f4508a != null) {
                    b.this.f4508a.onError(i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.f4508a == null) {
            return;
        }
        aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.d.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f4508a != null) {
                    b.this.f4508a.onAdLoaded(pAGRewardedAd);
                }
            }
        });
    }
}
