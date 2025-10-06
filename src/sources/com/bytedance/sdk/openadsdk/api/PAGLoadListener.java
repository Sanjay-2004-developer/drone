package com.bytedance.sdk.openadsdk.api;

import com.bytedance.sdk.openadsdk.common.InterfaceC2754b;

/* loaded from: classes2.dex */
public interface PAGLoadListener<Ad> extends InterfaceC2754b {
    void onAdLoaded(Ad ad);

    @Override // com.bytedance.sdk.openadsdk.common.InterfaceC2754b
    void onError(int i2, String str);
}
