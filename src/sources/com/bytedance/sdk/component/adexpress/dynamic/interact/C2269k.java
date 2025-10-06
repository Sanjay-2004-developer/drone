package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.widget.PressButtonInteractView;

/* compiled from: PressButtonInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.k */
/* loaded from: classes2.dex */
public class C2269k implements InterfaceC2265g {

    /* renamed from: a */
    private PressButtonInteractView f7565a;

    public C2269k(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7565a = new PressButtonInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicBaseWidget.getDynamicHeight(), dynamicBaseWidget.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.f7565a.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7565a.m12225a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7565a.m12226b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public PressButtonInteractView mo12114c() {
        return this.f7565a;
    }
}
