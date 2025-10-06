package com.bytedance.sdk.openadsdk.apiImpl.p219c;

import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGAppOpenAdListenerAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.c.a */
/* loaded from: classes2.dex */
public class C2672a implements PAGAppOpenAdLoadListener {

    /* renamed from: a */
    private final PAGAppOpenAdLoadListener f9323a;

    public C2672a(PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        this.f9323a = pAGAppOpenAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    public void onError(final int i2, final String str) {
        if (this.f9323a == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2672a.this.f9323a != null) {
                    C2672a.this.f9323a.onError(i2, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdLoaded(final PAGAppOpenAd pAGAppOpenAd) {
        if (this.f9323a == null) {
            return;
        }
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (C2672a.this.f9323a != null) {
                    C2672a.this.f9323a.onAdLoaded(pAGAppOpenAd);
                }
            }
        });
    }
}
