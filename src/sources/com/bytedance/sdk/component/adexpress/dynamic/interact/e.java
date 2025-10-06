package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView2;

/* compiled from: ClickSlideUpInteract2.java */
/* loaded from: classes2.dex */
public class e extends p<ClickSlideUpView> {
    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.p
    protected void d() {
    }

    public e(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar) {
        super(context, dynamicBaseWidget, gVar);
        a(gVar);
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.g gVar) {
        this.f2942a = new ClickSlideUpView2(this.f2943b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.f2942a.setLayoutParams(layoutParams);
        if (this.f2942a instanceof ClickSlideUpView2) {
            ((ClickSlideUpView2) this.f2942a).setButtonText(this.f2945d.R());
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
