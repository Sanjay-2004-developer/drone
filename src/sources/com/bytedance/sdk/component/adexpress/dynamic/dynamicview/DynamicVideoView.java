package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.C2178a;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2249e;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2167b;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.google.android.material.badge.BadgeDrawable;

/* loaded from: classes2.dex */
public class DynamicVideoView extends DynamicBaseWidgetImp implements InterfaceC2249e {

    /* renamed from: a */
    TextView f7485a;

    /* renamed from: b */
    FrameLayout f7486b;

    /* renamed from: t */
    boolean f7487t;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: e */
    public boolean mo12066e() {
        return true;
    }

    public DynamicVideoView(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7487t = false;
        this.f7408o = new View(context);
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        this.f7485a = new TextView(context);
        this.f7486b = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(context, 40.0f), (int) C2170e.m11558a(context, 15.0f));
        layoutParams.gravity = BadgeDrawable.BOTTOM_END;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.f7485a.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.f7485a.setBackground(gradientDrawable);
        this.f7485a.setTextSize(10.0f);
        this.f7485a.setGravity(17);
        this.f7485a.setTextColor(-1);
        this.f7485a.setVisibility(8);
        addView(this.f7486b, new FrameLayout.LayoutParams(-1, -1));
        addView(this.f7485a);
        addView(this.f7408o, getWidgetLayoutParams());
        dynamicRootView.setVideoListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        double d2 = 0.0d;
        double d3 = 0.0d;
        for (C2206h c2206h = this.f7406m; c2206h != null; c2206h = c2206h.m11965l()) {
            d3 = (d3 + c2206h.m11957f()) - c2206h.m11953d();
            d2 = (d2 + c2206h.m11959g()) - c2206h.m11955e();
        }
        try {
            float f2 = (float) d3;
            int m11558a = (int) C2170e.m11558a(getContext(), f2);
            int m11558a2 = (int) C2170e.m11558a(getContext(), f2 + this.f7398e);
            if (C2167b.m11554a(getContext())) {
                DynamicRoot dynamicRoot = (DynamicRoot) this.f7407n.getChildAt(0);
                DynamicRoot dynamicRoot2 = dynamicRoot;
                int dynamicWidth = dynamicRoot.getDynamicWidth();
                int i2 = dynamicWidth - m11558a2;
                m11558a2 = dynamicWidth - m11558a;
                m11558a = i2;
            }
            if (!"open_ad".equals(this.f7407n.getRenderRequest().m11456d())) {
                DynamicRoot dynamicRoot3 = (DynamicRoot) this.f7407n.getChildAt(0);
                DynamicRoot dynamicRoot4 = dynamicRoot3;
                float f3 = (float) d2;
                dynamicRoot3.f7437a.m12100a(m11558a, (int) C2170e.m11558a(getContext(), f3), m11558a2, (int) C2170e.m11558a(getContext(), f3 + this.f7399f));
            } else {
                this.f7407n.f7440c = this.f7486b;
            }
        } catch (Exception unused) {
        }
        this.f7407n.m12083a(d3, d2, this.f7398e, this.f7399f, this.f7405l.m11926o());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2249e
    public void setTimeUpdate(int i2) {
        if (this.f7406m.m11963j().m11700e().m11744aB() && i2 > 0 && !this.f7487t) {
            String str = (i2 >= 60 ? "0" + (i2 / 60) : "00") + ":";
            int i3 = i2 % 60;
            this.f7485a.setText(i3 > 9 ? str + i3 : str + "0" + i3);
            this.f7485a.setVisibility(0);
            return;
        }
        this.f7487t = true;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            m12097c(getChildAt(i4));
        }
        this.f7485a.setVisibility(8);
    }

    /* renamed from: c */
    private void m12097c(View view) {
        if (view == this.f7485a || view == this.f7416s) {
            return;
        }
        try {
            if (((Integer) view.getTag(C2178a.f7106f)).intValue() == 1) {
                return;
            }
        } catch (Throwable unused) {
        }
        int i2 = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i2 >= viewGroup.getChildCount()) {
                return;
            }
            m12097c(viewGroup.getChildAt(i2));
            i2++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2249e
    /* renamed from: a */
    public void mo12098a() {
        this.f7485a.setVisibility(8);
    }
}
