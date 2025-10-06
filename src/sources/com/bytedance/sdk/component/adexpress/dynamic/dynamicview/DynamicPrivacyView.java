package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;

/* loaded from: classes2.dex */
public class DynamicPrivacyView extends DynamicBaseWidgetImp {

    /* renamed from: a */
    private TextView f7433a;

    /* renamed from: b */
    private TextView f7434b;

    /* renamed from: t */
    private TextView f7435t;

    /* renamed from: u */
    private LinearLayout f7436u;

    public DynamicPrivacyView(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7433a = new TextView(this.f7404k);
        this.f7434b = new TextView(this.f7404k);
        this.f7436u = new LinearLayout(this.f7404k);
        this.f7435t = new TextView(this.f7404k);
        this.f7433a.setTag(9);
        this.f7434b.setTag(10);
        this.f7436u.addView(this.f7434b);
        this.f7436u.addView(this.f7435t);
        this.f7436u.addView(this.f7433a);
        addView(this.f7436u, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: d */
    protected boolean mo12065d() {
        this.f7433a.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f7433a.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.f7434b.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f7434b.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        this.f7434b.setText("Permission list");
        this.f7435t.setText(" | ");
        this.f7433a.setText("Privacy policy");
        if (this.f7405l != null) {
            this.f7434b.setTextColor(this.f7405l.m11918g());
            this.f7434b.setTextSize(this.f7405l.m11916e());
            this.f7435t.setTextColor(this.f7405l.m11918g());
            this.f7433a.setTextColor(this.f7405l.m11918g());
            this.f7433a.setTextSize(this.f7405l.m11916e());
            return false;
        }
        this.f7434b.setTextColor(-1);
        this.f7434b.setTextSize(12.0f);
        this.f7435t.setTextColor(-1);
        this.f7433a.setTextColor(-1);
        this.f7433a.setTextSize(12.0f);
        return false;
    }
}
