package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.BluePressInteractView;

/* compiled from: BluePressInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.a */
/* loaded from: classes2.dex */
public class C2253a implements InterfaceC2265g {

    /* renamed from: a */
    private BluePressInteractView f7514a;

    public C2253a(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        double m11908Z = c2205g.m11908Z();
        m11908Z = m11908Z == 0.0d ? 1.0d : m11908Z;
        double m11912aa = c2205g.m11912aa();
        int dynamicWidth = (int) (dynamicBaseWidget.getDynamicWidth() * 0.32d * m11908Z);
        int dynamicWidth2 = (int) (dynamicBaseWidget.getDynamicWidth() * 0.32d * (m11912aa != 0.0d ? m11912aa : 1.0d));
        this.f7514a = new BluePressInteractView(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) C2170e.m11558a(context, c2205g.m11906X() - 7);
        layoutParams.leftMargin = (int) C2170e.m11558a(context, c2205g.m11907Y() - 3);
        this.f7514a.setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7514a.m12159a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7514a.m12160b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: c */
    public ViewGroup mo12114c() {
        return this.f7514a;
    }
}
