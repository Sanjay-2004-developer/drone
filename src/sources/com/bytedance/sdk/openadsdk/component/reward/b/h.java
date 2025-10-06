package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView;
import com.bytedance.sdk.openadsdk.core.model.q;

/* compiled from: RewardFullTypeInteraction.java */
/* loaded from: classes2.dex */
public class h extends b {

    /* renamed from: o, reason: collision with root package name */
    private FullInteractionStyleView f5452o;

    public h(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        super(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void a(FrameLayout frameLayout) {
        FullInteractionStyleView fullInteractionStyleView = new FullInteractionStyleView(this.f5420a.V, this.f5430k);
        this.f5452o = fullInteractionStyleView;
        fullInteractionStyleView.setDownloadListener(this.f5431l);
        this.f5452o.a(this.f5421b, this.f5420a.f5226k, this.f5420a.f5225j, this.f5422c, this.f5423d);
        frameLayout.addView(this.f5452o.getInteractionStyleRootView());
    }

    public static boolean a(q qVar) {
        return (qVar.aW() || qVar.al() == 100.0f) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public b.a d() {
        return new b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.h.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.b.b.a
            public void a(boolean z) {
                if (h.this.f5452o != null) {
                    h.this.f5452o.setIsMute(z);
                }
            }
        };
    }

    public FrameLayout C() {
        FullInteractionStyleView fullInteractionStyleView = this.f5452o;
        if (fullInteractionStyleView != null) {
            return fullInteractionStyleView.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public boolean e() {
        return D();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public boolean f() {
        return D();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void g() {
        this.f5425f.d(8);
        this.f5425f.c(8);
        if (this.f5421b.u() == 2) {
            this.f5427h.a(false);
            this.f5427h.c(false);
            this.f5427h.d(false);
            this.f5425f.f(8);
            return;
        }
        this.f5427h.a(this.f5421b.an());
        this.f5427h.c(D());
        this.f5427h.d(D());
        if (D()) {
            this.f5425f.f(8);
        } else {
            this.f5427h.f();
            this.f5425f.f(0);
        }
    }

    private boolean D() {
        return q.c(this.f5421b);
    }
}
