package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView;

/* compiled from: BrushMaskInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.b */
/* loaded from: classes2.dex */
public class C2260b implements InterfaceC2265g<DynamicBrushMaskView> {

    /* renamed from: a */
    private DynamicBrushMaskView f7560a;

    public C2260b(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        this.f7560a = new DynamicBrushMaskView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(context, c2205g.m11896N() > 0 ? c2205g.m11896N() : 0.0f);
        this.f7560a.setLayoutParams(layoutParams);
        this.f7560a.setClipChildren(false);
        this.f7560a.setBrushText(c2205g.m11900R());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        DynamicBrushMaskView dynamicBrushMaskView = this.f7560a;
        if (dynamicBrushMaskView != null) {
            dynamicBrushMaskView.m12197a();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        DynamicBrushMaskView dynamicBrushMaskView = this.f7560a;
        if (dynamicBrushMaskView != null) {
            dynamicBrushMaskView.m12199c();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public DynamicBrushMaskView mo12114c() {
        return this.f7560a;
    }
}
