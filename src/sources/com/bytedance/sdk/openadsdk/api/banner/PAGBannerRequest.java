package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* loaded from: classes2.dex */
public class PAGBannerRequest extends PAGRequest {

    /* renamed from: a */
    private PAGBannerSize f9240a;

    public PAGBannerRequest(PAGBannerSize pAGBannerSize) {
        this.f9240a = pAGBannerSize;
    }

    public PAGBannerSize getAdSize() {
        return this.f9240a;
    }

    public void setAdSize(PAGBannerSize pAGBannerSize) {
        this.f9240a = pAGBannerSize;
    }
}
