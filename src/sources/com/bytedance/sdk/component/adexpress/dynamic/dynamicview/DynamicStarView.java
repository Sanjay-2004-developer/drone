package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.TTRatingBar2;

/* loaded from: classes2.dex */
public class DynamicStarView extends DynamicBaseWidgetImp {

    /* renamed from: a */
    private int f7462a;

    public DynamicStarView(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7462a = 0;
        this.f7408o = new TTRatingBar2(context, null);
        this.f7408o.setTag(Integer.valueOf(getClickArea()));
        addView(this.f7408o, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        int m11558a = (int) ((C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11916e()) * 5.0f) + C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c() + C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11915d())));
        if (this.f7400g > m11558a && 4 == this.f7405l.m11919h()) {
            this.f7462a = (this.f7400g - m11558a) / 2;
        }
        this.f7400g = m11558a;
        return new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: f */
    public void mo12067f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f7400g, this.f7401h);
        layoutParams.topMargin = this.f7403j;
        layoutParams.leftMargin = this.f7402i + this.f7462a;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        super.mo12074i();
        double m11924m = this.f7405l.m11924m();
        if (C2172d.m11569b() && (m11924m < 0.0d || m11924m > 5.0d || (this.f7407n != null && this.f7407n.getRenderRequest() != null && this.f7407n.getRenderRequest().m11462j() != 4))) {
            this.f7408o.setVisibility(8);
            return true;
        }
        double d2 = (m11924m < 0.0d || m11924m > 5.0d) ? 5.0d : m11924m;
        this.f7408o.setVisibility(0);
        ((TTRatingBar2) this.f7408o).m12266a(d2, this.f7405l.m11918g(), (int) this.f7405l.m11916e(), ((int) C2170e.m11558a(this.f7404k, this.f7405l.m11913b())) + ((int) C2170e.m11558a(this.f7404k, this.f7405l.m11909a())) + ((int) C2170e.m11558a(this.f7404k, this.f7405l.m11916e())));
        return true;
    }
}
