package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicTimeOuterRewardFullSkip extends DynamicBaseWidgetImp implements InterfaceC2208c {

    /* renamed from: a */
    private boolean f7473a;

    public DynamicTimeOuterRewardFullSkip(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        if (dynamicRootView.getRenderRequest() != null) {
            this.f7473a = dynamicRootView.getRenderRequest().m11465m();
        }
        this.f7400g = this.f7401h;
        this.f7408o = new ImageView(context);
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        addView(this.f7408o, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable gradientDrawable = (GradientDrawable) C2535s.m13528c(getContext(), "tt_ad_skip_btn_bg");
        gradientDrawable.setCornerRadius(this.f7401h / 2);
        gradientDrawable.setColor(this.f7405l.m11936y());
        ((ImageView) this.f7408o).setBackgroundDrawable(gradientDrawable);
        ((ImageView) this.f7408o).setImageResource(this.f7473a ? C2535s.m13529d(getContext(), "tt_close_move_details_normal") : C2535s.m13529d(getContext(), "tt_skip_btn_wrapper"));
        setVisibility(8);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(z2 ? 0 : 8);
        }
    }
}
