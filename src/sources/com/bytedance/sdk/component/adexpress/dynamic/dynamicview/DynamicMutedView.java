package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2198b;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2169d;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicMutedView extends DynamicBaseWidgetImp implements InterfaceC2198b {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: e */
    public boolean mo12066e() {
        return true;
    }

    public DynamicMutedView(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7408o = new ImageView(context);
        this.f7408o.setTag(5);
        addView(this.f7408o, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if (C2169d.m11557b(this.f7407n.getRenderRequest().m11456d())) {
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.f7407n.f7439b);
        GradientDrawable gradientDrawable = (GradientDrawable) C2535s.m13528c(getContext(), "tt_ad_skip_btn_bg");
        gradientDrawable.setCornerRadius(this.f7401h / 2);
        gradientDrawable.setColor(this.f7405l.m11936y());
        ((ImageView) this.f7408o).setBackgroundDrawable(gradientDrawable);
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2198b
    public void setSoundMute(boolean z) {
        int m13529d;
        if (C2169d.m11557b(this.f7407n.getRenderRequest().m11456d())) {
            if (z) {
                m13529d = C2535s.m13529d(getContext(), "tt_reward_full_mute");
            } else {
                m13529d = C2535s.m13529d(getContext(), "tt_reward_full_unmute");
            }
        } else if (z) {
            m13529d = C2535s.m13529d(getContext(), "tt_mute");
        } else {
            m13529d = C2535s.m13529d(getContext(), "tt_unmute");
        }
        ((ImageView) this.f7408o).setImageResource(m13529d);
        if (((ImageView) this.f7408o).getDrawable() != null) {
            ((ImageView) this.f7408o).getDrawable().setAutoMirrored(true);
        }
    }
}
