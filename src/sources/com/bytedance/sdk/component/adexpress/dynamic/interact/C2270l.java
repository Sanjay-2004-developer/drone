package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.PressInteractView;

/* compiled from: PressInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.l */
/* loaded from: classes2.dex */
public class C2270l implements InterfaceC2265g<PressInteractView> {

    /* renamed from: a */
    private PressInteractView f7566a;

    public C2270l(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7566a = new PressInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(context, 180.0f), (int) C2170e.m11558a(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) C2170e.m11558a(context, 20.0f);
        this.f7566a.setLayoutParams(layoutParams);
        this.f7566a.setGuideText(c2205g.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7566a.m12234a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7566a.m12235b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PressInteractView mo12114c() {
        return this.f7566a;
    }
}
