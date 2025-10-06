package com.bytedance.sdk.openadsdk.apiImpl.feed;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGNativeAdLoadListenerAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.e */
/* loaded from: classes2.dex */
public class C2680e implements PAGNativeAdLoadListener {

    /* renamed from: a */
    private final PAGNativeAdLoadListener f9368a;

    public C2680e(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.f9368a = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f9368a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.e.1
            @Override // java.lang.Runnable
            public void run() {
                C2680e.this.f9368a.onError(i2, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.f9368a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.e.2
            @Override // java.lang.Runnable
            public void run() {
                C2680e.this.f9368a.onAdLoaded(pAGNativeAd);
            }
        });
    }
}
