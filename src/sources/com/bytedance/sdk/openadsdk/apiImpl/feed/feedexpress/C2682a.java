package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.multipro.p275b.C3137a;

/* compiled from: PAGFeedExpressVideoView.java */
/* renamed from: com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.a */
/* loaded from: classes2.dex */
public class C2682a extends C2683b {
    public C2682a(Context context, AbstractC2944q abstractC2944q, AdSlot adSlot) {
        super(context, abstractC2944q, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.C2683b
    /* renamed from: a */
    protected void mo14089a() {
        this.f9378j = new NativeExpressVideoView(this.f9376h, this.f9389b, this.f9377i, this.f9379k);
        this.f9388a.m16537a(((NativeExpressVideoView) this.f9378j).getVideoController());
        m14102c();
    }

    /* renamed from: b */
    public C3137a m14090b() {
        if (this.f9378j != null) {
            return ((NativeExpressVideoView) this.f9378j).getVideoModel();
        }
        return null;
    }
}
