package com.bytedance.sdk.openadsdk.component.reward.p238b;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.openadsdk.component.reward.C2783a;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p263i.InterfaceC3087f;
import com.bytedance.sdk.openadsdk.p264j.C3095b;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RewardFullTypeDoubleAds.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.b.e */
/* loaded from: classes2.dex */
public class C2803e extends AbstractC2800b implements InterfaceC3087f {

    /* renamed from: o */
    private final C2945r f10360o;

    /* renamed from: p */
    private boolean f10361p;

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: B */
    protected boolean mo15063B() {
        return false;
    }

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

    public C2803e(C2784a c2784a) {
        super(c2784a);
        this.f10360o = (C2945r) c2784a.f10094a;
    }

    /* renamed from: a */
    public static void m15101a(AbstractC2944q abstractC2944q, boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_backup", Boolean.valueOf(z));
        C2703c.m14232a("choose_ad_start_show", abstractC2944q, str, hashMap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", abstractC2944q.mo16336bc());
            jSONObject.put("is_backup", z);
        } catch (JSONException unused) {
        }
        C3095b.m17787a().m17799a("choose_ad_start_show", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: a */
    public void mo15067a(RewardFullBaseLayout rewardFullBaseLayout) {
        if (C2801c.m15095a(this.f10360o)) {
            C2801c.m15094a(this.f10360o, rewardFullBaseLayout);
        } else {
            super.mo15067a(rewardFullBaseLayout);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.C2799a
    /* renamed from: b */
    public boolean mo15055b() {
        return this.f10361p;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b
    /* renamed from: z */
    public void mo15092z() {
        C3046x jsObject;
        if (this.f10343a.f10090V.isFinishing()) {
            return;
        }
        if (this.f10343a.f10078J.m15349h() || this.f10361p) {
            super.mo15092z();
            if (this.f10343a.f10078J.m15349h()) {
                m15062A();
                this.f10343a.f10087S.m14743b();
                return;
            }
            return;
        }
        FullRewardExpressView m15336a = this.f10343a.f10078J.m15336a();
        if (m15336a == null || (jsObject = m15336a.getJsObject()) == null) {
            return;
        }
        jsObject.m17568a(this);
    }

    @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3087f
    /* renamed from: a */
    public void mo15102a(int i2, long j2) {
        this.f10361p = true;
        int i3 = i2 - 1;
        this.f10360o.m16453K(i3);
        C2703c.m14211a(this.f10360o, this.f10343a.f10100g, i2, j2);
        C2783a.m14714a(this.f10360o.m16454bv(), i3);
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.b.e.1
            @Override // java.lang.Runnable
            public void run() {
                C2803e.this.mo15092z();
                C2803e.this.m15062A();
                C2803e.this.f10343a.f10087S.m14743b();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.p263i.InterfaceC3087f
    /* renamed from: a */
    public void mo15103a(C2162n c2162n) {
        this.f10343a.f10078J.m15336a().m15297b(c2162n);
    }

    /* renamed from: b */
    public void m15104b(boolean z) {
        if (this.f10361p) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("has_focus", Boolean.valueOf(z));
        C2703c.m14232a("choose_ad_focus_changed", this.f10360o, this.f10343a.f10100g, hashMap);
    }
}
