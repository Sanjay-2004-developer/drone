package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.C3162aa;

/* compiled from: PAGNativeFeedAdWrapperListenerImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.g */
/* loaded from: classes2.dex */
public class C2684g implements InterfaceC2681f {

    /* renamed from: a */
    private final PAGNativeAdInteractionListener f9383a;

    public C2684g(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.f9383a = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2681f
    /* renamed from: a */
    public void mo14083a(View view, PAGNativeAd pAGNativeAd) {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (C2684g.this.f9383a != null) {
                    C2684g.this.f9383a.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2681f
    /* renamed from: b */
    public void mo14085b(View view, PAGNativeAd pAGNativeAd) {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.g.2
            @Override // java.lang.Runnable
            public void run() {
                if (C2684g.this.f9383a != null) {
                    C2684g.this.f9383a.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2681f
    /* renamed from: a */
    public void mo14084a(PAGNativeAd pAGNativeAd) {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.g.3
            @Override // java.lang.Runnable
            public void run() {
                if (C2684g.this.f9383a != null) {
                    C2684g.this.f9383a.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2681f
    /* renamed from: a */
    public void mo14082a() {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.apiImpl.feed.g.4
            @Override // java.lang.Runnable
            public void run() {
                if (C2684g.this.f9383a != null) {
                    C2684g.this.f9383a.onAdDismissed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.InterfaceC2681f
    /* renamed from: b */
    public boolean mo14086b() {
        return this.f9383a != null;
    }
}
