package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationButton;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;

/* loaded from: classes2.dex */
public class DynamicButton extends DynamicBaseWidgetImp {
    public DynamicButton(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7408o = new AnimationButton(context);
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        addView(this.f7408o, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (C2172d.m11569b() && "fillButton".equals(this.f7406m.m11963j().m11694b())) {
            ((TextView) this.f7408o).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.f7408o).setMaxLines(1);
            FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
            widgetLayoutParams.width -= this.f7405l.m11929r() * 2;
            widgetLayoutParams.height -= this.f7405l.m11929r() * 2;
            widgetLayoutParams.topMargin += this.f7405l.m11929r();
            widgetLayoutParams.leftMargin += this.f7405l.m11929r();
            widgetLayoutParams.setMarginStart(widgetLayoutParams.leftMargin);
            widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
            return widgetLayoutParams;
        }
        return super.getWidgetLayoutParams();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if (TextUtils.equals("download-progress-button", this.f7406m.m11963j().m11694b()) && TextUtils.isEmpty(this.f7405l.m11921j())) {
            this.f7408o.setVisibility(4);
            return true;
        }
        this.f7408o.setTextAlignment(this.f7405l.m11919h());
        ((TextView) this.f7408o).setText(this.f7405l.m11921j());
        ((TextView) this.f7408o).setTextColor(this.f7405l.m11918g());
        ((TextView) this.f7408o).setTextSize(this.f7405l.m11916e());
        ((TextView) this.f7408o).setGravity(17);
        ((TextView) this.f7408o).setIncludeFontPadding(false);
        if ("fillButton".equals(this.f7406m.m11963j().m11694b())) {
            this.f7408o.setPadding(0, 0, 0, 0);
        } else {
            this.f7408o.setPadding(this.f7405l.m11914c(), this.f7405l.m11913b(), this.f7405l.m11915d(), this.f7405l.m11909a());
        }
        return true;
    }
}
