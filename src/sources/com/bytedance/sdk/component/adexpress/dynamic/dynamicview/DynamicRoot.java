package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;

/* loaded from: classes2.dex */
public class DynamicRoot extends DynamicBaseWidgetImp {

    /* renamed from: a */
    public C2245b f7437a;

    public DynamicRoot(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        super(context, dynamicRootView, c2206h);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC2247d
    /* renamed from: i */
    public boolean mo12074i() {
        return super.mo12074i();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: a */
    protected C2245b mo12060a(Bitmap bitmap) {
        C2244a c2244a = new C2244a(bitmap, this.f7437a);
        this.f7437a = c2244a;
        return c2244a;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    protected GradientDrawable getDrawable() {
        C2245b c2245b = new C2245b();
        this.f7437a = c2245b;
        return c2245b;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    /* renamed from: a */
    protected GradientDrawable mo12059a(GradientDrawable.Orientation orientation, int[] iArr) {
        C2245b c2245b = new C2245b(orientation, iArr);
        this.f7437a = c2245b;
        return c2245b;
    }
}
