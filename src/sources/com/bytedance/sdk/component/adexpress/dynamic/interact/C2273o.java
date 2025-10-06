package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.SlideUp3DView;

/* compiled from: SlideUp3DInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.o */
/* loaded from: classes2.dex */
public class C2273o implements InterfaceC2265g<SlideUp3DView> {

    /* renamed from: a */
    private SlideUp3DView f7580a;

    /* renamed from: b */
    private Context f7581b;

    /* renamed from: c */
    private DynamicBaseWidget f7582c;

    /* renamed from: d */
    private C2205g f7583d;

    public C2273o(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7581b = context;
        this.f7582c = dynamicBaseWidget;
        this.f7583d = c2205g;
        m12131d();
    }

    /* renamed from: d */
    protected void m12131d() {
        this.f7580a = new SlideUp3DView(this.f7581b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) C2170e.m11558a(this.f7581b, 250.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7581b, 120.0f);
        this.f7580a.setLayoutParams(layoutParams);
        this.f7580a.setGuideText(this.f7583d.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7580a.m12257b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7580a.m12258c();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public SlideUp3DView mo12114c() {
        return this.f7580a;
    }
}
