package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;

/* compiled from: ClickSlideUpInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.d */
/* loaded from: classes2.dex */
public class C2262d extends C2274p<ClickSlideUpView> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.C2274p
    /* renamed from: d */
    protected void mo12122d() {
    }

    public C2262d(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        super(context, dynamicBaseWidget, c2205g);
        m12121a(c2205g);
    }

    /* renamed from: a */
    private void m12121a(C2205g c2205g) {
        this.f7584a = new ClickSlideUpView(this.f7585b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C2170e.m11558a(this.f7585b, c2205g.m11896N());
        this.f7584a.setLayoutParams(layoutParams);
        this.f7584a.setSlideText(this.f7587d.m11900R());
        if (this.f7584a instanceof ClickSlideUpView) {
            ((ClickSlideUpView) this.f7584a).setButtonText(this.f7587d.m11921j());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.C2274p, com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7584a.mo12183a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.C2274p, com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7584a.mo12185b();
    }
}
