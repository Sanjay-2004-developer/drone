package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicSkipCountDown extends DynamicButton implements InterfaceC2208c {
    public DynamicSkipCountDown(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (TextUtils.isEmpty(((TextView) this.f7408o).getText())) {
            setMeasuredDimension(0, this.f7401h);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: f */
    public void mo12067f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
        layoutParams.leftMargin = this.f7402i;
        layoutParams.gravity = 16;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        if (i2 == 0) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
        } else {
            ((TextView) this.f7408o).setText(" | " + String.format(C2535s.m13523a(C2172d.m11568a(), "tt_reward_full_skip_count_down"), Integer.valueOf(i2)));
        }
        requestLayout();
    }
}
