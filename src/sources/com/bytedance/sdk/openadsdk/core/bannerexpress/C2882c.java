package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;

/* compiled from: PAGBannerVideoAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.bannerexpress.c */
/* loaded from: classes2.dex */
public class C2882c extends C2880a {
    public C2882c(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        super(context, abstractC2944q, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a
    /* renamed from: a */
    public void mo15583a(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        this.f10897a = new BannerExpressVideoView(context, abstractC2944q, adSlot);
        this.f10897a.addOnAttachStateChangeListener(this.f10902f);
    }

    /* renamed from: c */
    public C3137a m15593c() {
        if (this.f10897a != null) {
            return ((BannerExpressVideoView) this.f10897a).getVideoModel();
        }
        return null;
    }
}
