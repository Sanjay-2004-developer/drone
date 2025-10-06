package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.HandLongPressView;

/* compiled from: LongPressInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.j */
/* loaded from: classes2.dex */
public class C2268j implements InterfaceC2265g {

    /* renamed from: a */
    private HandLongPressView f7564a;

    public C2268j(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7564a = new HandLongPressView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(context, 180.0f), (int) C2170e.m11558a(context, 180.0f));
        layoutParams.gravity = 17;
        this.f7564a.setLayoutParams(layoutParams);
        this.f7564a.setGuideText(c2205g.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7564a.m12217a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7564a.m12218b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: c */
    public ViewGroup mo12114c() {
        return this.f7564a;
    }
}
