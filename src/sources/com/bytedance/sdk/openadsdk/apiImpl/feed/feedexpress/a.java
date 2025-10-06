package com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;

/* compiled from: PAGFeedExpressVideoView.java */
/* loaded from: classes2.dex */
public class a extends b {
    public a(Context context, q qVar, AdSlot adSlot) {
        super(context, qVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.feedexpress.b
    protected void a() {
        this.f4557j = new NativeExpressVideoView(this.f4555h, this.f4568b, this.f4556i, this.f4558k);
        this.f4567a.a(((NativeExpressVideoView) this.f4557j).getVideoController());
        c();
    }

    public com.bytedance.sdk.openadsdk.multipro.b.a b() {
        if (this.f4557j != null) {
            return ((NativeExpressVideoView) this.f4557j).getVideoModel();
        }
        return null;
    }
}
