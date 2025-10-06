package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import java.util.List;

/* loaded from: classes2.dex */
public class DynamicSkipCountDownContainer extends DynamicBaseWidgetImp implements InterfaceC2208c {

    /* renamed from: a */
    private int f7459a;

    /* renamed from: b */
    private int f7460b;

    /* renamed from: t */
    private int f7461t;

    public DynamicSkipCountDownContainer(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        m12088a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        setBackground(getBackgroundDrawable());
        setPadding((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11913b()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11915d()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11909a()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: f */
    public void mo12067f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.f7402i;
        layoutParams.topMargin = this.f7403j;
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f7461t == 0) {
            setMeasuredDimension(this.f7460b, this.f7401h);
        } else {
            setMeasuredDimension(this.f7459a, this.f7401h);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        this.f7461t = i2;
    }

    /* renamed from: a */
    private void m12088a() {
        List<C2206h> m11964k = this.f7406m.m11964k();
        if (m11964k == null || m11964k.size() <= 0) {
            return;
        }
        for (C2206h c2206h : m11964k) {
            if (c2206h.m11963j().m11691a() == 21) {
                this.f7459a = (int) (this.f7400g - C2170e.m11558a(this.f7404k, c2206h.m11961h()));
            }
            if (c2206h.m11963j().m11691a() == 20) {
                this.f7460b = (int) (this.f7400g - C2170e.m11558a(this.f7404k, c2206h.m11961h()));
            }
        }
    }
}
