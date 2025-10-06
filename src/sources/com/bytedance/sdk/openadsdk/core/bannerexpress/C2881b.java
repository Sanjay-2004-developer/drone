package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;

/* compiled from: PAGBannerAdWrapper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.b */
/* loaded from: classes2.dex */
public class C2881b implements PAGBannerAdWrapperListener {

    /* renamed from: a */
    private final PAGBannerAdInteractionListener f10938a;

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
    public void onRenderFail(View view, String str, int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
    public void onRenderSuccess(View view, float f2, float f3) {
    }

    public C2881b(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.f10938a = pAGBannerAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
    public void onAdClicked(View view, int i2) {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.f10938a;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
    public void onAdShow(View view, int i2) {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.f10938a;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener
    public void onAdDismissed() {
        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = this.f10938a;
        if (pAGBannerAdInteractionListener != null) {
            pAGBannerAdInteractionListener.onAdDismissed();
        }
    }
}
