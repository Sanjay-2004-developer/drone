package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView2;

/* compiled from: ClickSlideUpInteract2.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.e */
/* loaded from: classes2.dex */
public class C2263e extends C2274p<ClickSlideUpView> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.C2274p
    /* renamed from: d */
    protected void mo12122d() {
    }

    public C2263e(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g) {
        super(context, dynamicBaseWidget, c2205g);
        m12123a(c2205g);
    }

    /* renamed from: a */
    private void m12123a(C2205g c2205g) {
        this.f7584a = new ClickSlideUpView2(this.f7585b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.f7584a.setLayoutParams(layoutParams);
        if (this.f7584a instanceof ClickSlideUpView2) {
            ((ClickSlideUpView2) this.f7584a).setButtonText(this.f7587d.m11900R());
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
