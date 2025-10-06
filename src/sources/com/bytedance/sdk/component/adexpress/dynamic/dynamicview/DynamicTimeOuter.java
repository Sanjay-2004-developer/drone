package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.dynamic.p170c.C2218j;
import com.bytedance.sdk.component.adexpress.p165c.C2169d;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicTimeOuter extends DynamicButton implements InterfaceC2208c {

    /* renamed from: a */
    private boolean f7465a;

    /* renamed from: b */
    private boolean f7466b;

    /* renamed from: t */
    private boolean f7467t;

    public DynamicTimeOuter(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(c2206h.m11963j().m11694b())) {
            dynamicRootView.setTimedown(this.f7401h);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if (C2169d.m11557b(this.f7407n.getRenderRequest().m11456d())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.f7406m.m11963j().m11694b())) {
            ((TextView) this.f7408o).setText(String.valueOf((int) Double.parseDouble(this.f7405l.m11921j())));
            return true;
        }
        ((TextView) this.f7408o).setText(((int) Double.parseDouble(this.f7405l.m11921j())) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: f */
    public void mo12067f() {
        if (TextUtils.equals("skip-with-countdowns-video-countdown", this.f7406m.m11963j().m11694b()) || TextUtils.equals("skip-with-time-countdown", this.f7406m.m11963j().m11694b())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
            layoutParams.gravity = 8388627;
            if (C2172d.m11569b()) {
                layoutParams.leftMargin = this.f7402i;
            }
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            setLayoutParams(layoutParams);
            return;
        }
        super.mo12067f();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (TextUtils.isEmpty(((TextView) this.f7408o).getText())) {
            setMeasuredDimension(0, this.f7401h);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        if (z2 || this.f7467t) {
            ((TextView) this.f7408o).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.f7407n.getRenderRequest().m11453a() && C2169d.m11557b(this.f7407n.getRenderRequest().m11456d())) {
            ((TextView) this.f7408o).setText(String.format(C2535s.m13523a(C2172d.m11568a(), "tt_reward_full_skip"), Integer.valueOf(i2)));
            this.f7465a = true;
            return;
        }
        if (C2172d.m11569b() && !"open_ad".equals(this.f7407n.getRenderRequest().m11456d()) && this.f7407n.getRenderRequest().m11453a()) {
            this.f7467t = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.f7406m.m11963j().m11694b())) {
            ((TextView) this.f7408o).setText(charSequence);
            return;
        }
        ((TextView) this.f7408o).setText(((Object) charSequence) + ApsMetricsDataMap.APSMETRICS_FIELD_SDK);
        this.f7466b = true;
        if (this.f7465a) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (C2218j.m12045b(((TextView) this.f7408o).getText() != null ? r4.toString() : "", this.f7405l.m11916e(), true)[0] + C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c() + this.f7405l.m11915d())), this.f7401h);
            layoutParams.gravity = 8388629;
            this.f7408o.setLayoutParams(layoutParams);
            this.f7465a = false;
            requestLayout();
        }
    }
}
