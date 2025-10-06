package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.utils.C2535s;

/* loaded from: classes2.dex */
public class DynamicDislikeFeedBack extends DynamicBaseWidgetImp {
    public DynamicDislikeFeedBack(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        if (C2172d.m11569b()) {
            this.f7408o = new ImageView(context);
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f7400g = this.f7401h;
        } else {
            this.f7408o = new TextView(context);
        }
        this.f7408o.setTag(3);
        addView(this.f7408o, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f7408o);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().m11460h()) {
            return;
        }
        this.f7408o.setVisibility(8);
        setVisibility(8);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        if (C2172d.m11569b()) {
            GradientDrawable gradientDrawable = (GradientDrawable) C2535s.m13528c(getContext(), "tt_ad_skip_btn_bg");
            gradientDrawable.setCornerRadius(this.f7401h / 2);
            gradientDrawable.setColor(this.f7405l.m11936y());
            ((ImageView) this.f7408o).setBackgroundDrawable(gradientDrawable);
            ((ImageView) this.f7408o).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f7408o).setImageResource(C2535s.m13529d(getContext(), "tt_reward_full_feedback"));
            return true;
        }
        ((TextView) this.f7408o).setText(getText());
        this.f7408o.setTextAlignment(this.f7405l.m11919h());
        ((TextView) this.f7408o).setTextColor(this.f7405l.m11918g());
        ((TextView) this.f7408o).setTextSize(this.f7405l.m11916e());
        this.f7408o.setBackground(getBackgroundDrawable());
        if (!this.f7405l.m11933v()) {
            ((TextView) this.f7408o).setMaxLines(1);
            ((TextView) this.f7408o).setGravity(17);
            ((TextView) this.f7408o).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int m11934w = this.f7405l.m11934w();
            if (m11934w > 0) {
                ((TextView) this.f7408o).setLines(m11934w);
                ((TextView) this.f7408o).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.f7408o.setPadding((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11913b()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11915d()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11909a()));
        ((TextView) this.f7408o).setGravity(17);
        return true;
    }

    public String getText() {
        return C2535s.m13523a(C2172d.m11568a(), "tt_reward_feedback");
    }
}
