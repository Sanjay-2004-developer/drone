package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.p237a.C2784a;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* compiled from: RewardFullNativeVideoLayout.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.view.d */
/* loaded from: classes2.dex */
public class C2841d extends C2842e {
    @Override // com.bytedance.sdk.openadsdk.component.reward.view.C2842e
    /* renamed from: a */
    protected boolean mo15355a() {
        return false;
    }

    public C2841d(C2784a c2784a) {
        super(c2784a);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.C2842e
    /* renamed from: a */
    public void mo15354a(int i2, int i3) {
        super.mo15354a(i2, i3);
        if (AbstractC2944q.m16212c(this.f10671c) && this.f10671c.mo16216A() == 3 && this.f10671c.mo16218B() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.f10670b.findViewById(C3174i.f13198j);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.f10671c.mo16311ak() == 1) {
                    int m18372b = C3165ad.m18372b(C2985o.m16723a(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = m18372b;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
