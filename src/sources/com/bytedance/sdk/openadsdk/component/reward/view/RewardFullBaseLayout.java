package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.p238b.AbstractC2800b;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;

/* loaded from: classes2.dex */
public class RewardFullBaseLayout extends PAGFrameLayout {
    public RewardFullBaseLayout(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m15325a(AbstractC2800b abstractC2800b) {
        abstractC2800b.mo15067a(this);
        RFEndCardBackUpLayout mo15074h = abstractC2800b.mo15074h();
        if (mo15074h != null) {
            addView(mo15074h, new FrameLayout.LayoutParams(-1, -1));
        }
        m15324a(abstractC2800b.m15075i(), this);
        m15324a(abstractC2800b.m15076j(), this);
    }

    /* renamed from: a */
    private void m15324a(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
