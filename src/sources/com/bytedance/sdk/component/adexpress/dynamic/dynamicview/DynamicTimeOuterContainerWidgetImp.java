package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;
import com.bytedance.sdk.component.adexpress.p165c.C2169d;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class DynamicTimeOuterContainerWidgetImp extends DynamicBaseWidgetImp implements InterfaceC2208c {

    /* renamed from: a */
    int f7468a;

    /* renamed from: b */
    boolean f7469b;

    /* renamed from: t */
    private int f7470t;

    /* renamed from: u */
    private int f7471u;

    /* renamed from: v */
    private boolean f7472v;

    public DynamicTimeOuterContainerWidgetImp(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
        this.f7471u = 0;
        setTag(Integer.valueOf(getClickArea()));
        m12093a();
        dynamicRootView.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: f */
    public void mo12067f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.f7469b) {
            layoutParams.leftMargin = this.f7402i;
        } else {
            layoutParams.leftMargin = this.f7402i + this.f7471u;
        }
        if (this.f7472v && this.f7405l != null) {
            layoutParams.leftMargin = ((this.f7402i + this.f7471u) - ((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c()))) - ((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11915d()));
        }
        if (C2172d.m11569b()) {
            layoutParams.topMargin = this.f7403j - ((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11913b()));
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        if (C2169d.m11557b(this.f7407n.getRenderRequest().m11456d())) {
            return true;
        }
        super.mo12074i();
        setPadding((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11913b()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11915d()), (int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11909a()));
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f7472v && this.f7405l != null) {
            setMeasuredDimension(this.f7470t + ((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11914c())) + ((int) C2170e.m11558a(C2172d.m11568a(), this.f7405l.m11915d())), this.f7401h);
        } else if (this.f7469b) {
            setMeasuredDimension(this.f7400g, this.f7401h);
        } else {
            setMeasuredDimension(this.f7468a, this.f7401h);
        }
    }

    /* renamed from: a */
    private void m12093a() {
        List<C2206h> m11964k = this.f7406m.m11964k();
        if (m11964k == null || m11964k.size() <= 0) {
            return;
        }
        Iterator<C2206h> it = m11964k.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C2206h next = it.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.m11963j().m11694b())) {
                this.f7470t = (int) C2170e.m11558a(this.f7404k, next.m11961h() + (C2172d.m11569b() ? next.m11966m() : 0));
                this.f7468a = this.f7400g - this.f7470t;
            }
        }
        this.f7471u = this.f7400g - this.f7468a;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.InterfaceC2208c
    /* renamed from: a */
    public void mo11976a(CharSequence charSequence, boolean z, int i2, boolean z2) {
        if (z2 && this.f7472v != z2) {
            this.f7472v = z2;
            mo12067f();
            return;
        }
        if (z && this.f7469b != z) {
            this.f7469b = z;
            mo12067f();
        }
        this.f7469b = z;
    }
}
