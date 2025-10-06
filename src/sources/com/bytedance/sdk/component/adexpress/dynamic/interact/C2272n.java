package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.SlideRightView;

/* compiled from: SlideRightInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.n */
/* loaded from: classes2.dex */
public class C2272n implements InterfaceC2265g {

    /* renamed from: a */
    private SlideRightView f7576a;

    /* renamed from: b */
    private Context f7577b;

    /* renamed from: c */
    private DynamicBaseWidget f7578c;

    /* renamed from: d */
    private C2205g f7579d;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
    }

    public C2272n(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7577b = context;
        this.f7578c = dynamicBaseWidget;
        this.f7579d = c2205g;
        m12130d();
    }

    /* renamed from: d */
    private void m12130d() {
        this.f7576a = new SlideRightView(this.f7577b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(this.f7577b, 120.0f), (int) C2170e.m11558a(this.f7577b, 120.0f));
        layoutParams.gravity = 17;
        this.f7576a.setLayoutParams(layoutParams);
        this.f7576a.setClipChildren(false);
        this.f7576a.setGuideText(this.f7579d.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7576a.m12253a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: c */
    public ViewGroup mo12114c() {
        return this.f7576a;
    }
}
