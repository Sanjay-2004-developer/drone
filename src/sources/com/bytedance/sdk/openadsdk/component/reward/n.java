package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* compiled from: TTFullScreenVideoAdImpl.java */
/* loaded from: classes2.dex */
class n implements TTClientBidding {

    /* renamed from: a, reason: collision with root package name */
    private final f f5646a;

    n(Context context, com.bytedance.sdk.openadsdk.core.model.a aVar) {
        this.f5646a = new f(context, aVar);
    }

    public f a() {
        return this.f5646a;
    }

    public void a(boolean z) {
        this.f5646a.a(z);
    }

    public void b() {
        this.f5646a.a();
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double d2) {
        this.f5646a.win(d2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double d2, String str, String str2) {
        this.f5646a.loss(d2, str, str2);
    }
}
