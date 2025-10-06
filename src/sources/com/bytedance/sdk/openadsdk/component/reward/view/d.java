package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;

/* compiled from: RewardFullNativeVideoLayout.java */
/* loaded from: classes2.dex */
public class d extends e {
    @Override // com.bytedance.sdk.openadsdk.component.reward.view.e
    protected boolean a() {
        return false;
    }

    public d(com.bytedance.sdk.openadsdk.component.reward.a.a aVar) {
        super(aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.e
    public void a(int i2, int i3) {
        super.a(i2, i3);
        if (q.c(this.f5739c) && this.f5739c.A() == 3 && this.f5739c.B() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.f5738b.findViewById(i.f7726j);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.f5739c.ak() == 1) {
                    int b2 = ad.b(o.a(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = b2;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
