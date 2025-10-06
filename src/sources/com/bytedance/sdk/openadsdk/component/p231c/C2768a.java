package com.bytedance.sdk.openadsdk.component.p231c;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b;

/* compiled from: PAGInterstitialAdWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.c.a */
/* loaded from: classes2.dex */
public class C2768a implements InterfaceC2671b {

    /* renamed from: a */
    private final PAGInterstitialAdInteractionListener f9964a;

    public C2768a(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.f9964a = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b
    /* renamed from: a */
    public void mo14023a() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.f9964a;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b
    /* renamed from: b */
    public void mo14024b() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.f9964a;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.p218b.InterfaceC2671b
    /* renamed from: c */
    public void mo14025c() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.f9964a;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }
}
