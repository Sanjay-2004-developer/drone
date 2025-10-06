package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicTimeOuterSkip extends DynamicButton implements InterfaceC2208c {

    /* renamed from: a */
    private boolean f7474a;

    public DynamicTimeOuterSkip(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            this.f7474a = dynamicRootView.getRenderRequest().m11465m();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if (!TextUtils.equals(this.f7406m.m11963j().m11694b(), "skip-with-time-skip-btn")) {
            return true;
        }
        ((TextView) this.f7408o).setText("");
        return true;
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
        if (TextUtils.equals("skip-with-time-skip-btn", this.f7406m.m11963j().m11694b())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
            layoutParams.gravity = 8388629;
            setLayoutParams(layoutParams);
            this.f7408o.setTextAlignment(1);
            ((TextView) this.f7408o).setGravity(17);
        } else {
            super.mo12067f();
        }
        if (!"skip-with-time-skip-btn".equals(this.f7406m.m11963j().m11694b())) {
            this.f7408o.setTextAlignment(1);
            ((TextView) this.f7408o).setGravity(17);
        }
        setVisibility(8);
    }

    /* renamed from: a */
    private String m12094a(boolean z) {
        String m13523a = C2535s.m13523a(C2172d.m11568a(), "tt_reward_screen_skip_tx");
        if (!"skip-with-time-skip-btn".equals(this.f7406m.m11963j().m11694b())) {
            return m13523a;
        }
        if (C2172d.m11569b() && this.f7474a) {
            m13523a = "X";
        }
        if (z) {
            return m13523a;
        }
        return "| " + m13523a;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        if (z) {
            ((TextView) this.f7408o).setText(m12094a(z2));
            setVisibility(0);
        } else {
            if (z2) {
                ((TextView) this.f7408o).setText(m12094a(z2));
            }
            setVisibility(z2 ? 0 : 8);
        }
    }
}
