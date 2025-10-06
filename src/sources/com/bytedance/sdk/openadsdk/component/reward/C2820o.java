package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.core.model.C2928a;

/* compiled from: TTRewardVideoAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.o */
/* loaded from: classes2.dex */
class C2820o implements TTClientBidding {

    /* renamed from: a */
    private final C2813h f10578a;

    C2820o(Context context, C2928a c2928a, AdSlot adSlot) {
        this.f10578a = new C2813h(context, c2928a, adSlot);
    }

    /* renamed from: a */
    public C2813h m15247a() {
        return this.f10578a;
    }

    /* renamed from: b */
    public void m15248b() {
        this.f10578a.m15203a();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d2) {
        this.f10578a.win(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d2, String str, String str2) {
        this.f10578a.loss(d2, str, str2);
    }
}
