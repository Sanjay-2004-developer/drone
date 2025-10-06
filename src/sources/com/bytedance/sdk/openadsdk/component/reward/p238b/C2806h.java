package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.component.reward.view.FullInteractionStyleView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: RewardFullTypeInteraction.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.h */
/* loaded from: classes2.dex */
public class C2806h extends AbstractC2800b {

    /* renamed from: o */
    private FullInteractionStyleView f10383o;

    public C2806h(C2784a c2784a) {
        super(c2784a);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15066a(FrameLayout frameLayout) {
        FullInteractionStyleView fullInteractionStyleView = new FullInteractionStyleView(this.f10343a.f10090V, this.f10353k);
        this.f10383o = fullInteractionStyleView;
        fullInteractionStyleView.setDownloadListener(this.f10354l);
        this.f10383o.m15291a(this.f10344b, this.f10343a.f10104k, this.f10343a.f10103j, this.f10345c, this.f10346d);
        frameLayout.addView(this.f10383o.getInteractionStyleRootView());
    }

    /* renamed from: a */
    public static boolean m15135a(AbstractC2944q abstractC2944q) {
        return (abstractC2944q.mo16297aW() || abstractC2944q.mo16312al() == 100.0f) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: d */
    public AbstractC2800b.a mo15070d() {
        return new AbstractC2800b.a() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.h.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b.a
            /* renamed from: a */
            public void mo15093a(boolean z) {
                if (C2806h.this.f10383o != null) {
                    C2806h.this.f10383o.setIsMute(z);
                }
            }
        };
    }

    /* renamed from: C */
    public FrameLayout m15136C() {
        FullInteractionStyleView fullInteractionStyleView = this.f10383o;
        if (fullInteractionStyleView != null) {
            return fullInteractionStyleView.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: e */
    public boolean mo15071e() {
        return m15133D();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: f */
    public boolean mo15072f() {
        return m15133D();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: g */
    public void mo15073g() {
        this.f10348f.m15373d(8);
        this.f10348f.m15371c(8);
        if (this.f10344b.mo16416u() == 2) {
            this.f10350h.m14843a(false);
            this.f10350h.m14848c(false);
            this.f10350h.m14850d(false);
            this.f10348f.m15377f(8);
            return;
        }
        this.f10350h.m14843a(this.f10344b.mo16314an());
        this.f10350h.m14848c(m15133D());
        this.f10350h.m14850d(m15133D());
        if (m15133D()) {
            this.f10348f.m15377f(8);
        } else {
            this.f10350h.m14853f();
            this.f10348f.m15377f(0);
        }
    }

    /* renamed from: D */
    private boolean m15133D() {
        return AbstractC2944q.m16212c(this.f10344b);
    }
}
