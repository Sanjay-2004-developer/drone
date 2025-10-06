package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;

/* compiled from: CircleLongPressInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.c */
/* loaded from: classes2.dex */
public class C2261c implements InterfaceC2265g {

    /* renamed from: a */
    private CircleLongPressView f7561a;

    public C2261c(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7561a = new CircleLongPressView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C2170e.m11558a(context, 180.0f), (int) C2170e.m11558a(context, 180.0f));
        layoutParams.gravity = 17;
        this.f7561a.setLayoutParams(layoutParams);
        this.f7561a.setGuideText(c2205g.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7561a.m12173a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7561a.m12174b();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public CircleLongPressView mo12114c() {
        return this.f7561a;
    }
}
