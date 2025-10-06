package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: PAGBannerVideoAdImpl.java */
/* loaded from: classes2.dex */
public class c extends a {
    public c(Context context, q qVar, AdSlot adSlot) {
        super(context, qVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.a
    public void a(Context context, q qVar, AdSlot adSlot) {
        this.f5944a = new BannerExpressVideoView(context, qVar, adSlot);
        this.f5944a.addOnAttachStateChangeListener(this.f5949f);
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a c() {
        if (this.f5944a != null) {
            return ((BannerExpressVideoView) this.f5944a).getVideoModel();
        }
        return null;
    }
}
