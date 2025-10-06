package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.DislikeView;

/* loaded from: classes2.dex */
public class DynamicDislike extends DynamicBaseWidgetImp {
    public DynamicDislike(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7408o = new DislikeView(context);
        this.f7408o.setTag(3);
        addView(this.f7408o, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f7408o);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        int m11558a = (int) C2170e.m11558a(this.f7404k, this.f7405l.m11928q());
        if (!(this.f7408o instanceof DislikeView)) {
            return true;
        }
        ((DislikeView) this.f7408o).setRadius((int) C2170e.m11558a(this.f7404k, this.f7405l.m11926o()));
        ((DislikeView) this.f7408o).setStrokeWidth(m11558a);
        ((DislikeView) this.f7408o).setStrokeColor(this.f7405l.m11927p());
        ((DislikeView) this.f7408o).setBgColor(this.f7405l.m11936y());
        ((DislikeView) this.f7408o).setDislikeColor(this.f7405l.m11918g());
        ((DislikeView) this.f7408o).setDislikeWidth((int) C2170e.m11558a(this.f7404k, 1.0f));
        return true;
    }
}
