package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* compiled from: RewardFullTypePlayable.java */
/* loaded from: classes2.dex */
public class i extends b {
    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void a(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public boolean e() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public boolean f() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void g() {
    }

    public i(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        super(aVar);
    }

    public static boolean a(q qVar) {
        return t.b(qVar) || t.k(qVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void r() {
        if (t.b(this.f5420a.f5216a)) {
            if (DeviceUtils.f() == 0) {
                this.f5420a.f5219d = true;
            }
            if (this.f5420a.f5219d) {
                this.f5420a.R.b(true);
                this.f5420a.O.a(true);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void s() {
        if (this.f5420a.I.i() && t.k(this.f5420a.f5216a)) {
            this.f5420a.I.a("return_foreground");
            if ((this.f5432m == null || !this.f5432m.isShowing()) && this.f5420a.I.k() >= 0) {
                this.f5420a.I.a(0L);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void t() {
        super.t();
        if (t.k(this.f5420a.f5216a)) {
            this.f5429j.removeMessages(600);
            this.f5420a.I.a("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void u() {
        super.u();
        if (t.k(this.f5420a.f5216a)) {
            this.f5429j.removeMessages(600);
            this.f5420a.I.a("go_background");
        }
    }
}
