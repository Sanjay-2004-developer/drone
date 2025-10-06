package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.DynamicUnlockView;

/* compiled from: UnlockInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.q */
/* loaded from: classes2.dex */
public class C2275q implements InterfaceC2265g<DynamicUnlockView> {

    /* renamed from: a */
    private final DynamicUnlockView f7589a;

    public C2275q(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        DynamicUnlockView dynamicUnlockView = new DynamicUnlockView(context);
        this.f7589a = dynamicUnlockView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(context, c2205g.m11896N() > 0 ? c2205g.m11896N() : 0.0f);
        dynamicUnlockView.setLayoutParams(layoutParams);
        dynamicUnlockView.setClipChildren(false);
        dynamicUnlockView.setText(c2205g.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        DynamicUnlockView dynamicUnlockView = this.f7589a;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.m12204a();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        DynamicUnlockView dynamicUnlockView = this.f7589a;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.m12205b();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public DynamicUnlockView mo12114c() {
        return this.f7589a;
    }
}
