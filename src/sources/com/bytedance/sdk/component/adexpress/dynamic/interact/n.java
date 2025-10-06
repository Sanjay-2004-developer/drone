package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.SlideRightView;

/* compiled from: SlideRightInteract.java */
/* loaded from: classes2.dex */
public class n implements g {

    /* renamed from: a, reason: collision with root package name */
    private SlideRightView f2934a;

    /* renamed from: b, reason: collision with root package name */
    private Context f2935b;

    /* renamed from: c, reason: collision with root package name */
    private DynamicBaseWidget f2936c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.b.g f2937d;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void b() {
    }

    public n(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar) {
        this.f2935b = context;
        this.f2936c = dynamicBaseWidget;
        this.f2937d = gVar;
        d();
    }

    private void d() {
        this.f2934a = new SlideRightView(this.f2935b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2935b, 120.0f), (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2935b, 120.0f));
        layoutParams.gravity = 17;
        this.f2934a.setLayoutParams(layoutParams);
        this.f2934a.setClipChildren(false);
        this.f2934a.setGuideText(this.f2937d.R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void a() {
        this.f2934a.a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public ViewGroup c() {
        return this.f2934a;
    }
}
