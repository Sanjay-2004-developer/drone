package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;
import com.bytedance.sdk.openadsdk.core.model.C2928a;

/* compiled from: TTFullScreenVideoAdImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.n */
/* loaded from: classes2.dex */
class C2819n implements TTClientBidding {

    /* renamed from: a */
    private final C2811f f10577a;

    C2819n(Context context, C2928a c2928a) {
        this.f10577a = new C2811f(context, c2928a);
    }

    /* renamed from: a */
    public C2811f m15244a() {
        return this.f10577a;
    }

    /* renamed from: a */
    public void m15245a(boolean z) {
        this.f10577a.m15196a(z);
    }

    /* renamed from: b */
    public void m15246b() {
        this.f10577a.m15195a();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d2) {
        this.f10577a.win(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d2, String str, String str2) {
        this.f10577a.loss(d2, str, str2);
    }
}
