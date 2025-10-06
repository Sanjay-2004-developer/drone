package com.bytedance.sdk.openadsdk.component.reward.b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullTypeDoubleAds.java */
/* loaded from: classes2.dex */
public class e extends b implements com.bytedance.sdk.openadsdk.i.f {

    /* renamed from: o, reason: collision with root package name */
    private final r f5437o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5438p;

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    protected boolean B() {
        return false;
    }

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

    public e(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        super(aVar);
        this.f5437o = (r) aVar.f5216a;
    }

    public static void a(q qVar, boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_backup", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.b.c.a("choose_ad_start_show", qVar, str, hashMap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", qVar.bc());
            jSONObject.put("is_backup", z);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.j.b.a().a("choose_ad_start_show", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void a(RewardFullBaseLayout rewardFullBaseLayout) {
        if (c.a(this.f5437o)) {
            c.a(this.f5437o, rewardFullBaseLayout);
        } else {
            super.a(rewardFullBaseLayout);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.a
    public boolean b() {
        return this.f5438p;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.b.b
    public void z() {
        x jsObject;
        if (this.f5420a.V.isFinishing()) {
            return;
        }
        if (this.f5420a.J.h() || this.f5438p) {
            super.z();
            if (this.f5420a.J.h()) {
                A();
                this.f5420a.S.b();
                return;
            }
            return;
        }
        FullRewardExpressView a2 = this.f5420a.J.a();
        if (a2 == null || (jsObject = a2.getJsObject()) == null) {
            return;
        }
        jsObject.a(this);
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public void a(int i2, long j2) {
        this.f5438p = true;
        int i3 = i2 - 1;
        this.f5437o.K(i3);
        com.bytedance.sdk.openadsdk.b.c.a(this.f5437o, this.f5420a.f5222g, i2, j2);
        com.bytedance.sdk.openadsdk.component.reward.a.a(this.f5437o.bv(), i3);
        aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                e.this.z();
                e.this.A();
                e.this.f5420a.S.b();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.i.f
    public void a(n nVar) {
        this.f5420a.J.a().b(nVar);
    }

    public void b(boolean z) {
        if (this.f5438p) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("has_focus", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.b.c.a("choose_ad_focus_changed", this.f5437o, this.f5420a.f5222g, hashMap);
    }
}
