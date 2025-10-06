package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* compiled from: RewardFullTypePlayable.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.i */
/* loaded from: classes2.dex */
public class C2807i extends AbstractC2800b {
    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15066a(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: e */
    public boolean mo15071e() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: f */
    public boolean mo15072f() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: g */
    public void mo15073g() {
    }

    public C2807i(C2784a c2784a) {
        super(c2784a);
    }

    /* renamed from: a */
    public static boolean m15137a(AbstractC2944q abstractC2944q) {
        return C2947t.m16460b(abstractC2944q) || C2947t.m16469k(abstractC2944q);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: r */
    public void mo15084r() {
        if (C2947t.m16460b(this.f10343a.f10094a)) {
            if (DeviceUtils.m18211f() == 0) {
                this.f10343a.f10097d = true;
            }
            if (this.f10343a.f10097d) {
                this.f10343a.f10086R.m14846b(true);
                this.f10343a.f10083O.m17747a(true);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: s */
    public void mo15085s() {
        if (this.f10343a.f10077I.m14797i() && C2947t.m16469k(this.f10343a.f10094a)) {
            this.f10343a.f10077I.m14775a("return_foreground");
            if ((this.f10355m == null || !this.f10355m.isShowing()) && this.f10343a.f10077I.m14799k() >= 0) {
                this.f10343a.f10077I.m14771a(0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: t */
    public void mo15086t() {
        super.mo15086t();
        if (C2947t.m16469k(this.f10343a.f10094a)) {
            this.f10352j.removeMessages(600);
            this.f10343a.f10077I.m14775a("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: u */
    public void mo15087u() {
        super.mo15087u();
        if (C2947t.m16469k(this.f10343a.f10094a)) {
            this.f10352j.removeMessages(600);
            this.f10343a.f10077I.m14775a("go_background");
        }
    }
}
