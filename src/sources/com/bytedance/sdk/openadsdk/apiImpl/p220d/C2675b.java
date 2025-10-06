package com.bytedance.sdk.openadsdk.apiImpl.p220d;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PARewardedAdListenerAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.d.b */
/* loaded from: classes2.dex */
public class C2675b implements PAGRewardedAdLoadListener {

    /* renamed from: a */
    private final PAGRewardedAdLoadListener f9329a;

    public C2675b(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.f9329a = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f9329a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.d.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2675b.this.f9329a != null) {
                    C2675b.this.f9329a.onError(i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.f9329a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.d.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (C2675b.this.f9329a != null) {
                    C2675b.this.f9329a.onAdLoaded(pAGRewardedAd);
                }
            }
        });
    }
}
