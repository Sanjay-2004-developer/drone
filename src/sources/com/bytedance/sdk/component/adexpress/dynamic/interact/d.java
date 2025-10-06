package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;

/* compiled from: ClickSlideUpInteract.java */
/* loaded from: classes2.dex */
public class d extends p<ClickSlideUpView> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.p
    protected void d() {
    }

    public d(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar) {
        super(context, dynamicBaseWidget, gVar);
        a(gVar);
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.g gVar) {
        this.f2942a = new ClickSlideUpView(this.f2943b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2943b, gVar.N());
        this.f2942a.setLayoutParams(layoutParams);
        this.f2942a.setSlideText(this.f2945d.R());
        if (this.f2942a instanceof ClickSlideUpView) {
            ((ClickSlideUpView) this.f2942a).setButtonText(this.f2945d.j());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.p, com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void a() {
        this.f2942a.a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.p, com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void b() {
        this.f2942a.b();
    }
}
