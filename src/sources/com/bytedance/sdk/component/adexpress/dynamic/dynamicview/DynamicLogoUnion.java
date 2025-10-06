package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicLogoUnion extends DynamicBaseWidgetImp {
    public DynamicLogoUnion(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7408o = new ImageView(context);
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        if (C2172d.m11569b()) {
            this.f7401h = Math.max(dynamicRootView.getLogoUnionHeight(), this.f7401h);
        }
        addView(this.f7408o, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if (C2172d.m11569b()) {
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f7408o).setImageResource(C2535s.m13529d(getContext(), "tt_ad_logo_reward_full"));
        } else {
            ((ImageView) this.f7408o).setImageResource(C2535s.m13529d(getContext(), "tt_ad_logo"));
        }
        ((ImageView) this.f7408o).setColorFilter(this.f7405l.m11918g(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
