package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: PAGNativeAdDataImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.d */
/* loaded from: classes2.dex */
public class C2679d implements PAGNativeAdData {

    /* renamed from: a */
    private final C2676a f9367a;

    public C2679d(C2676a c2676a) {
        this.f9367a = c2676a;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14053c();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14054d();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14055e();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14056f();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14057g();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14060j();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        if (AbstractC2944q.m16212c(this.f9367a.f9335a)) {
            return PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo;
        }
        return PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdChoicesView() {
        C2676a c2676a = this.f9367a;
        if (c2676a != null) {
            return c2676a.m14061k();
        }
        return null;
    }
}
