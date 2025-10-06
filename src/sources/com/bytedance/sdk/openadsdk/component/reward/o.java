package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* compiled from: TTRewardVideoAdImpl.java */
/* loaded from: classes2.dex */
class o implements TTClientBidding {

    /* renamed from: a, reason: collision with root package name */
    private final h f5647a;

    o(Context context, com.bytedance.sdk.openadsdk.core.model.a aVar, AdSlot adSlot) {
        this.f5647a = new h(context, aVar, adSlot);
    }

    public h a() {
        return this.f5647a;
    }

    public void b() {
        this.f5647a.a();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d2) {
        this.f5647a.win(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d2, String str, String str2) {
        this.f5647a.loss(d2, str, str2);
    }
}
